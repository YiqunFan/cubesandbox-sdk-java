package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Snapshot information returned by {@code POST /sandboxes/{sandboxId}/snapshots}.
 */
public class SnapshotInfo {
    private String snapshotId;
    private List<String> names;
    private SnapshotMode mode;
    private String backend;
    private String remoteStatus;

    /**
     * Creates an empty {@link SnapshotInfo}.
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

    /** @return snapshot artifact mode */
    public SnapshotMode getMode() {
        return mode;
    }

    /** @return CoW backend ({@code "xfs"} | {@code "s3"}) */
    public String getBackend() {
        return backend;
    }

    /** @return S3 sync status ({@code pending|running|ready|failed}), or {@code null} */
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

    /** Builder for {@link SnapshotInfo}. */
    public static final class Builder {
        private String snapshotId;
        private List<String> names;
        private SnapshotMode mode;
        private String backend;
        private String remoteStatus;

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

        /** @param remoteStatus remote S3 sync status @return this builder */
        public Builder remoteStatus(String remoteStatus) {
            this.remoteStatus = remoteStatus;
            return this;
        }

        /** @return a new {@link SnapshotInfo} */
        public SnapshotInfo build() {
            return new SnapshotInfo(this);
        }
    }
}
