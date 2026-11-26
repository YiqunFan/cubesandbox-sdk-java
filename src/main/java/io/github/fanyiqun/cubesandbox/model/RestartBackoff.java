package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Backoff configuration between sandbox restarts.
 */
public class RestartBackoff {
    private Integer initialIntervalSecond;
    private Double jitter;
    private Integer maxIntervalSecond;
    private Integer maxRestarts;
    private Double multiplier;
    private Integer stableDurationSecond;

    /**
     * Creates an empty {@link RestartBackoff}.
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
     * Returns a new builder for {@link RestartBackoff}.
     *
     * @return a new builder instance
     */
    public static Builder builder() {
        return new Builder();
    }

    /** @return initial backoff interval in seconds */
    public Integer getInitialIntervalSecond() {
        return initialIntervalSecond;
    }

    /** @return jitter factor */
    public Double getJitter() {
        return jitter;
    }

    /** @return maximum backoff interval in seconds */
    public Integer getMaxIntervalSecond() {
        return maxIntervalSecond;
    }

    /** @return maximum restart count ({@code 0} means unlimited) */
    public Integer getMaxRestarts() {
        return maxRestarts;
    }

    /** @return exponential backoff multiplier */
    public Double getMultiplier() {
        return multiplier;
    }

    /** @return duration in seconds after which restart count resets */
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
     * Builder for {@link RestartBackoff}.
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

        /** @param initialIntervalSecond initial interval in seconds @return this builder */
        public Builder initialIntervalSecond(Integer initialIntervalSecond) {
            this.initialIntervalSecond = initialIntervalSecond;
            return this;
        }

        /** @param jitter jitter factor @return this builder */
        public Builder jitter(Double jitter) {
            this.jitter = jitter;
            return this;
        }

        /** @param maxIntervalSecond maximum interval in seconds @return this builder */
        public Builder maxIntervalSecond(Integer maxIntervalSecond) {
            this.maxIntervalSecond = maxIntervalSecond;
            return this;
        }

        /** @param maxRestarts maximum restart count @return this builder */
        public Builder maxRestarts(Integer maxRestarts) {
            this.maxRestarts = maxRestarts;
            return this;
        }

        /** @param multiplier backoff multiplier @return this builder */
        public Builder multiplier(Double multiplier) {
            this.multiplier = multiplier;
            return this;
        }

        /** @param stableDurationSecond stable duration in seconds @return this builder */
        public Builder stableDurationSecond(Integer stableDurationSecond) {
            this.stableDurationSecond = stableDurationSecond;
            return this;
        }

        /** @return a new {@link RestartBackoff} */
        public RestartBackoff build() {
            return new RestartBackoff(this);
        }
    }
}
