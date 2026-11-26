package io.github.fanyiqun.cubesandbox.internal.adapter;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.fanyiqun.cubesandbox.client.RetryPolicy;
import io.github.fanyiqun.cubesandbox.exception.CubeSandboxException;
import io.github.fanyiqun.cubesandbox.internal.generated.invoker.ApiClient;
import io.github.fanyiqun.cubesandbox.internal.generated.invoker.ApiException;
import io.github.fanyiqun.cubesandbox.internal.generated.model.ApiError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * 内部统一 API 执行引擎。
 *
 * <p>负责将底层 OpenAPI 生成客户端调用统一包装为：</p>
 * <ol>
 *   <li>异常转换：将生成层的 {@link ApiException} 解析为对外统一的 {@link CubeSandboxException}；</li>
 *   <li>自动重试：针对 {@code 503 Service Unavailable} 且携带合法 {@code Retry-After} 响应头的瞬态响应，
 *       按 {@link RetryPolicy} 执行睡眠退避并自动重试；</li>
 *   <li>原始 GET 透传：提供 {@link #executeRawGet(String)} 支持无响应 Schema 接口（如模板构建日志）的正文读取。</li>
 * </ol>
 */
public final class ApiExecutor {
    private static final Logger log = LoggerFactory.getLogger(ApiExecutor.class);
    /** 触发 Retry-After 退避重试的唯一 HTTP 状态码（503 Service Unavailable）。 */
    private static final int HTTP_SERVICE_UNAVAILABLE = 503;

    private final ApiClient apiClient;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final RetryPolicy retryPolicy;

    /**
     * 有返回值的生成层 API 调用函数式接口。
     *
     * @param <T> 返回值类型
     */
    @FunctionalInterface
    public interface ApiCall<T> {
        /**
         * 执行底层生成客户端调用。
         *
         * @return 调用结果
         * @throws ApiException 底层 HTTP 或序列化异常
         */
        T call() throws ApiException;
    }

    /**
     * 无返回值的生成层 API 调用函数式接口。
     */
    @FunctionalInterface
    public interface VoidApiCall {
        /**
         * 执行无返回值的底层生成客户端调用。
         *
         * @throws ApiException 底层 HTTP 或序列化异常
         */
        void call() throws ApiException;
    }

    /**
     * 构造内部执行引擎。
     *
     * @param apiClient   配置好基础地址、超时与拦截器的生成层 {@link ApiClient}
     * @param retryPolicy 重试策略；为 {@code null} 时降级使用 {@link RetryPolicy#defaultPolicy()}
     */
    public ApiExecutor(ApiClient apiClient, RetryPolicy retryPolicy) {
        this.apiClient = apiClient;
        this.httpClient = apiClient.getHttpClient();
        // getObjectMapper() 返回副本，此处再次显式关闭未知字段报错作为局部解析 ApiError 的防御性兜底
        this.objectMapper = apiClient.getObjectMapper()
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        this.retryPolicy = retryPolicy != null ? retryPolicy : RetryPolicy.defaultPolicy();
    }

    /**
     * 执行无返回值的 API 调用，自动应用异常转换与 {@code 503 + Retry-After} 重试。
     *
     * @param call 生成层无返回值调用
     */
    public void executeVoid(VoidApiCall call) {
        execute(() -> {
            call.call();
            return null;
        });
    }

    /**
     * 执行有返回值的 API 调用，并在发生 {@code 503 + Retry-After} 时按 {@link RetryPolicy} 循环重试。
     *
     * @param call 生成层调用
     * @param <T>  返回值类型
     * @return 成功响应结果
     * @throws CubeSandboxException 当不可重试、重试次数耗尽或重试等待被中断时抛出
     */
    public <T> T execute(ApiCall<T> call) {
        int maxRetries = retryPolicy.getMaxRetries();
        int attempt = 0;
        while (true) {
            try {
                return call.call();
            } catch (ApiException e) {
                CubeSandboxException translated = translateException(e);
                if (shouldRetry(translated, attempt, maxRetries)) {
                    attempt++;
                    long delayMillis = computeDelayMillis(translated.getRetryAfterSeconds());
                    log.debug("Received 503 with Retry-After={}s; retrying attempt {}/{} after {}ms",
                            translated.getRetryAfterSeconds(), attempt, maxRetries, delayMillis);
                    sleepBeforeRetry(delayMillis, translated);
                    continue;
                }
                throw translated;
            }
        }
    }

    /**
     * 直接通过底层 {@link HttpClient} 执行原始 {@code GET} 请求并返回 UTF-8 响应正文。
     *
     * <p>用于处理 OpenAPI 200 响应未声明 schema 的接口（例如模板构建日志 {@code /templates/{id}/builds/{buildId}/logs}），
     * 避免生成层 {@code void} 方法排空并丢弃响应流；同时完整复用 {@link ApiClient} 的请求/响应拦截器、
     * 超时配置以及本类的异常转换与 {@code 503} 自动重试机制。</p>
     *
     * @param relativePath 已编码的相对路径（以 {@code /} 开头，将拼接在 {@code apiClient.getBaseUri()} 之后）
     * @return 响应体 UTF-8 文本（空响应体返回空字符串）
     */
    public String executeRawGet(String relativePath) {
        return execute(() -> {
            HttpRequest.Builder requestBuilder = HttpRequest.newBuilder()
                    .uri(URI.create(apiClient.getBaseUri() + relativePath))
                    .header("Accept", "application/json")
                    .method("GET", HttpRequest.BodyPublishers.noBody());

            Duration readTimeout = apiClient.getReadTimeout();
            if (readTimeout != null) {
                requestBuilder.timeout(readTimeout);
            }
            // 复用 ApiClient 上注册的鉴权头与自定义请求头拦截器
            if (apiClient.getRequestInterceptor() != null) {
                apiClient.getRequestInterceptor().accept(requestBuilder);
            }

            try {
                HttpResponse<InputStream> response = httpClient.send(
                        requestBuilder.build(),
                        HttpResponse.BodyHandlers.ofInputStream()
                );
                if (apiClient.getResponseInterceptor() != null) {
                    apiClient.getResponseInterceptor().accept(response);
                }
                String body;
                // 使用 try-with-resources 确保响应流及时关闭，防止底层连接泄漏
                try (InputStream stream = response.body()) {
                    body = stream == null ? "" : new String(stream.readAllBytes(), StandardCharsets.UTF_8);
                }
                if (response.statusCode() / 100 != 2) {
                    // 非 2xx 统一包装为 ApiException，交由外层 execute() 走统一的异常解析与 503 重试逻辑
                    String msg = "GET " + relativePath + " failed with: " + response.statusCode()
                            + (body.isEmpty() ? " - [no body]" : " - " + body);
                    throw new ApiException(response.statusCode(), msg, response.headers(), body);
                }
                return body;
            } catch (IOException e) {
                throw new ApiException(e);
            } catch (InterruptedException e) {
                // 遵循并发中断规范：恢复当前线程中断标记，避免吞掉外部取消信号
                Thread.currentThread().interrupt();
                throw new ApiException(e);
            }
        });
    }

    /**
     * 判断是否满足自动重试条件：必须同时满足 503 状态码、存在合法 {@code Retry-After} 且未超重试上限。
     * 不携带 {@code Retry-After} 的 503（例如不支持的快照模式提示）不应盲目重试。
     */
    private boolean shouldRetry(CubeSandboxException ex, int attempt, int maxRetries) {
        return ex.getStatusCode() == HTTP_SERVICE_UNAVAILABLE
                && ex.getRetryAfterSeconds() != null
                && attempt < maxRetries;
    }

    /**
     * 计算本次重试前实际睡眠的毫秒数，包含整数乘法防溢出保护与 {@code maxRetryDelay} 封顶限制。
     */
    private long computeDelayMillis(Long retryAfterSeconds) {
        long seconds = retryAfterSeconds != null ? Math.max(0L, retryAfterSeconds) : 0L;
        long millis;
        try {
            // 使用 Math.multiplyExact 防止超大秒数乘以 1000 时发生 long 溢出变成负数
            millis = Math.multiplyExact(seconds, 1000L);
        } catch (ArithmeticException overflow) {
            millis = Long.MAX_VALUE;
        }
        Duration maxDelay = retryPolicy.getMaxRetryDelay();
        if (maxDelay != null) {
            millis = Math.min(millis, maxDelay.toMillis());
        }
        return Math.max(0L, millis);
    }

    /**
     * 在重试前按计算好的时长睡眠；若等待期间线程被中断，则恢复中断标记并附带最后一次异常上下文抛出。
     */
    private void sleepBeforeRetry(long delayMillis, CubeSandboxException lastException) {
        if (delayMillis <= 0L) {
            return;
        }
        try {
            Thread.sleep(delayMillis);
        } catch (InterruptedException ie) {
            // 必须恢复线程中断状态，确保上层调度器或线程池能感知到取消信号
            Thread.currentThread().interrupt();
            throw CubeSandboxException.builder()
                    .statusCode(lastException.getStatusCode())
                    .errorCode(lastException.getErrorCode())
                    .retryAfterSeconds(lastException.getRetryAfterSeconds())
                    .responseBody(lastException.getResponseBody())
                    .message("Retry interrupted while waiting for Retry-After: " + lastException.getMessage())
                    .cause(ie)
                    .build();
        }
    }

    /**
     * 将生成层 {@link ApiException} 翻译为包含状态码、业务错误码、{@code Retry-After} 与原始响应体的 {@link CubeSandboxException}。
     */
    private CubeSandboxException translateException(ApiException e) {
        int statusCode = e.getCode();
        Long retryAfterSeconds = parseRetryAfterSeconds(e.getResponseHeaders());
        String responseBody = e.getResponseBody();

        Integer errorCode = null;
        String errorMessage = null;
        if (responseBody != null && !responseBody.isBlank()) {
            try {
                ApiError apiError = objectMapper.readValue(responseBody, ApiError.class);
                if (apiError != null) {
                    errorCode = apiError.getCode();
                    if (apiError.getMessage() != null && !apiError.getMessage().isBlank()) {
                        errorMessage = apiError.getMessage();
                    }
                }
            } catch (Exception ignored) {
                // 非 JSON 或非标准 ApiError 响应体不阻碍异常抛出，保留原始 responseBody 供调用方排查
                log.debug("Failed to parse response body as ApiError (status={}): {}", statusCode, responseBody);
            }
        }

        // 错误消息优先级：服务端 ApiError.message > ApiException.message > 根据 statusCode 生成的兜底文案
        String finalMessage = errorMessage != null
                ? errorMessage
                : (e.getMessage() != null && !e.getMessage().isBlank()
                    ? e.getMessage()
                    : (statusCode > 0 ? "HTTP request failed with status " + statusCode : "CubeSandbox API request failed"));

        return CubeSandboxException.builder()
                .statusCode(statusCode)
                .errorCode(errorCode)
                .retryAfterSeconds(retryAfterSeconds)
                .responseBody(responseBody)
                .message(finalMessage)
                .cause(e)
                .build();
    }

    /**
     * 从响应头解析 {@code Retry-After} 等待秒数。
     *
     * <p>同时兼容 RFC 7231 规定的两种格式：非负整数秒数（如 {@code "5"}）与 RFC-1123 HTTP 日期时间字符串；
     * 解析结果为负值时截断为 {@code 0}，无法解析时返回 {@code null}。</p>
     */
    static Long parseRetryAfterSeconds(HttpHeaders headers) {
        if (headers == null) {
            return null;
        }
        Optional<String> headerOpt = headers.firstValue("Retry-After");
        if (headerOpt.isEmpty()) {
            return null;
        }
        String raw = headerOpt.get().trim();
        if (raw.isEmpty()) {
            return null;
        }
        try {
            // 优先按纯整数秒数解析
            return Math.max(0L, Long.parseLong(raw));
        } catch (NumberFormatException ignored) {
            try {
                // 回退按 RFC-1123 HTTP-date 格式解析，并计算距当前时刻的剩余秒数
                ZonedDateTime target = ZonedDateTime.parse(raw, DateTimeFormatter.RFC_1123_DATE_TIME);
                long diffSeconds = Duration.between(Instant.now(), target.toInstant()).getSeconds();
                return Math.max(0L, diffSeconds);
            } catch (Exception ignoredDate) {
                return null;
            }
        }
    }
}
