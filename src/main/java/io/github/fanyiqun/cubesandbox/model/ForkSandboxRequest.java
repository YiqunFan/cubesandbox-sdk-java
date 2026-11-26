package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * {@code POST /sandboxes/{sandboxId}/fork} 沙箱分叉请求体。
 */
public class ForkSandboxRequest {
    private Integer count;
    private String mode;
    private Integer timeout;

    /**
     * 创建空的 {@link ForkSandboxRequest} 实例。
     */
    public ForkSandboxRequest() {
    }

    private ForkSandboxRequest(Builder builder) {
        this.count = builder.count;
        this.mode = builder.mode;
        this.timeout = builder.timeout;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 要派生分叉出的沙箱数量（范围 1..100） */
    public Integer getCount() {
        return count;
    }

    /** @return 共享分叉快照所使用的快照模式（{@code "full"} 或 {@code "fs-only"}） */
    public String getMode() {
        return mode;
    }

    /** @return 为每个分叉沙箱设置的空闲超时时长（单位：秒） */
    public Integer getTimeout() {
        return timeout;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ForkSandboxRequest that)) {
            return false;
        }
        return Objects.equals(count, that.count)
                && Objects.equals(mode, that.mode)
                && Objects.equals(timeout, that.timeout);
    }

    @Override
    public int hashCode() {
        return Objects.hash(count, mode, timeout);
    }

    @Override
    public String toString() {
        return "ForkSandboxRequest{count=" + count + ", mode='" + mode + "', timeout=" + timeout + '}';
    }

    /** {@link ForkSandboxRequest} 的建造器。 */
    public static final class Builder {
        private Integer count;
        private String mode;
        private Integer timeout;

        private Builder() {
        }

        /**
         * @param count 分叉沙箱数量（1..100）
         * @return 当前建造器
         */
        public Builder count(Integer count) {
            this.count = count;
            return this;
        }

        /**
         * @param mode 快照模式字符串
         * @return 当前建造器
         */
        public Builder mode(String mode) {
            this.mode = mode;
            return this;
        }

        /**
         * @param mode 快照模式枚举
         * @return 当前建造器
         */
        public Builder mode(SnapshotMode mode) {
            this.mode = mode == null ? null : mode.getValue();
            return this;
        }

        /**
         * @param timeout 分叉沙箱的空闲超时秒数
         * @return 当前建造器
         */
        public Builder timeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }

        /** @return 新的 {@link ForkSandboxRequest} 实例 */
        public ForkSandboxRequest build() {
            return new ForkSandboxRequest(this);
        }
    }
}
