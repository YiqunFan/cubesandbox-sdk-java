package io.github.fanyiqun.cubesandbox.model;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Snapshot summary item returned by {@code GET /snapshots}.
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
     * Creates an empty {@link SnapshotListItem}.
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

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return snapshot identifier */
    public String getSnapshotId() {
        return snapshotId;
    }

    /** @return unmodifiable list of snapshot names, or {@code null} */
    public List<String> getNames() {
        return names == null ? null : Collections.unmodifiableList(names);
    }

    /** @return snapshot status */
    public String getStatus() {
        return status;
    }

    /** @return snapshot artifact mode */
    public SnapshotMode getMode() {
        return mode;
    }

    /** @return CoW backend ({@code "xfs"} | {@code "s3"}) */
    public String getBackend() {
        return backend;
    }

    /** @return originating sandbox identifier */
    public String getOriginSandboxId() {
        return originSandboxId;
    }

    /** @return S3 sync status */
    public String getRemoteStatus() {
        return remoteStatus;
    }

    /** @return creation timestamp */
    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    /** @return last update timestamp */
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

    /** Builder for {@link SnapshotListItem}. */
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

        /** @param snapshotId snapshot ID @return this builder */
        public Builder snapshotId(String snapshotId) {
            this.snapshotId = snapshotId;
            return this;
        }

        /** @param names snapshot names @return this builder */
        public Builder names(List<String> names) {
            this.names = names;
            return this;
        }

        /** @param status status @return this builder */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /** @param mode snapshot mode @return this builder */
        public Builder mode(SnapshotMode mode) {
            this.mode = mode;
            return this;
        }

        /** @param backend CoW backend @return this builder */
        public Builder backend(String backend) {
            this.backend = backend;
            return this;
        }

        /** @param originSandboxId originating sandbox ID @return this builder */
        public Builder originSandboxId(String originSandboxId) {
            this.originSandboxId = originSandboxId;
            return this;
        }

        /** @param remoteStatus S3 sync status @return this builder */
        public Builder remoteStatus(String remoteStatus) {
            this.remoteStatus = remoteStatus;
            return this;
        }

        /** @param createdAt creation timestamp @return this builder */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /** @param updatedAt update timestamp @return this builder */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /** @return a new {@link SnapshotListItem} */
        public SnapshotListItem build() {
            return new SnapshotListItem(this);
        }
    }
}
