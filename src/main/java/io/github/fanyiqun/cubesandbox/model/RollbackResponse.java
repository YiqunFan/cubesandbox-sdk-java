package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * {@code POST /sandboxes/{sandboxId}/rollback} 回滚操作响应。
 */
public class RollbackResponse {
    private String operationId;
    private String sandboxId;
    private String snapshotId;
    private String status;

    /**
     * 创建空的 {@link RollbackResponse} 实例。
     */
    public RollbackResponse() {
    }

    private RollbackResponse(Builder builder) {
        this.operationId = builder.operationId;
        this.sandboxId = builder.sandboxId;
        this.snapshotId = builder.snapshotId;
        this.status = builder.status;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 回滚操作唯一流水号 */
    public String getOperationId() {
        return operationId;
    }

    /** @return 目标沙箱 ID */
    public String getSandboxId() {
        return sandboxId;
    }

    /** @return 回滚到的快照 ID */
    public String getSnapshotId() {
        return snapshotId;
    }

    /** @return 回滚执行状态 */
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

    /** {@link RollbackResponse} 的建造器。 */
    public static final class Builder {
        private String operationId;
        private String sandboxId;
        private String snapshotId;
        private String status;

        private Builder() {
        }

        /**
         * @param operationId 回滚操作 ID
         * @return 当前建造器
         */
        public Builder operationId(String operationId) {
            this.operationId = operationId;
            return this;
        }

        /**
         * @param sandboxId 沙箱 ID
         * @return 当前建造器
         */
        public Builder sandboxId(String sandboxId) {
            this.sandboxId = sandboxId;
            return this;
        }

        /**
         * @param snapshotId 快照 ID
         * @return 当前建造器
         */
        public Builder snapshotId(String snapshotId) {
            this.snapshotId = snapshotId;
            return this;
        }

        /**
         * @param status 回滚状态
         * @return 当前建造器
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /** @return 新的 {@link RollbackResponse} 实例 */
        public RollbackResponse build() {
            return new RollbackResponse(this);
        }
    }
}
