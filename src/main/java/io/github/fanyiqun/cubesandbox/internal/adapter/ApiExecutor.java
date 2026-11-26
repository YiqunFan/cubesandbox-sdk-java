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
 * Internal execution engine that wraps generated API calls with unified {@link CubeSandboxException} translation
 * and configurable {@code 503 + Retry-After} backoff retries.
 */
public final class ApiExecutor {
    private static final Logger log = LoggerFactory.getLogger(ApiExecutor.class);
    private static final int HTTP_SERVICE_UNAVAILABLE = 503;

    private final ApiClient apiClient;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final RetryPolicy retryPolicy;

    @FunctionalInterface
    public interface ApiCall<T> {
        T call() throws ApiException;
    }

    @FunctionalInterface
    public interface VoidApiCall {
        void call() throws ApiException;
    }

    public ApiExecutor(ApiClient apiClient, RetryPolicy retryPolicy) {
        this.apiClient = apiClient;
        this.httpClient = apiClient.getHttpClient();
        this.objectMapper = apiClient.getObjectMapper()
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        this.retryPolicy = retryPolicy != null ? retryPolicy : RetryPolicy.defaultPolicy();
    }

    public void executeVoid(VoidApiCall call) {
        execute(() -> {
            call.call();
            return null;
        });
    }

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
     * Executes a raw GET request returning the UTF-8 response body directly.
     *
     * <p>Used for endpoints whose OpenAPI 200 response lacks a schema (such as template build logs),
     * where the generated client method returns {@code void} and drains the response stream.</p>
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
                try (InputStream stream = response.body()) {
                    body = stream == null ? "" : new String(stream.readAllBytes(), StandardCharsets.UTF_8);
                }
                if (response.statusCode() / 100 != 2) {
                    String msg = "GET " + relativePath + " failed with: " + response.statusCode()
                            + (body.isEmpty() ? " - [no body]" : " - " + body);
                    throw new ApiException(response.statusCode(), msg, response.headers(), body);
                }
                return body;
            } catch (IOException e) {
                throw new ApiException(e);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new ApiException(e);
            }
        });
    }

    private boolean shouldRetry(CubeSandboxException ex, int attempt, int maxRetries) {
        return ex.getStatusCode() == HTTP_SERVICE_UNAVAILABLE
                && ex.getRetryAfterSeconds() != null
                && attempt < maxRetries;
    }

    private long computeDelayMillis(Long retryAfterSeconds) {
        long seconds = retryAfterSeconds != null ? Math.max(0L, retryAfterSeconds) : 0L;
        long millis;
        try {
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

    private void sleepBeforeRetry(long delayMillis, CubeSandboxException lastException) {
        if (delayMillis <= 0L) {
            return;
        }
        try {
            Thread.sleep(delayMillis);
        } catch (InterruptedException ie) {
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
                log.debug("Failed to parse response body as ApiError (status={}): {}", statusCode, responseBody);
            }
        }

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
            return Math.max(0L, Long.parseLong(raw));
        } catch (NumberFormatException ignored) {
            try {
                ZonedDateTime target = ZonedDateTime.parse(raw, DateTimeFormatter.RFC_1123_DATE_TIME);
                long diffSeconds = Duration.between(Instant.now(), target.toInstant()).getSeconds();
                return Math.max(0L, diffSeconds);
            } catch (Exception ignoredDate) {
                return null;
            }
        }
    }
}
