package io.github.fanyiqun.cubesandbox.client;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.fanyiqun.cubesandbox.internal.adapter.ApiExecutor;
import io.github.fanyiqun.cubesandbox.internal.generated.api.HandlersHealthApi;
import io.github.fanyiqun.cubesandbox.internal.generated.api.HandlersSandboxesApi;
import io.github.fanyiqun.cubesandbox.internal.generated.api.HandlersSnapshotsApi;
import io.github.fanyiqun.cubesandbox.internal.generated.api.HandlersTemplatesApi;
import io.github.fanyiqun.cubesandbox.internal.generated.api.HandlersVolumesApi;
import io.github.fanyiqun.cubesandbox.internal.generated.invoker.ApiClient;

import java.net.URI;
import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Main entry point for the CubeSandbox Java SDK.
 *
 * <p>Instances are thread-safe and immutable once built via {@link #builder()}. Sub-clients are grouped
 * by domain ({@link #health()}, {@link #sandboxes()}, {@link #snapshots()}, {@link #templates()}, and
 * {@link #volumes()}) and hide all internal OpenAPI-generated classes behind stable public models.</p>
 */
public final class CubeSandboxClient {
    /** Default HTTP connection timeout. */
    public static final Duration DEFAULT_CONNECT_TIMEOUT = Duration.ofSeconds(10);
    /** Default HTTP read/request timeout. */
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
        ObjectMapper mapper = apiClient.getObjectMapper()
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        apiClient.setObjectMapper(mapper);
        apiClient.updateBaseUri(this.baseUrl);
        apiClient.setConnectTimeout(builder.connectTimeout);
        apiClient.setReadTimeout(builder.readTimeout);

        String apiKey = builder.apiKey;
        String bearerToken = builder.bearerToken;
        Map<String, String> extraHeaders = builder.headers.isEmpty()
                ? Collections.emptyMap()
                : Collections.unmodifiableMap(new LinkedHashMap<>(builder.headers));

        if (hasText(apiKey) || hasText(bearerToken) || !extraHeaders.isEmpty()) {
            apiClient.setRequestInterceptor(requestBuilder -> {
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
     * Returns a new builder for {@link CubeSandboxClient}.
     *
     * @return a new builder instance
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns the normalized base URL configured for this client.
     *
     * @return base URL without trailing slash
     */
    public String getBaseUrl() {
        return baseUrl;
    }

    /**
     * Returns the active retry policy configured for this client.
     *
     * @return retry policy
     */
    public RetryPolicy getRetryPolicy() {
        return retryPolicy;
    }

    /**
     * Returns the health sub-client.
     *
     * @return {@link HealthClient}
     */
    public HealthClient health() {
        return healthClient;
    }

    /**
     * Returns the sandboxes sub-client.
     *
     * @return {@link SandboxesClient}
     */
    public SandboxesClient sandboxes() {
        return sandboxesClient;
    }

    /**
     * Returns the snapshots sub-client.
     *
     * @return {@link SnapshotsClient}
     */
    public SnapshotsClient snapshots() {
        return snapshotsClient;
    }

    /**
     * Returns the templates sub-client.
     *
     * @return {@link TemplatesClient}
     */
    public TemplatesClient templates() {
        return templatesClient;
    }

    /**
     * Returns the volumes sub-client.
     *
     * @return {@link VolumesClient}
     */
    public VolumesClient volumes() {
        return volumesClient;
    }

    private static String normalizeBaseUrl(String raw) {
        if (!hasText(raw)) {
            throw new IllegalArgumentException("baseUrl must not be null or blank");
        }
        String trimmed = raw.trim();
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
     * Builder for {@link CubeSandboxClient}.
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
         * Sets the CubeAPI base URL (required), e.g. {@code https://your-cubesandbox-host/cubeapi/v1}.
         *
         * @param baseUrl base URL including scheme and host
         * @return this builder
         */
        public Builder baseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
            return this;
        }

        /**
         * Sets the API key sent in the {@code X-API-Key} header.
         *
         * @param apiKey API key
         * @return this builder
         */
        public Builder apiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }

        /**
         * Sets the JWT/Bearer token sent in the {@code Authorization: Bearer ...} header.
         *
         * @param bearerToken bearer token
         * @return this builder
         */
        public Builder bearerToken(String bearerToken) {
            this.bearerToken = bearerToken;
            return this;
        }

        /**
         * Sets the TCP connection timeout.
         *
         * @param connectTimeout non-null, positive connection timeout
         * @return this builder
         */
        public Builder connectTimeout(Duration connectTimeout) {
            validateTimeout(connectTimeout, "connectTimeout");
            this.connectTimeout = connectTimeout;
            return this;
        }

        /**
         * Sets the HTTP request/read timeout.
         *
         * @param readTimeout non-null, positive read timeout
         * @return this builder
         */
        public Builder readTimeout(Duration readTimeout) {
            validateTimeout(readTimeout, "readTimeout");
            this.readTimeout = readTimeout;
            return this;
        }

        /**
         * Convenience method setting both connection and read timeouts to the same duration.
         *
         * @param timeout non-null, positive timeout duration
         * @return this builder
         */
        public Builder timeout(Duration timeout) {
            validateTimeout(timeout, "timeout");
            this.connectTimeout = timeout;
            this.readTimeout = timeout;
            return this;
        }

        /**
         * Sets the maximum number of automatic retries on {@code 503} responses carrying {@code Retry-After}.
         *
         * @param maxRetries non-negative retry count
         * @return this builder
         */
        public Builder maxRetries(int maxRetries) {
            if (maxRetries < 0) {
                throw new IllegalArgumentException("maxRetries must be >= 0");
            }
            this.maxRetries = maxRetries;
            return this;
        }

        /**
         * Sets the upper bound on per-retry sleep delay when honoring {@code Retry-After}.
         *
         * @param maxRetryDelay non-negative maximum delay
         * @return this builder
         */
        public Builder maxRetryDelay(Duration maxRetryDelay) {
            if (maxRetryDelay != null && maxRetryDelay.isNegative()) {
                throw new IllegalArgumentException("maxRetryDelay must not be negative");
            }
            this.maxRetryDelay = maxRetryDelay;
            return this;
        }

        /**
         * Sets an explicit {@link RetryPolicy}.
         *
         * @param retryPolicy retry policy
         * @return this builder
         */
        public Builder retryPolicy(RetryPolicy retryPolicy) {
            this.retryPolicy = retryPolicy;
            return this;
        }

        /**
         * Adds a custom HTTP header sent with every request.
         *
         * @param name header name
         * @param value header value
         * @return this builder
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
         * Adds multiple custom HTTP headers sent with every request.
         *
         * @param headers header map
         * @return this builder
         */
        public Builder headers(Map<String, String> headers) {
            if (headers != null) {
                headers.forEach(this::header);
            }
            return this;
        }

        /**
         * Builds a thread-safe, immutable {@link CubeSandboxClient}.
         *
         * @return a new {@link CubeSandboxClient}
         */
        public CubeSandboxClient build() {
            return new CubeSandboxClient(this);
        }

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
