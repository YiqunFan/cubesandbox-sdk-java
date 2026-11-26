package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * {@code POST /sandboxes/{sandboxId}/rollback} 将沙箱回滚至指定快照的请求体。
 */
public class RollbackSandboxRequest {
    private String backend;
    private String snapshotId;

    /**
     * 创建空的 {@link RollbackSandboxRequest} 实例。
     */
    public RollbackSandboxRequest() {
    }

    private RollbackSandboxRequest(Builder builder) {
        this.backend = builder.backend;
        this.snapshotId = builder.snapshotId;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 可选 CoW 后端覆盖参数 */
    public String getBackend() {
        return backend;
    }

    /** @return 目标回滚快照 ID（必填） */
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

    /** {@link RollbackSandboxRequest} 的建造器。 */
    public static final class Builder {
        private String backend;
        private String snapshotId;

        private Builder() {
        }

        /**
         * @param backend CoW 后端
         * @return 当前建造器
         */
        public Builder backend(String backend) {
            this.backend = backend;
            return this;
        }

        /**
         * @param snapshotId 目标快照 ID（必填）
         * @return 当前建造器
         */
        public Builder snapshotId(String snapshotId) {
            this.snapshotId = snapshotId;
            return this;
        }

        /**
         * 构建 {@link RollbackSandboxRequest} 实例。
         *
         * @return 新的 {@link RollbackSandboxRequest} 实例
         * @throws IllegalArgumentException 当必填的 {@code snapshotId} 为 null 或空白时抛出
         */
        public RollbackSandboxRequest build() {
            if (snapshotId == null || snapshotId.isBlank()) {
                throw new IllegalArgumentException("snapshotId must not be null or blank");
            }
            return new RollbackSandboxRequest(this);
        }
    }
}
