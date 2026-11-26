package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * 沙箱存活探针 {@link LivenessProbe} 中的 TCP 端口连通性检查配置。
 */
public class LivenessTcp {
    private Integer port;

    /**
     * 创建空的 {@link LivenessTcp} 实例。
     */
    public LivenessTcp() {
    }

    private LivenessTcp(Builder builder) {
        this.port = builder.port;
    }

    /**
     * 返回 {@link LivenessTcp} 建造器。
     *
     * @return 新的建造器实例
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * 返回要检查连通性的目标 TCP 端口号。
     *
     * @return 探测端口号
     */
    public Integer getPort() {
        return port;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LivenessTcp that)) {
            return false;
        }
        return Objects.equals(port, that.port);
    }

    @Override
    public int hashCode() {
        return Objects.hash(port);
    }

    @Override
    public String toString() {
        return "LivenessTcp{" +
                "port=" + port +
                '}';
    }

    /**
     * {@link LivenessTcp} 的建造器。
     */
    public static final class Builder {
        private Integer port;

        private Builder() {
        }

        /**
         * 设置目标 TCP 端口号。
         *
         * @param port 探测端口号
         * @return 当前建造器
         */
        public Builder port(Integer port) {
            this.port = port;
            return this;
        }

        /**
         * 构建 {@link LivenessTcp} 实例。
         *
         * @return 新的 {@link LivenessTcp} 实例
         */
        public LivenessTcp build() {
            return new LivenessTcp(this);
        }
    }
}
