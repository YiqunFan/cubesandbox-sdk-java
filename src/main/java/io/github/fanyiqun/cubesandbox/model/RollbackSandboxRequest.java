package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Request body for rolling back a sandbox to a snapshot via {@code POST /sandboxes/{sandboxId}/rollback}.
 */
public class RollbackSandboxRequest {
    private String backend;
    private String snapshotId;

    /**
     * Creates an empty {@link RollbackSandboxRequest}.
     */
    public RollbackSandboxRequest() {
    }

    private RollbackSandboxRequest(Builder builder) {
        this.backend = builder.backend;
        this.snapshotId = builder.snapshotId;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return optional CoW backend override */
    public String getBackend() {
        return backend;
    }

    /** @return target snapshot identifier */
    public String getSnapshotId() {
        return snapshotId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RollbackSandboxRequest that)) {
            return false;
        }
        return Objects.equals(backend, that.backend) && Objects.equals(snapshotId, that.snapshotId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(backend, snapshotId);
    }

    @Override
    public String toString() {
        return "RollbackSandboxRequest{backend='" + backend + "', snapshotId='" + snapshotId + "'}";
    }

    /** Builder for {@link RollbackSandboxRequest}. */
    public static final class Builder {
        private String backend;
        private String snapshotId;

        private Builder() {
        }

        /** @param backend CoW backend @return this builder */
        public Builder backend(String backend) {
            this.backend = backend;
            return this;
        }

        /** @param snapshotId target snapshot ID (required) @return this builder */
        public Builder snapshotId(String snapshotId) {
            this.snapshotId = snapshotId;
            return this;
        }

        /** @return a new {@link RollbackSandboxRequest} */
        public RollbackSandboxRequest build() {
            if (snapshotId == null || snapshotId.isBlank()) {
                throw new IllegalArgumentException("snapshotId must not be null or blank");
            }
            return new RollbackSandboxRequest(this);
        }
    }
}
