package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Request body for connecting to a sandbox via {@code POST /sandboxes/{sandboxId}/connect}.
 */
public class ConnectSandboxRequest {
    private Integer timeout;

    /**
     * Creates an empty {@link ConnectSandboxRequest}.
     */
    public ConnectSandboxRequest() {
    }

    private ConnectSandboxRequest(Builder builder) {
        this.timeout = builder.timeout;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return idle timeout in seconds ({@code -1} for no expiry, positive for minimum remaining lifetime) */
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

    /** Builder for {@link ConnectSandboxRequest}. */
    public static final class Builder {
        private Integer timeout;

        private Builder() {
        }

        /** @param timeout idle timeout in seconds @return this builder */
        public Builder timeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }

        /** @return a new {@link ConnectSandboxRequest} */
        public ConnectSandboxRequest build() {
            return new ConnectSandboxRequest(this);
        }
    }
}
