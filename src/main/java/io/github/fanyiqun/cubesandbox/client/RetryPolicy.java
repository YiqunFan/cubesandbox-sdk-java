package io.github.fanyiqun.cubesandbox.client;

import java.time.Duration;
import java.util.Objects;

/**
 * 瞬态 {@code 503 Service Unavailable} 且携带 {@code Retry-After} 响应头时的自动重试策略配置。
 *
 * <p>实例不可变且线程安全。默认配置为最多重试 {@link #DEFAULT_MAX_RETRIES} 次（3 次），
 * 单次重试等待上限为 {@link #DEFAULT_MAX_RETRY_DELAY}（60 秒）。</p>
 */
public final class RetryPolicy {
    /**
     * 默认最大重试次数（不含首次请求）：{@value} 次。
     */
    public static final int DEFAULT_MAX_RETRIES = 3;

    /**
     * 默认单次重试等待时间上限：60 秒，防止服务端返回过大的 {@code Retry-After} 导致线程长时间阻塞。
     */
    public static final Duration DEFAULT_MAX_RETRY_DELAY = Duration.ofSeconds(60);

    private final int maxRetries;
    private final Duration maxRetryDelay;

    /**
     * 使用默认参数创建 {@link RetryPolicy}（{@code maxRetries = 3}，{@code maxRetryDelay = 60s}）。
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
     * 返回默认重试策略实例。
     *
     * @return 默认 {@link RetryPolicy}
     */
    public static RetryPolicy defaultPolicy() {
        return new RetryPolicy();
    }

    /**
     * 返回禁用自动重试的策略实例（{@code maxRetries = 0}）。
     *
     * @return 不重试的 {@link RetryPolicy}
     */
    public static RetryPolicy noRetries() {
        return builder().maxRetries(0).build();
    }

    /**
     * 返回用于构建 {@link RetryPolicy} 的流式建造器。
     *
     * @return 新的建造器实例
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * 返回首次请求失败（{@code 503 + Retry-After}）后的最大重试次数。
     *
     * @return 最大重试次数（{@code >= 0}）
     */
    public int getMaxRetries() {
        return maxRetries;
    }

    /**
     * 返回单次重试等待时间的上限；当 {@code Retry-After} 超过该值时会被截断到此上限。
     *
     * @return 单次等待上限，若为 {@code null} 则表示不设上限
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
     * {@link RetryPolicy} 的建造器。
     */
    public static final class Builder {
        private int maxRetries = DEFAULT_MAX_RETRIES;
        private Duration maxRetryDelay = DEFAULT_MAX_RETRY_DELAY;

        private Builder() {
        }

        /**
         * 设置最大重试次数（不含首次调用）。
         *
         * @param maxRetries 非负整数重试次数
         * @return 当前建造器
         * @throws IllegalArgumentException 当 {@code maxRetries < 0} 时抛出
         */
        public Builder maxRetries(int maxRetries) {
            // 负值无意义，提前在构建阶段快速失败
            if (maxRetries < 0) {
                throw new IllegalArgumentException("maxRetries must be >= 0");
            }
            this.maxRetries = maxRetries;
            return this;
        }

        /**
         * 设置单次重试的最大等待时长上限。
         *
         * @param maxRetryDelay 非负最大等待时长；传入 {@code null} 表示不限制单次等待时长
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
         * 构建不可变的 {@link RetryPolicy} 实例。
         *
         * @return 新的 {@link RetryPolicy} 实例
         */
        public RetryPolicy build() {
            return new RetryPolicy(this);
        }
    }
}
