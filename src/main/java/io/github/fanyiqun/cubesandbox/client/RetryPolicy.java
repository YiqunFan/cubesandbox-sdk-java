package io.github.fanyiqun.cubesandbox.client;

import java.time.Duration;
import java.util.Objects;

/**
 * Retry configuration for transient {@code 503 Service Unavailable} responses carrying a {@code Retry-After} header.
 */
public final class RetryPolicy {
    /**
     * Default maximum number of retry attempts.
     */
    public static final int DEFAULT_MAX_RETRIES = 3;

    /**
     * Default cap on the per-attempt sleep duration derived from {@code Retry-After}.
     */
    public static final Duration DEFAULT_MAX_RETRY_DELAY = Duration.ofSeconds(60);

    private final int maxRetries;
    private final Duration maxRetryDelay;

    /**
     * Creates a {@link RetryPolicy} with default settings ({@code maxRetries=3}, {@code maxRetryDelay=60s}).
     */
    public RetryPolicy() {
        this.maxRetries = DEFAULT_MAX_RETRIES;
        this.maxRetryDelay = DEFAULT_MAX_RETRY_DELAY;
    }

    private RetryPolicy(Builder builder) {
        this.maxRetries = builder.maxRetries;
        this.maxRetryDelay = builder.maxRetryDelay;
    }

    /**
     * Returns the default retry policy.
     *
     * @return default {@link RetryPolicy}
     */
    public static RetryPolicy defaultPolicy() {
        return new RetryPolicy();
    }

    /**
     * Returns a retry policy with retries disabled ({@code maxRetries = 0}).
     *
     * @return no-retry {@link RetryPolicy}
     */
    public static RetryPolicy noRetries() {
        return builder().maxRetries(0).build();
    }

    /**
     * Returns a new builder for {@link RetryPolicy}.
     *
     * @return a new builder instance
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns the maximum number of retry attempts after the initial request fails with {@code 503 + Retry-After}.
     *
     * @return maximum retry attempts ({@code >= 0})
     */
    public int getMaxRetries() {
        return maxRetries;
    }

    /**
     * Returns the maximum delay allowed for a single retry wait.
     *
     * @return maximum per-attempt delay, or {@code null} if uncapped
     */
    public Duration getMaxRetryDelay() {
        return maxRetryDelay;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RetryPolicy that)) {
            return false;
        }
        return maxRetries == that.maxRetries && Objects.equals(maxRetryDelay, that.maxRetryDelay);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maxRetries, maxRetryDelay);
    }

    @Override
    public String toString() {
        return "RetryPolicy{" +
                "maxRetries=" + maxRetries +
                ", maxRetryDelay=" + maxRetryDelay +
                '}';
    }

    /**
     * Builder for {@link RetryPolicy}.
     */
    public static final class Builder {
        private int maxRetries = DEFAULT_MAX_RETRIES;
        private Duration maxRetryDelay = DEFAULT_MAX_RETRY_DELAY;

        private Builder() {
        }

        /**
         * Sets the maximum number of retry attempts.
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
         * Sets the upper bound on how long a single retry will wait.
         *
         * @param maxRetryDelay non-negative maximum retry delay, or {@code null} for uncapped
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
         * Builds the {@link RetryPolicy}.
         *
         * @return a new {@link RetryPolicy}
         */
        public RetryPolicy build() {
            return new RetryPolicy(this);
        }
    }
}
