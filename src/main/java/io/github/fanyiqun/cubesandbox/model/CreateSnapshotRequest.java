package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * {@code POST /sandboxes/{sandboxId}/snapshots} 为运行中或已暂停沙箱创建快照的请求体。
 */
public class CreateSnapshotRequest {
    private String backend;
    private Boolean keepMemory;
    private Boolean memory;
    private String mode;
    private String name;

    /**
     * 创建空的 {@link CreateSnapshotRequest} 实例。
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

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return CoW 存储后端（{@code "xfs"} 或 {@code "s3"}） */
    public String getBackend() {
        return backend;
    }

    /** @return 已弃用的 E2B 兼容内存保留标志（建议使用 {@link #getMode()}） */
    public Boolean getKeepMemory() {
        return keepMemory;
    }

    /** @return E2B 兼容内存标志（{@code false} 等价于 {@code fs-only}） */
    public Boolean getMemory() {
        return memory;
    }

    /** @return 快照制品模式（{@code "full"}、{@code "fs-only"} 或 {@code "filesystem"}） */
    public String getMode() {
        return mode;
    }

    /** @return 可选快照名称 */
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

    /** {@link CreateSnapshotRequest} 的建造器。 */
    public static final class Builder {
        private String backend;
        private Boolean keepMemory;
        private Boolean memory;
        private String mode;
        private String name;

        private Builder() {
        }

        /**
         * @param backend CoW 后端（{@code "xfs"} | {@code "s3"}）
         * @return 当前建造器
         */
        public Builder backend(String backend) {
            this.backend = backend;
            return this;
        }

        /**
         * @param keepMemory 已弃用的内存保留标志
         * @return 当前建造器
         */
        public Builder keepMemory(Boolean keepMemory) {
            this.keepMemory = keepMemory;
            return this;
        }

        /**
         * @param memory E2B 内存保留标志
         * @return 当前建造器
         */
        public Builder memory(Boolean memory) {
            this.memory = memory;
            return this;
        }

        /**
         * @param mode 快照模式字符串
         * @return 当前建造器
         */
        public Builder mode(String mode) {
            this.mode = mode;
            return this;
        }

        /**
         * @param mode 快照模式枚举
         * @return 当前建造器
         */
        public Builder mode(SnapshotMode mode) {
            this.mode = mode == null ? null : mode.getValue();
            return this;
        }

        /**
         * @param name 快照名称
         * @return 当前建造器
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /** @return 新的 {@link CreateSnapshotRequest} 实例 */
        public CreateSnapshotRequest build() {
            return new CreateSnapshotRequest(this);
        }
    }
}
