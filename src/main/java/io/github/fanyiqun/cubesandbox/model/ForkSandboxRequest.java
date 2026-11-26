package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Request body for forking a sandbox via {@code POST /sandboxes/{sandboxId}/fork}.
 */
public class ForkSandboxRequest {
    private Integer count;
    private String mode;
    private Integer timeout;

    /**
     * Creates an empty {@link ForkSandboxRequest}.
     */
    public ForkSandboxRequest() {
    }

    private ForkSandboxRequest(Builder builder) {
        this.count = builder.count;
        this.mode = builder.mode;
        this.timeout = builder.timeout;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return number of forked sandboxes to derive (1..100) */
    public Integer getCount() {
        return count;
    }

    /** @return snapshot artifact mode for the shared fork snapshot */
    public String getMode() {
        return mode;
    }

    /** @return optional idle TTL in seconds applied to each forked sandbox */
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

    /** Builder for {@link ForkSandboxRequest}. */
    public static final class Builder {
        private Integer count;
        private String mode;
        private Integer timeout;

        private Builder() {
        }

        /** @param count fork count (1..100) @return this builder */
        public Builder count(Integer count) {
            this.count = count;
            return this;
        }

        /** @param mode snapshot mode string @return this builder */
        public Builder mode(String mode) {
            this.mode = mode;
            return this;
        }

        /** @param mode snapshot mode enum @return this builder */
        public Builder mode(SnapshotMode mode) {
            this.mode = mode == null ? null : mode.getValue();
            return this;
        }

        /** @param timeout idle TTL in seconds @return this builder */
        public Builder timeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }

        /** @return a new {@link ForkSandboxRequest} */
        public ForkSandboxRequest build() {
            return new ForkSandboxRequest(this);
        }
    }
}
