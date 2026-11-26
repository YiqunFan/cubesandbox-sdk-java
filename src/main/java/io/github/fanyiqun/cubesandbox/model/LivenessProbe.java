package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * 沙箱运行时存活健康检查探针配置。
 */
public class LivenessProbe {
    private Integer failureThreshold;
    private LivenessHttpGet httpGet;
    private Integer initialDelaySecond;
    private Integer periodSecond;
    private Integer probeTimeoutSecond;
    private LivenessTcp tcpSocket;

    /**
     * 创建空的 {@link LivenessProbe} 实例。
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
     * 返回 {@link LivenessProbe} 建造器。
     *
     * @return 新的建造器实例
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * 返回判定探针失败所需的连续失败次数阈值。
     *
     * @return 连续失败阈值，未设置时返回 {@code null}
     */
    public Integer getFailureThreshold() {
        return failureThreshold;
    }

    /**
     * 返回 HTTP GET 探针配置。
     *
     * @return HTTP GET 探针配置，未设置时返回 {@code null}
     */
    public LivenessHttpGet getHttpGet() {
        return httpGet;
    }

    /**
     * 返回容器启动后首次执行探测前的初始延迟时间（单位：秒）。
     *
     * @return 初始延迟秒数，未设置时返回 {@code null}
     */
    public Integer getInitialDelaySecond() {
        return initialDelaySecond;
    }

    /**
     * 返回相邻两次探测的执行周期（单位：秒）。
     *
     * @return 探测间隔秒数，未设置时返回 {@code null}
     */
    public Integer getPeriodSecond() {
        return periodSecond;
    }

    /**
     * 返回单次探测请求的超时时间（单位：秒）。
     *
     * @return 单次探测超时秒数，未设置时返回 {@code null}
     */
    public Integer getProbeTimeoutSecond() {
        return probeTimeoutSecond;
    }

    /**
     * 返回 TCP 端口探针配置。
     *
     * @return TCP 探针配置，未设置时返回 {@code null}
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
     * {@link LivenessProbe} 的建造器。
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
         * 设置连续失败次数阈值。
         *
         * @param failureThreshold 失败阈值
         * @return 当前建造器
         */
        public Builder failureThreshold(Integer failureThreshold) {
            this.failureThreshold = failureThreshold;
            return this;
        }

        /**
         * 设置 HTTP GET 探针配置。
         *
         * @param httpGet HTTP GET 探针配置
         * @return 当前建造器
         */
        public Builder httpGet(LivenessHttpGet httpGet) {
            this.httpGet = httpGet;
            return this;
        }

        /**
         * 设置启动后首次探测的初始延迟秒数。
         *
         * @param initialDelaySecond 初始延迟（秒）
         * @return 当前建造器
         */
        public Builder initialDelaySecond(Integer initialDelaySecond) {
            this.initialDelaySecond = initialDelaySecond;
            return this;
        }

        /**
         * 设置探测周期秒数。
         *
         * @param periodSecond 探测周期（秒）
         * @return 当前建造器
         */
        public Builder periodSecond(Integer periodSecond) {
            this.periodSecond = periodSecond;
            return this;
        }

        /**
         * 设置单次探测超时秒数。
         *
         * @param probeTimeoutSecond 单次探测超时（秒）
         * @return 当前建造器
         */
        public Builder probeTimeoutSecond(Integer probeTimeoutSecond) {
            this.probeTimeoutSecond = probeTimeoutSecond;
            return this;
        }

        /**
         * 设置 TCP 端口探针配置。
         *
         * @param tcpSocket TCP 探针配置
         * @return 当前建造器
         */
        public Builder tcpSocket(LivenessTcp tcpSocket) {
            this.tcpSocket = tcpSocket;
            return this;
        }

        /**
         * 构建 {@link LivenessProbe} 实例。
         *
         * @return 新的 {@link LivenessProbe} 实例
         */
        public LivenessProbe build() {
            return new LivenessProbe(this);
        }
    }
}
