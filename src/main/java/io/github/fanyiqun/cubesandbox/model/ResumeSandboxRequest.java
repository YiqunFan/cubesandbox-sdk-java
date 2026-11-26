package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Request body for resuming a paused sandbox via {@code POST /sandboxes/{sandboxId}/resume}.
 *
 * @deprecated Prefer {@link ConnectSandboxRequest} / {@code connect} instead.
 */
@Deprecated
public class ResumeSandboxRequest {
    private Boolean autoPause;
    private Integer timeout;

    /**
     * Creates an empty {@link ResumeSandboxRequest}.
     */
    public ResumeSandboxRequest() {
    }

    private ResumeSandboxRequest(Builder builder) {
        this.autoPause = builder.autoPause;
        this.timeout = builder.timeout;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return auto-pause flag */
    public Boolean getAutoPause() {
        return autoPause;
    }

    /** @return idle timeout in seconds */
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

    /** Builder for {@link ResumeSandboxRequest}. */
    public static final class Builder {
        private Boolean autoPause;
        private Integer timeout;

        private Builder() {
        }

        /** @param autoPause auto-pause flag @return this builder */
        public Builder autoPause(Boolean autoPause) {
            this.autoPause = autoPause;
            return this;
        }

        /** @param timeout idle timeout in seconds @return this builder */
        public Builder timeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }

        /** @return a new {@link ResumeSandboxRequest} */
        public ResumeSandboxRequest build() {
            return new ResumeSandboxRequest(this);
        }
    }
}
