package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Request body for connecting to a sandbox via {@code POST /v2/sandboxes/{sandboxId}/connect}.
 */
public class ConnectSandboxV2Request {
    private Integer timeout;
    private Boolean memory;

    /**
     * Creates an empty {@link ConnectSandboxV2Request}.
     */
    public ConnectSandboxV2Request() {
    }

    private ConnectSandboxV2Request(Builder builder) {
        this.timeout = builder.timeout;
        this.memory = builder.memory;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return idle timeout in seconds */
    public Integer getTimeout() {
        return timeout;
    }

    /** @return whether to resume from the memory snapshot (defaults to {@code true}) */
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

    /** Builder for {@link ConnectSandboxV2Request}. */
    public static final class Builder {
        private Integer timeout;
        private Boolean memory;

        private Builder() {
        }

        /** @param timeout idle timeout in seconds @return this builder */
        public Builder timeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }

        /** @param memory resume from memory snapshot flag @return this builder */
        public Builder memory(Boolean memory) {
            this.memory = memory;
            return this;
        }

        /** @return a new {@link ConnectSandboxV2Request} */
        public ConnectSandboxV2Request build() {
            return new ConnectSandboxV2Request(this);
        }
    }
}
