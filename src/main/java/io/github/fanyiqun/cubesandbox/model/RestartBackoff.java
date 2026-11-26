package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * 沙箱容器自动重启之间的指数退避配置。
 */
public class RestartBackoff {
    private Integer initialIntervalSecond;
    private Double jitter;
    private Integer maxIntervalSecond;
    private Integer maxRestarts;
    private Double multiplier;
    private Integer stableDurationSecond;

    /**
     * 创建空的 {@link RestartBackoff} 实例。
     */
    public RestartBackoff() {
    }

    private RestartBackoff(Builder builder) {
        this.initialIntervalSecond = builder.initialIntervalSecond;
        this.jitter = builder.jitter;
        this.maxIntervalSecond = builder.maxIntervalSecond;
        this.maxRestarts = builder.maxRestarts;
        this.multiplier = builder.multiplier;
        this.stableDurationSecond = builder.stableDurationSecond;
    }

    /**
     * 返回 {@link RestartBackoff} 建造器。
     *
     * @return 新的建造器实例
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * 返回初始重启退避间隔（单位：秒）。
     *
     * @return 初始退避间隔（秒）
     */
    public Integer getInitialIntervalSecond() {
        return initialIntervalSecond;
    }

    /**
     * 返回退避随机抖动系数。
     *
     * @return 抖动因子
     */
    public Double getJitter() {
        return jitter;
    }

    /**
     * 返回最大退避等待间隔上限（单位：秒）。
     *
     * @return 最大退避间隔（秒）
     */
    public Integer getMaxIntervalSecond() {
        return maxIntervalSecond;
    }

    /**
     * 返回最大自动重启次数限制（{@code 0} 表示不限次数）。
     *
     * @return 最大重启次数
     */
    public Integer getMaxRestarts() {
        return maxRestarts;
    }

    /**
     * 返回指数退避乘数因子。
     *
     * @return 退避乘数
     */
    public Double getMultiplier() {
        return multiplier;
    }

    /**
     * 返回沙箱稳定运行多久后重置重启计数（单位：秒）。
     *
     * @return 稳定重置时长（秒）
     */
    public Integer getStableDurationSecond() {
        return stableDurationSecond;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RestartBackoff that)) {
            return false;
        }
        return Objects.equals(initialIntervalSecond, that.initialIntervalSecond)
                && Objects.equals(jitter, that.jitter)
                && Objects.equals(maxIntervalSecond, that.maxIntervalSecond)
                && Objects.equals(maxRestarts, that.maxRestarts)
                && Objects.equals(multiplier, that.multiplier)
                && Objects.equals(stableDurationSecond, that.stableDurationSecond);
    }

    @Override
    public int hashCode() {
        return Objects.hash(initialIntervalSecond, jitter, maxIntervalSecond, maxRestarts, multiplier, stableDurationSecond);
    }

    @Override
    public String toString() {
        return "RestartBackoff{" +
                "initialIntervalSecond=" + initialIntervalSecond +
                ", jitter=" + jitter +
                ", maxIntervalSecond=" + maxIntervalSecond +
                ", maxRestarts=" + maxRestarts +
                ", multiplier=" + multiplier +
                ", stableDurationSecond=" + stableDurationSecond +
                '}';
    }

    /**
     * {@link RestartBackoff} 的建造器。
     */
    public static final class Builder {
        private Integer initialIntervalSecond;
        private Double jitter;
        private Integer maxIntervalSecond;
        private Integer maxRestarts;
        private Double multiplier;
        private Integer stableDurationSecond;

        private Builder() {
        }

        /**
         * @param initialIntervalSecond 初始退避间隔（秒）
         * @return 当前建造器
         */
        public Builder initialIntervalSecond(Integer initialIntervalSecond) {
            this.initialIntervalSecond = initialIntervalSecond;
            return this;
        }

        /**
         * @param jitter 随机抖动系数
         * @return 当前建造器
         */
        public Builder jitter(Double jitter) {
            this.jitter = jitter;
            return this;
        }

        /**
         * @param maxIntervalSecond 最大退避间隔（秒）
         * @return 当前建造器
         */
        public Builder maxIntervalSecond(Integer maxIntervalSecond) {
            this.maxIntervalSecond = maxIntervalSecond;
            return this;
        }

        /**
         * @param maxRestarts 最大重启次数（{@code 0} 表示无限制）
         * @return 当前建造器
         */
        public Builder maxRestarts(Integer maxRestarts) {
            this.maxRestarts = maxRestarts;
            return this;
        }

        /**
         * @param multiplier 指数退避乘数
         * @return 当前建造器
         */
        public Builder multiplier(Double multiplier) {
            this.multiplier = multiplier;
            return this;
        }

        /**
         * @param stableDurationSecond 重置计数所需的稳定运行时长（秒）
         * @return 当前建造器
         */
        public Builder stableDurationSecond(Integer stableDurationSecond) {
            this.stableDurationSecond = stableDurationSecond;
            return this;
        }

        /** @return 新的 {@link RestartBackoff} 实例 */
        public RestartBackoff build() {
            return new RestartBackoff(this);
        }
    }
}
