package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Response returned by {@code POST /sandboxes/{sandboxId}/rollback}.
 */
public class RollbackResponse {
    private String operationId;
    private String sandboxId;
    private String snapshotId;
    private String status;

    /**
     * Creates an empty {@link RollbackResponse}.
     */
    public RollbackResponse() {
    }

    private RollbackResponse(Builder builder) {
        this.operationId = builder.operationId;
        this.sandboxId = builder.sandboxId;
        this.snapshotId = builder.snapshotId;
        this.status = builder.status;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return rollback operation ID */
    public String getOperationId() {
        return operationId;
    }

    /** @return sandbox ID */
    public String getSandboxId() {
        return sandboxId;
    }

    /** @return snapshot ID */
    public String getSnapshotId() {
        return snapshotId;
    }

    /** @return rollback status */
    public String getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RollbackResponse that)) {
            return false;
        }
        return Objects.equals(operationId, that.operationId)
                && Objects.equals(sandboxId, that.sandboxId)
                && Objects.equals(snapshotId, that.snapshotId)
                && Objects.equals(status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(operationId, sandboxId, snapshotId, status);
    }

    @Override
    public String toString() {
        return "RollbackResponse{" +
                "operationId='" + operationId + '\'' +
                ", sandboxId='" + sandboxId + '\'' +
                ", snapshotId='" + snapshotId + '\'' +
                ", status='" + status + '\'' +
                '}';
    }

    /** Builder for {@link RollbackResponse}. */
    public static final class Builder {
        private String operationId;
        private String sandboxId;
        private String snapshotId;
        private String status;

        private Builder() {
        }

        /** @param operationId operation ID @return this builder */
        public Builder operationId(String operationId) {
            this.operationId = operationId;
            return this;
        }

        /** @param sandboxId sandbox ID @return this builder */
        public Builder sandboxId(String sandboxId) {
            this.sandboxId = sandboxId;
            return this;
        }

        /** @param snapshotId snapshot ID @return this builder */
        public Builder snapshotId(String snapshotId) {
            this.snapshotId = snapshotId;
            return this;
        }

        /** @param status status @return this builder */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /** @return a new {@link RollbackResponse} */
        public RollbackResponse build() {
            return new RollbackResponse(this);
        }
    }
}
