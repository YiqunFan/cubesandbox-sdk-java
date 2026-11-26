package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * 沙箱存活探针 {@link LivenessProbe} 中的 HTTP GET 检查配置。
 */
public class LivenessHttpGet {
    private String path;
    private Integer port;

    /**
     * 创建空的 {@link LivenessHttpGet} 实例。
     */
    public LivenessHttpGet() {
    }

    private LivenessHttpGet(Builder builder) {
        this.path = builder.path;
        this.port = builder.port;
    }

    /**
     * 返回 {@link LivenessHttpGet} 建造器。
     *
     * @return 新的建造器实例
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * 返回 HTTP 探测请求路径。
     *
     * @return 探测路径，未设置时返回 {@code null}
     */
    public String getPath() {
        return path;
    }

    /**
     * 返回目标探测 TCP 端口号。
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
        if (!(o instanceof LivenessHttpGet that)) {
            return false;
        }
        return Objects.equals(path, that.path) && Objects.equals(port, that.port);
    }

    @Override
    public int hashCode() {
        return Objects.hash(path, port);
    }

    @Override
    public String toString() {
        return "LivenessHttpGet{" +
                "path='" + path + '\'' +
                ", port=" + port +
                '}';
    }

    /**
     * {@link LivenessHttpGet} 的建造器。
     */
    public static final class Builder {
        private String path;
        private Integer port;

        private Builder() {
        }

        /**
         * 设置要探测的 HTTP 请求路径。
         *
         * @param path 探测路径（如 {@code /healthz}）
         * @return 当前建造器
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * 设置目标探测 TCP 端口号。
         *
         * @param port 探测端口号
         * @return 当前建造器
         */
        public Builder port(Integer port) {
            this.port = port;
            return this;
        }

        /**
         * 构建 {@link LivenessHttpGet} 实例。
         *
         * @return 新的 {@link LivenessHttpGet} 实例
         */
        public LivenessHttpGet build() {
            return new LivenessHttpGet(this);
        }
    }
}
