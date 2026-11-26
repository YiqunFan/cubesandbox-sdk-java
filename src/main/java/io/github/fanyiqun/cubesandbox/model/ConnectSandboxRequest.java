package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * {@code POST /sandboxes/{sandboxId}/connect} 连接（或唤醒）沙箱请求体。
 */
public class ConnectSandboxRequest {
    private Integer timeout;

    /**
     * 创建空的 {@link ConnectSandboxRequest} 实例。
     */
    public ConnectSandboxRequest() {
    }

    private ConnectSandboxRequest(Builder builder) {
        this.timeout = builder.timeout;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 空闲超时时间（单位：秒；{@code -1} 表示永不过期，正数表示保证最小剩余存活秒数） */
    public Integer getTimeout() {
        return timeout;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ConnectSandboxRequest that)) {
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
        return "ConnectSandboxRequest{timeout=" + timeout + '}';
    }

    /** {@link ConnectSandboxRequest} 的建造器。 */
    public static final class Builder {
        private Integer timeout;

        private Builder() {
        }

        /**
         * @param timeout 空闲超时秒数
         * @return 当前建造器
         */
        public Builder timeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }

        /** @return 新的 {@link ConnectSandboxRequest} 实例 */
        public ConnectSandboxRequest build() {
            return new ConnectSandboxRequest(this);
        }
    }
}
