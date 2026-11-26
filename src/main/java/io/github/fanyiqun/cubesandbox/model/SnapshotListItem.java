package io.github.fanyiqun.cubesandbox.model;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * {@code GET /snapshots} 返回的快照列表摘要条目。
 */
public class SnapshotListItem {
    private String snapshotId;
    private List<String> names;
    private String status;
    private SnapshotMode mode;
    private String backend;
    private String originSandboxId;
    private String remoteStatus;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    /**
     * 创建空的 {@link SnapshotListItem} 实例。
     */
    public SnapshotListItem() {
    }

    private SnapshotListItem(Builder builder) {
        this.snapshotId = builder.snapshotId;
        this.names = builder.names != null ? List.copyOf(builder.names) : null;
        this.status = builder.status;
        this.mode = builder.mode;
        this.backend = builder.backend;
        this.originSandboxId = builder.originSandboxId;
        this.remoteStatus = builder.remoteStatus;
        this.createdAt = builder.createdAt;
        this.updatedAt = builder.updatedAt;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 快照 ID */
    public String getSnapshotId() {
        return snapshotId;
    }

    /** @return 快照名称不可变列表，未设置时返回 {@code null} */
    public List<String> getNames() {
        return names == null ? null : Collections.unmodifiableList(names);
    }

    /** @return 快照当前状态 */
    public String getStatus() {
        return status;
    }

    /** @return 快照制品模式 */
    public SnapshotMode getMode() {
        return mode;
    }

    /** @return CoW 后端（{@code "xfs"} | {@code "s3"}） */
    public String getBackend() {
        return backend;
    }

    /** @return 生成该快照的源沙箱 ID */
    public String getOriginSandboxId() {
        return originSandboxId;
    }

    /** @return 远端 S3 同步状态 */
    public String getRemoteStatus() {
        return remoteStatus;
    }

    /** @return 快照创建时间 */
    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    /** @return 快照最后更新时间 */
    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SnapshotListItem that)) {
            return false;
        }
        return Objects.equals(snapshotId, that.snapshotId)
                && Objects.equals(names, that.names)
                && Objects.equals(status, that.status)
                && mode == that.mode
                && Objects.equals(backend, that.backend)
                && Objects.equals(originSandboxId, that.originSandboxId)
                && Objects.equals(remoteStatus, that.remoteStatus)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(updatedAt, that.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(snapshotId, names, status, mode, backend, originSandboxId, remoteStatus, createdAt, updatedAt);
    }

    @Override
    public String toString() {
        return "SnapshotListItem{" +
                "snapshotId='" + snapshotId + '\'' +
                ", names=" + names +
                ", status='" + status + '\'' +
                ", mode=" + mode +
                ", backend='" + backend + '\'' +
                '}';
    }

    /** {@link SnapshotListItem} 的建造器。 */
    public static final class Builder {
        private String snapshotId;
        private List<String> names;
        private String status;
        private SnapshotMode mode;
        private String backend;
        private String originSandboxId;
        private String remoteStatus;
        private OffsetDateTime createdAt;
        private OffsetDateTime updatedAt;

        private Builder() {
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
         * @param names 快照名称列表
         * @return 当前建造器
         */
        public Builder names(List<String> names) {
            this.names = names;
            return this;
        }

        /**
         * @param status 快照状态
         * @return 当前建造器
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * @param mode 快照模式
         * @return 当前建造器
         */
        public Builder mode(SnapshotMode mode) {
            this.mode = mode;
            return this;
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
         * @param originSandboxId 源沙箱 ID
         * @return 当前建造器
         */
        public Builder originSandboxId(String originSandboxId) {
            this.originSandboxId = originSandboxId;
            return this;
        }

        /**
         * @param remoteStatus 远端同步状态
         * @return 当前建造器
         */
        public Builder remoteStatus(String remoteStatus) {
            this.remoteStatus = remoteStatus;
            return this;
        }

        /**
         * @param createdAt 创建时间
         * @return 当前建造器
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * @param updatedAt 更新时间
         * @return 当前建造器
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /** @return 新的 {@link SnapshotListItem} 实例 */
        public SnapshotListItem build() {
            return new SnapshotListItem(this);
        }
    }
}
