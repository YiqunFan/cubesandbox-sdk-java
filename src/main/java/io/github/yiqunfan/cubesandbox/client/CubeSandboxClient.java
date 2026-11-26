package io.github.yiqunfan.cubesandbox.client;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.yiqunfan.cubesandbox.internal.adapter.ApiExecutor;
import io.github.yiqunfan.cubesandbox.internal.generated.api.HandlersHealthApi;
import io.github.yiqunfan.cubesandbox.internal.generated.api.HandlersSandboxesApi;
import io.github.yiqunfan.cubesandbox.internal.generated.api.HandlersSnapshotsApi;
import io.github.yiqunfan.cubesandbox.internal.generated.api.HandlersTemplatesApi;
import io.github.yiqunfan.cubesandbox.internal.generated.api.HandlersVolumesApi;
import io.github.yiqunfan.cubesandbox.internal.generated.invoker.ApiClient;

import java.net.URI;
import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * CubeSandbox Java SDK 统一入口客户端。
 *
 * <p>实例通过 {@link #builder()} 构建，构建完成后不可变且线程安全，可在多线程间安全共享复用。
 * 对外按业务域提供 5 个子客户端（{@link #health()}、{@link #sandboxes()}、{@link #snapshots()}、
 * {@link #templates()} 与 {@link #volumes()}），并将所有底层 OpenAPI 生成类严格隔离在内部层。</p>
 */
public final class CubeSandboxClient {
    /** 默认 HTTP TCP 连接超时时间（10 秒）。 */
    public static final Duration DEFAULT_CONNECT_TIMEOUT = Duration.ofSeconds(10);
    /** 默认 HTTP 请求读取超时时间（30 秒）。 */
    public static final Duration DEFAULT_READ_TIMEOUT = Duration.ofSeconds(30);

    private final String baseUrl;
    private final RetryPolicy retryPolicy;
    private final HealthClient healthClient;
    private final SandboxesClient sandboxesClient;
    private final SnapshotsClient snapshotsClient;
    private final TemplatesClient templatesClient;
    private final VolumesClient volumesClient;

    private CubeSandboxClient(Builder builder) {
        this.baseUrl = normalizeBaseUrl(builder.baseUrl);
        this.retryPolicy = builder.resolveRetryPolicy();

        ApiClient apiClient = new ApiClient();
        // 注意：ApiClient.getObjectMapper() 返回的是内部 mapper 的 copy() 副本而非共享引用，
        // 因此修改 FAIL_ON_UNKNOWN_PROPERTIES 后必须显式调用 setObjectMapper 回写，才能对全局反序列化生效。
        ObjectMapper mapper = apiClient.getObjectMapper()
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        apiClient.setObjectMapper(mapper);
        apiClient.updateBaseUri(this.baseUrl);
        apiClient.setConnectTimeout(builder.connectTimeout);
        apiClient.setReadTimeout(builder.readTimeout);

        String apiKey = builder.apiKey;
        String bearerToken = builder.bearerToken;
        // 防御性拷贝并冻结自定义请求头，保证请求拦截器在多线程下读取时不会受外部 Map 修改影响
        Map<String, String> extraHeaders = builder.headers.isEmpty()
                ? Collections.emptyMap()
                : Collections.unmodifiableMap(new LinkedHashMap<>(builder.headers));

        if (hasText(apiKey) || hasText(bearerToken) || !extraHeaders.isEmpty()) {
            apiClient.setRequestInterceptor(requestBuilder -> {
                // 先注入标准鉴权头，再应用自定义请求头；若调用方在 extraHeaders 中显式覆盖同名头则以后者为准
                if (hasText(apiKey)) {
                    requestBuilder.setHeader("X-API-Key", apiKey);
                }
                if (hasText(bearerToken)) {
                    requestBuilder.setHeader("Authorization", "Bearer " + bearerToken);
                }
                extraHeaders.forEach(requestBuilder::setHeader);
            });
        }

        ApiExecutor executor = new ApiExecutor(apiClient, this.retryPolicy);
        this.healthClient = new HealthClient(new HandlersHealthApi(apiClient), executor);
        this.sandboxesClient = new SandboxesClient(new HandlersSandboxesApi(apiClient), executor);
        this.snapshotsClient = new SnapshotsClient(new HandlersSnapshotsApi(apiClient), executor);
        this.templatesClient = new TemplatesClient(new HandlersTemplatesApi(apiClient), executor);
        this.volumesClient = new VolumesClient(new HandlersVolumesApi(apiClient), executor);
    }

    /**
     * 返回用于配置并创建 {@link CubeSandboxClient} 的建造器。
     *
     * @return 新的建造器实例
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * 返回规范化后的服务端基础 URL（已去除末尾多余的 {@code /}）。
     *
     * @return 规范化后的基础 URL
     */
    public String getBaseUrl() {
        return baseUrl;
    }

    /**
     * 返回当前客户端生效的重试策略。
     *
     * @return 当前重试策略
     */
    public RetryPolicy getRetryPolicy() {
        return retryPolicy;
    }

    /**
     * 返回健康检查子客户端。
     *
     * @return {@link HealthClient} 实例
     */
    public HealthClient health() {
        return healthClient;
    }

    /**
     * 返回沙箱生命周期管理子客户端。
     *
     * @return {@link SandboxesClient} 实例
     */
    public SandboxesClient sandboxes() {
        return sandboxesClient;
    }

    /**
     * 返回快照与回滚管理子客户端。
     *
     * @return {@link SnapshotsClient} 实例
     */
    public SnapshotsClient snapshots() {
        return snapshotsClient;
    }

    /**
     * 返回模板管理、构建与兼容性矩阵子客户端。
     *
     * @return {@link TemplatesClient} 实例
     */
    public TemplatesClient templates() {
        return templatesClient;
    }

    /**
     * 返回持久化卷管理子客户端。
     *
     * @return {@link VolumesClient} 实例
     */
    public VolumesClient volumes() {
        return volumesClient;
    }

    /**
     * 校验并规范化基础 URL：去除首尾空白及末尾多余的 {@code /}，并确保包含合法的 scheme 与 host。
     */
    private static String normalizeBaseUrl(String raw) {
        if (!hasText(raw)) {
            throw new IllegalArgumentException("baseUrl must not be null or blank");
        }
        String trimmed = raw.trim();
        // 避免与生成层路径拼接时出现双斜杠（例如 /cubeapi/v1//health）
        while (trimmed.endsWith("/")) {
            trimmed = trimmed.substring(0, trimmed.length() - 1);
        }
        URI uri = URI.create(trimmed);
        if (!hasText(uri.getScheme()) || !hasText(uri.getHost())) {
            throw new IllegalArgumentException("baseUrl must include scheme and host (e.g. https://host/cubeapi/v1): " + raw);
        }
        return trimmed;
    }

    private static boolean hasText(String s) {
        return s != null && !s.isBlank();
    }

    /**
     * {@link CubeSandboxClient} 的流式建造器。
     */
    public static final class Builder {
        private String baseUrl;
        private String apiKey;
        private String bearerToken;
        private Duration connectTimeout = DEFAULT_CONNECT_TIMEOUT;
        private Duration readTimeout = DEFAULT_READ_TIMEOUT;
        private Integer maxRetries;
        private Duration maxRetryDelay;
        private RetryPolicy retryPolicy;
        private final Map<String, String> headers = new LinkedHashMap<>();

        private Builder() {
        }

        /**
         * 设置 CubeAPI 基础 URL（必填），例如 {@code https://your-cubesandbox-host/cubeapi/v1}。
         *
         * @param baseUrl 包含协议与主机名的基础 URL
         * @return 当前建造器
         */
        public Builder baseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
            return this;
        }

        /**
         * 设置 API Key，每次请求将通过 {@code X-API-Key} 请求头发送。
         *
         * @param apiKey API Key 密钥
         * @return 当前建造器
         */
        public Builder apiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }

        /**
         * 设置 JWT / Bearer 访问令牌，每次请求将通过 {@code Authorization: Bearer ...} 请求头发送。
         *
         * @param bearerToken Bearer 令牌
         * @return 当前建造器
         */
        public Builder bearerToken(String bearerToken) {
            this.bearerToken = bearerToken;
            return this;
        }

        /**
         * 设置 TCP 连接建立超时时间。
         *
         * @param connectTimeout 非空且大于 0 的连接超时时长
         * @return 当前建造器
         * @throws IllegalArgumentException 当超时时长为空或非正数时抛出
         */
        public Builder connectTimeout(Duration connectTimeout) {
            validateTimeout(connectTimeout, "connectTimeout");
            this.connectTimeout = connectTimeout;
            return this;
        }

        /**
         * 设置单次 HTTP 请求读取超时时间。
         *
         * @param readTimeout 非空且大于 0 的读取超时时长
         * @return 当前建造器
         * @throws IllegalArgumentException 当超时时长为空或非正数时抛出
         */
        public Builder readTimeout(Duration readTimeout) {
            validateTimeout(readTimeout, "readTimeout");
            this.readTimeout = readTimeout;
            return this;
        }

        /**
         * 便捷方法：同时将连接超时与读取超时设置为相同值。
         *
         * @param timeout 非空且大于 0 的超时时长
         * @return 当前建造器
         * @throws IllegalArgumentException 当超时时长为空或非正数时抛出
         */
        public Builder timeout(Duration timeout) {
            validateTimeout(timeout, "timeout");
            this.connectTimeout = timeout;
            this.readTimeout = timeout;
            return this;
        }

        /**
         * 设置遇到 {@code 503} 且携带 {@code Retry-After} 响应头时的最大自动重试次数。
         *
         * @param maxRetries 非负重试次数（{@code 0} 表示禁用自动重试）
         * @return 当前建造器
         * @throws IllegalArgumentException 当 {@code maxRetries < 0} 时抛出
         */
        public Builder maxRetries(int maxRetries) {
            if (maxRetries < 0) {
                throw new IllegalArgumentException("maxRetries must be >= 0");
            }
            this.maxRetries = maxRetries;
            return this;
        }

        /**
         * 设置遵循 {@code Retry-After} 时的单次最大睡眠等待上限。
         *
         * @param maxRetryDelay 非负最大等待时长
         * @return 当前建造器
         * @throws IllegalArgumentException 当 {@code maxRetryDelay} 为负数时抛出
         */
        public Builder maxRetryDelay(Duration maxRetryDelay) {
            if (maxRetryDelay != null && maxRetryDelay.isNegative()) {
                throw new IllegalArgumentException("maxRetryDelay must not be negative");
            }
            this.maxRetryDelay = maxRetryDelay;
            return this;
        }

        /**
         * 显式指定 {@link RetryPolicy} 对象。
         *
         * <p>若同时调用了 {@link #maxRetries(int)} 或 {@link #maxRetryDelay(Duration)}，
         * 单独设置的字段将覆盖 {@code retryPolicy} 中的对应字段。</p>
         *
         * @param retryPolicy 重试策略对象
         * @return 当前建造器
         */
        public Builder retryPolicy(RetryPolicy retryPolicy) {
            this.retryPolicy = retryPolicy;
            return this;
        }

        /**
         * 添加一个随每次 HTTP 请求发送的自定义请求头。
         *
         * @param name  请求头名称（非空且非空白）
         * @param value 请求头值（不可为 {@code null}）
         * @return 当前建造器
         * @throws IllegalArgumentException 当请求头名称为空白或值为 {@code null} 时抛出
         */
        public Builder header(String name, String value) {
            if (!hasText(name)) {
                throw new IllegalArgumentException("header name must not be null or blank");
            }
            if (value == null) {
                throw new IllegalArgumentException("header value must not be null");
            }
            this.headers.put(name, value);
            return this;
        }

        /**
         * 批量添加随每次 HTTP 请求发送的自定义请求头。
         *
         * @param headers 请求头键值对映射（为 {@code null} 时忽略）
         * @return 当前建造器
         */
        public Builder headers(Map<String, String> headers) {
            if (headers != null) {
                headers.forEach(this::header);
            }
            return this;
        }

        /**
         * 构建线程安全且不可变的 {@link CubeSandboxClient} 实例。
         *
         * @return 新的 {@link CubeSandboxClient} 实例
         * @throws IllegalArgumentException 当必填的 {@code baseUrl} 非法时抛出
         */
        public CubeSandboxClient build() {
            return new CubeSandboxClient(this);
        }

        /**
         * 合并显式传入的 {@link RetryPolicy} 与独立覆盖项（{@code maxRetries} / {@code maxRetryDelay}）。
         */
        private RetryPolicy resolveRetryPolicy() {
            if (retryPolicy != null && maxRetries == null && maxRetryDelay == null) {
                return retryPolicy;
            }
            RetryPolicy.Builder rp = RetryPolicy.builder();
            if (retryPolicy != null) {
                rp.maxRetries(retryPolicy.getMaxRetries());
                rp.maxRetryDelay(retryPolicy.getMaxRetryDelay());
            }
            if (maxRetries != null) {
                rp.maxRetries(maxRetries);
            }
            if (maxRetryDelay != null) {
                rp.maxRetryDelay(maxRetryDelay);
            }
            return rp.build();
        }

        private static void validateTimeout(Duration duration, String name) {
            if (duration == null || duration.isNegative() || duration.isZero()) {
                throw new IllegalArgumentException(name + " must be positive");
            }
        }
    }
}
