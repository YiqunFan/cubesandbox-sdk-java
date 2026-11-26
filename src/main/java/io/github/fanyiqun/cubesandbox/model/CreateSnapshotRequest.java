package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Request body for creating a snapshot from a running or paused sandbox via {@code POST /sandboxes/{sandboxId}/snapshots}.
 */
public class CreateSnapshotRequest {
    private String backend;
    private Boolean keepMemory;
    private Boolean memory;
    private String mode;
    private String name;

    /**
     * Creates an empty {@link CreateSnapshotRequest}.
     */
    public CreateSnapshotRequest() {
    }

    private CreateSnapshotRequest(Builder builder) {
        this.backend = builder.backend;
        this.keepMemory = builder.keepMemory;
        this.memory = builder.memory;
        this.mode = builder.mode;
        this.name = builder.name;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return CoW backend ({@code "xfs"} or {@code "s3"}) */
    public String getBackend() {
        return backend;
    }

    /** @return deprecated E2B compatibility alias for memory retention */
    public Boolean getKeepMemory() {
        return keepMemory;
    }

    /** @return E2B compatibility alias ({@code false} means fs-only) */
    public Boolean getMemory() {
        return memory;
    }

    /** @return snapshot artifact mode ({@code "full"}, {@code "fs-only"}, or {@code "filesystem"}) */
    public String getMode() {
        return mode;
    }

    /** @return optional snapshot name */
    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CreateSnapshotRequest that)) {
            return false;
        }
        return Objects.equals(backend, that.backend)
                && Objects.equals(keepMemory, that.keepMemory)
                && Objects.equals(memory, that.memory)
                && Objects.equals(mode, that.mode)
                && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(backend, keepMemory, memory, mode, name);
    }

    @Override
    public String toString() {
        return "CreateSnapshotRequest{" +
                "backend='" + backend + '\'' +
                ", keepMemory=" + keepMemory +
                ", memory=" + memory +
                ", mode='" + mode + '\'' +
                ", name='" + name + '\'' +
                '}';
    }

    /** Builder for {@link CreateSnapshotRequest}. */
    public static final class Builder {
        private String backend;
        private Boolean keepMemory;
        private Boolean memory;
        private String mode;
        private String name;

        private Builder() {
        }

        /** @param backend CoW backend ({@code "xfs"} | {@code "s3"}) @return this builder */
        public Builder backend(String backend) {
            this.backend = backend;
            return this;
        }

        /** @param keepMemory deprecated memory flag @return this builder */
        public Builder keepMemory(Boolean keepMemory) {
            this.keepMemory = keepMemory;
            return this;
        }

        /** @param memory E2B memory flag @return this builder */
        public Builder memory(Boolean memory) {
            this.memory = memory;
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

        /** @param name snapshot name @return this builder */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /** @return a new {@link CreateSnapshotRequest} */
        public CreateSnapshotRequest build() {
            return new CreateSnapshotRequest(this);
        }
    }
}
