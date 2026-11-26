package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Request body for updating a sandbox idle timeout via {@code POST /sandboxes/{sandboxId}/timeout}.
 */
public class SetSandboxTimeoutRequest {
    private Integer timeout;

    /**
     * Creates an empty {@link SetSandboxTimeoutRequest}.
     */
    public SetSandboxTimeoutRequest() {
    }

    private SetSandboxTimeoutRequest(Builder builder) {
        this.timeout = builder.timeout;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return timeout in seconds */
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

    /** Builder for {@link SetSandboxTimeoutRequest}. */
    public static final class Builder {
        private Integer timeout;

        private Builder() {
        }

        /** @param timeout timeout in seconds (required) @return this builder */
        public Builder timeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }

        /** @return a new {@link SetSandboxTimeoutRequest} */
        public SetSandboxTimeoutRequest build() {
            if (timeout == null) {
                throw new IllegalArgumentException("timeout must not be null");
            }
            return new SetSandboxTimeoutRequest(this);
        }
    }
}
