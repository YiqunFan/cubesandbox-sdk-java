package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * {@code POST /sandboxes/{sandboxId}/timeout} 更新沙箱空闲超时请求体。
 */
public class SetSandboxTimeoutRequest {
    private Integer timeout;

    /**
     * 创建空的 {@link SetSandboxTimeoutRequest} 实例。
     */
    public SetSandboxTimeoutRequest() {
    }

    private SetSandboxTimeoutRequest(Builder builder) {
        this.timeout = builder.timeout;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 新的空闲超时时长（单位：秒） */
    public Integer getTimeout() {
        return timeout;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SetSandboxTimeoutRequest that)) {
            return false;
        }
        return Objects.equals(timeout, that.timeout);
    }

    @Override
    public int hashCode() {
        return Objects.hash(timeout);
    }

    @Override
    public String toString() {
        return "SetSandboxTimeoutRequest{timeout=" + timeout + '}';
    }

    /** {@link SetSandboxTimeoutRequest} 的建造器。 */
    public static final class Builder {
        private Integer timeout;

        private Builder() {
        }

        /**
         * @param timeout 空闲超时秒数（必填）
         * @return 当前建造器
         */
        public Builder timeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }

        /**
         * 构建 {@link SetSandboxTimeoutRequest} 实例。
         *
         * @return 新的 {@link SetSandboxTimeoutRequest} 实例
         * @throws IllegalArgumentException 当 {@code timeout} 为 {@code null} 时抛出
         */
        public SetSandboxTimeoutRequest build() {
            if (timeout == null) {
                throw new IllegalArgumentException("timeout must not be null");
            }
            return new SetSandboxTimeoutRequest(this);
        }
    }
}
