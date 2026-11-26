package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * {@code GET /health} 健康检查接口响应。
 */
public class HealthResponse {
    private String status;

    /**
     * 创建空的 {@link HealthResponse} 实例。
     */
    public HealthResponse() {
    }

    private HealthResponse(Builder builder) {
        this.status = builder.status;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 服务端健康状态字符串（如 {@code "ok"}） */
    public String getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HealthResponse that)) {
            return false;
        }
        return Objects.equals(status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status);
    }

    @Override
    public String toString() {
        return "HealthResponse{status='" + status + '\'' + '}';
    }

    /** {@link HealthResponse} 的建造器。 */
    public static final class Builder {
        private String status;

        private Builder() {
        }

        /**
         * @param status 健康状态字符串
         * @return 当前建造器
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /** @return 新的 {@link HealthResponse} 实例 */
        public HealthResponse build() {
            return new HealthResponse(this);
        }
    }
}
