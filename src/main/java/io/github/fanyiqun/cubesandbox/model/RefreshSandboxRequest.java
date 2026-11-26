package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Request body for extending a sandbox TTL via {@code POST /sandboxes/{sandboxId}/refreshes}.
 */
public class RefreshSandboxRequest {
    private Integer duration;

    /**
     * Creates an empty {@link RefreshSandboxRequest}.
     */
    public RefreshSandboxRequest() {
    }

    private RefreshSandboxRequest(Builder builder) {
        this.duration = builder.duration;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return duration in seconds to extend the sandbox lifetime */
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

    /** Builder for {@link RefreshSandboxRequest}. */
    public static final class Builder {
        private Integer duration;

        private Builder() {
        }

        /** @param duration duration in seconds @return this builder */
        public Builder duration(Integer duration) {
            this.duration = duration;
            return this;
        }

        /** @return a new {@link RefreshSandboxRequest} */
        public RefreshSandboxRequest build() {
            return new RefreshSandboxRequest(this);
        }
    }
}
