package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * {@code POST /sandboxes/{sandboxId}/refreshes} 延长沙箱存活时间（TTL）请求体。
 */
public class RefreshSandboxRequest {
    private Integer duration;

    /**
     * 创建空的 {@link RefreshSandboxRequest} 实例。
     */
    public RefreshSandboxRequest() {
    }

    private RefreshSandboxRequest(Builder builder) {
        this.duration = builder.duration;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 要延长的存活时间（单位：秒） */
    public Integer getDuration() {
        return duration;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RefreshSandboxRequest that)) {
            return false;
        }
        return Objects.equals(duration, that.duration);
    }

    @Override
    public int hashCode() {
        return Objects.hash(duration);
    }

    @Override
    public String toString() {
        return "RefreshSandboxRequest{duration=" + duration + '}';
    }

    /** {@link RefreshSandboxRequest} 的建造器。 */
    public static final class Builder {
        private Integer duration;

        private Builder() {
        }

        /**
         * @param duration 延长存活时长（秒）
         * @return 当前建造器
         */
        public Builder duration(Integer duration) {
            this.duration = duration;
            return this;
        }

        /** @return 新的 {@link RefreshSandboxRequest} 实例 */
        public RefreshSandboxRequest build() {
            return new RefreshSandboxRequest(this);
        }
    }
}
