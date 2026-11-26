package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Runtime liveness health check applied to a sandbox.
 */
public class LivenessProbe {
    private Integer failureThreshold;
    private LivenessHttpGet httpGet;
    private Integer initialDelaySecond;
    private Integer periodSecond;
    private Integer probeTimeoutSecond;
    private LivenessTcp tcpSocket;

    /**
     * Creates an empty {@link LivenessProbe}.
     */
    public LivenessProbe() {
    }

    private LivenessProbe(Builder builder) {
        this.failureThreshold = builder.failureThreshold;
        this.httpGet = builder.httpGet;
        this.initialDelaySecond = builder.initialDelaySecond;
        this.periodSecond = builder.periodSecond;
        this.probeTimeoutSecond = builder.probeTimeoutSecond;
        this.tcpSocket = builder.tcpSocket;
    }

    /**
     * Returns a new builder for {@link LivenessProbe}.
     *
     * @return a new builder instance
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns the consecutive failure threshold before the probe fails.
     *
     * @return failure threshold, or {@code null}
     */
    public Integer getFailureThreshold() {
        return failureThreshold;
    }

    /**
     * Returns the HTTP GET probe configuration.
     *
     * @return HTTP GET probe, or {@code null}
     */
    public LivenessHttpGet getHttpGet() {
        return httpGet;
    }

    /**
     * Returns the initial delay in seconds before probing begins.
     *
     * @return initial delay in seconds, or {@code null}
     */
    public Integer getInitialDelaySecond() {
        return initialDelaySecond;
    }

    /**
     * Returns the probe interval in seconds.
     *
     * @return period in seconds, or {@code null}
     */
    public Integer getPeriodSecond() {
        return periodSecond;
    }

    /**
     * Returns the per-probe timeout in seconds.
     *
     * @return probe timeout in seconds, or {@code null}
     */
    public Integer getProbeTimeoutSecond() {
        return probeTimeoutSecond;
    }

    /**
     * Returns the TCP socket probe configuration.
     *
     * @return TCP probe, or {@code null}
     */
    public LivenessTcp getTcpSocket() {
        return tcpSocket;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LivenessProbe that)) {
            return false;
        }
        return Objects.equals(failureThreshold, that.failureThreshold)
                && Objects.equals(httpGet, that.httpGet)
                && Objects.equals(initialDelaySecond, that.initialDelaySecond)
                && Objects.equals(periodSecond, that.periodSecond)
                && Objects.equals(probeTimeoutSecond, that.probeTimeoutSecond)
                && Objects.equals(tcpSocket, that.tcpSocket);
    }

    @Override
    public int hashCode() {
        return Objects.hash(failureThreshold, httpGet, initialDelaySecond, periodSecond, probeTimeoutSecond, tcpSocket);
    }

    @Override
    public String toString() {
        return "LivenessProbe{" +
                "failureThreshold=" + failureThreshold +
                ", httpGet=" + httpGet +
                ", initialDelaySecond=" + initialDelaySecond +
                ", periodSecond=" + periodSecond +
                ", probeTimeoutSecond=" + probeTimeoutSecond +
                ", tcpSocket=" + tcpSocket +
                '}';
    }

    /**
     * Builder for {@link LivenessProbe}.
     */
    public static final class Builder {
        private Integer failureThreshold;
        private LivenessHttpGet httpGet;
        private Integer initialDelaySecond;
        private Integer periodSecond;
        private Integer probeTimeoutSecond;
        private LivenessTcp tcpSocket;

        private Builder() {
        }

        /**
         * Sets the consecutive failure threshold.
         *
         * @param failureThreshold failure threshold
         * @return this builder
         */
        public Builder failureThreshold(Integer failureThreshold) {
            this.failureThreshold = failureThreshold;
            return this;
        }

        /**
         * Sets the HTTP GET probe configuration.
         *
         * @param httpGet HTTP GET probe
         * @return this builder
         */
        public Builder httpGet(LivenessHttpGet httpGet) {
            this.httpGet = httpGet;
            return this;
        }

        /**
         * Sets the initial delay in seconds before probing begins.
         *
         * @param initialDelaySecond initial delay in seconds
         * @return this builder
         */
        public Builder initialDelaySecond(Integer initialDelaySecond) {
            this.initialDelaySecond = initialDelaySecond;
            return this;
        }

        /**
         * Sets the probe interval in seconds.
         *
         * @param periodSecond period in seconds
         * @return this builder
         */
        public Builder periodSecond(Integer periodSecond) {
            this.periodSecond = periodSecond;
            return this;
        }

        /**
         * Sets the per-probe timeout in seconds.
         *
         * @param probeTimeoutSecond probe timeout in seconds
         * @return this builder
         */
        public Builder probeTimeoutSecond(Integer probeTimeoutSecond) {
            this.probeTimeoutSecond = probeTimeoutSecond;
            return this;
        }

        /**
         * Sets the TCP socket probe configuration.
         *
         * @param tcpSocket TCP probe
         * @return this builder
         */
        public Builder tcpSocket(LivenessTcp tcpSocket) {
            this.tcpSocket = tcpSocket;
            return this;
        }

        /**
         * Builds the {@link LivenessProbe}.
         *
         * @return a new {@link LivenessProbe}
         */
        public LivenessProbe build() {
            return new LivenessProbe(this);
        }
    }
}
