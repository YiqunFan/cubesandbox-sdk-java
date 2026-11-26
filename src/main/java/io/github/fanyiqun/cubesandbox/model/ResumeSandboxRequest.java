package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * {@code POST /sandboxes/{sandboxId}/resume} 恢复已暂停沙箱的请求体。
 *
 * @deprecated 请优先使用 {@link ConnectSandboxRequest} / {@code connect} 接口。
 */
@Deprecated
public class ResumeSandboxRequest {
    private Boolean autoPause;
    private Integer timeout;

    /**
     * 创建空的 {@link ResumeSandboxRequest} 实例。
     */
    public ResumeSandboxRequest() {
    }

    private ResumeSandboxRequest(Builder builder) {
        this.autoPause = builder.autoPause;
        this.timeout = builder.timeout;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 恢复后超时时是否自动暂停 */
    public Boolean getAutoPause() {
        return autoPause;
    }

    /** @return 恢复后的空闲超时时间（单位：秒） */
    public Integer getTimeout() {
        return timeout;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ResumeSandboxRequest that)) {
            return false;
        }
        return Objects.equals(autoPause, that.autoPause) && Objects.equals(timeout, that.timeout);
    }

    @Override
    public int hashCode() {
        return Objects.hash(autoPause, timeout);
    }

    @Override
    public String toString() {
        return "ResumeSandboxRequest{autoPause=" + autoPause + ", timeout=" + timeout + '}';
    }

    /** {@link ResumeSandboxRequest} 的建造器。 */
    public static final class Builder {
        private Boolean autoPause;
        private Integer timeout;

        private Builder() {
        }

        /**
         * @param autoPause 是否启用自动暂停
         * @return 当前建造器
         */
        public Builder autoPause(Boolean autoPause) {
            this.autoPause = autoPause;
            return this;
        }

        /**
         * @param timeout 空闲超时秒数
         * @return 当前建造器
         */
        public Builder timeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }

        /** @return 新的 {@link ResumeSandboxRequest} 实例 */
        public ResumeSandboxRequest build() {
            return new ResumeSandboxRequest(this);
        }
    }
}
