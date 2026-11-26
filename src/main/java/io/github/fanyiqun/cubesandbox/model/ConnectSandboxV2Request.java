package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * {@code POST /v2/sandboxes/{sandboxId}/connect} V2 连接（或唤醒）沙箱请求体。
 */
public class ConnectSandboxV2Request {
    private Integer timeout;
    private Boolean memory;

    /**
     * 创建空的 {@link ConnectSandboxV2Request} 实例。
     */
    public ConnectSandboxV2Request() {
    }

    private ConnectSandboxV2Request(Builder builder) {
        this.timeout = builder.timeout;
        this.memory = builder.memory;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 空闲超时时间（单位：秒） */
    public Integer getTimeout() {
        return timeout;
    }

    /** @return 唤醒已暂停沙箱时是否从内存快照恢复（服务端默认 {@code true}） */
    public Boolean getMemory() {
        return memory;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ConnectSandboxV2Request that)) {
            return false;
        }
        return Objects.equals(timeout, that.timeout) && Objects.equals(memory, that.memory);
    }

    @Override
    public int hashCode() {
        return Objects.hash(timeout, memory);
    }

    @Override
    public String toString() {
        return "ConnectSandboxV2Request{timeout=" + timeout + ", memory=" + memory + '}';
    }

    /** {@link ConnectSandboxV2Request} 的建造器。 */
    public static final class Builder {
        private Integer timeout;
        private Boolean memory;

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

        /**
         * @param memory 是否从内存快照恢复
         * @return 当前建造器
         */
        public Builder memory(Boolean memory) {
            this.memory = memory;
            return this;
        }

        /** @return 新的 {@link ConnectSandboxV2Request} 实例 */
        public ConnectSandboxV2Request build() {
            return new ConnectSandboxV2Request(this);
        }
    }
}
