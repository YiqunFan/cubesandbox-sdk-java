package io.github.yiqunfan.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * {@code POST /sandboxes/{sandboxId}/snapshots} 创建快照后返回的快照信息。
 */
public class SnapshotInfo {
    private String snapshotId;
    private List<String> names;
    private SnapshotMode mode;
    private String backend;
    private String remoteStatus;

    /**
     * 创建空的 {@link SnapshotInfo} 实例。
     */
    public SnapshotInfo() {
    }

    private SnapshotInfo(Builder builder) {
        this.snapshotId = builder.snapshotId;
        this.names = builder.names != null ? List.copyOf(builder.names) : null;
        this.mode = builder.mode;
        this.backend = builder.backend;
        this.remoteStatus = builder.remoteStatus;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 快照唯一标识 ID */
    public String getSnapshotId() {
        return snapshotId;
    }

    /** @return 快照别名/名称不可变列表，未设置时返回 {@code null} */
    public List<String> getNames() {
        return names == null ? null : Collections.unmodifiableList(names);
    }

    /** @return 快照制品模式 */
    public SnapshotMode getMode() {
        return mode;
    }

    /** @return CoW 后端（{@code "xfs"} | {@code "s3"}） */
    public String getBackend() {
        return backend;
    }

    /** @return 远端 S3 同步状态（{@code pending|running|ready|failed}），未启用同步时返回 {@code null} */
    public String getRemoteStatus() {
        return remoteStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SnapshotInfo that)) {
            return false;
        }
        return Objects.equals(snapshotId, that.snapshotId)
                && Objects.equals(names, that.names)
                && mode == that.mode
                && Objects.equals(backend, that.backend)
                && Objects.equals(remoteStatus, that.remoteStatus);
    }

    @Override
    public int hashCode() {
        return Objects.hash(snapshotId, names, mode, backend, remoteStatus);
    }

    @Override
    public String toString() {
        return "SnapshotInfo{" +
                "snapshotId='" + snapshotId + '\'' +
                ", names=" + names +
                ", mode=" + mode +
                ", backend='" + backend + '\'' +
                ", remoteStatus='" + remoteStatus + '\'' +
                '}';
    }

    /** {@link SnapshotInfo} 的建造器。 */
    public static final class Builder {
        private String snapshotId;
        private List<String> names;
        private SnapshotMode mode;
        private String backend;
        private String remoteStatus;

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
         * @param remoteStatus 远端 S3 同步状态
         * @return 当前建造器
         */
        public Builder remoteStatus(String remoteStatus) {
            this.remoteStatus = remoteStatus;
            return this;
        }

        /** @return 新的 {@link SnapshotInfo} 实例 */
        public SnapshotInfo build() {
            return new SnapshotInfo(this);
        }
    }
}
