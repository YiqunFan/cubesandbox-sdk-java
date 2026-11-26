package io.github.fanyiqun.cubesandbox.model;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * {@code GET /sandboxes} 与 {@code GET /v2/sandboxes} 返回的沙箱列表摘要条目。
 */
public class ListedSandbox {
    private String templateId;
    private String sandboxId;
    private String clientId;
    private String alias;
    private OffsetDateTime startedAt;
    private OffsetDateTime endAt;
    private Integer cpuCount;
    private Integer cpuMilli;
    private Integer memoryMb;
    private Integer diskSizeMb;
    private SandboxState state;
    private String envdVersion;
    private Map<String, String> metadata;
    private RestartStatus restartStatus;
    private List<SandboxVolumeMount> volumeMounts;

    /**
     * 创建空的 {@link ListedSandbox} 实例。
     */
    public ListedSandbox() {
    }

    private ListedSandbox(Builder builder) {
        this.templateId = builder.templateId;
        this.sandboxId = builder.sandboxId;
        this.clientId = builder.clientId;
        this.alias = builder.alias;
        this.startedAt = builder.startedAt;
        this.endAt = builder.endAt;
        this.cpuCount = builder.cpuCount;
        this.cpuMilli = builder.cpuMilli;
        this.memoryMb = builder.memoryMb;
        this.diskSizeMb = builder.diskSizeMb;
        this.state = builder.state;
        this.envdVersion = builder.envdVersion;
        this.metadata = builder.metadata != null ? new LinkedHashMap<>(builder.metadata) : null;
        this.restartStatus = builder.restartStatus;
        this.volumeMounts = builder.volumeMounts != null ? List.copyOf(builder.volumeMounts) : null;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 所属模板 ID */
    public String getTemplateId() {
        return templateId;
    }

    /** @return 沙箱 ID */
    public String getSandboxId() {
        return sandboxId;
    }

    /** @return 客户端/节点 ID */
    public String getClientId() {
        return clientId;
    }

    /** @return 模板别名 */
    public String getAlias() {
        return alias;
    }

    /** @return 沙箱启动时间 */
    public OffsetDateTime getStartedAt() {
        return startedAt;
    }

    /** @return 预计下次超时到期时间，未设置时返回 {@code null} */
    public OffsetDateTime getEndAt() {
        return endAt;
    }

    /** @return 分配的 vCPU 核数 */
    public Integer getCpuCount() {
        return cpuCount;
    }

    /** @return 精确 CPU 配额（单位：毫核 millicores） */
    public Integer getCpuMilli() {
        return cpuMilli;
    }

    /** @return 分配的内存大小（单位：MiB） */
    public Integer getMemoryMb() {
        return memoryMb;
    }

    /** @return 分配的磁盘大小（单位：MiB） */
    public Integer getDiskSizeMb() {
        return diskSizeMb;
    }

    /** @return 当前生命周期状态 */
    public SandboxState getState() {
        return state;
    }

    /** @return 沙箱内 {@code envd} 版本 */
    public String getEnvdVersion() {
        return envdVersion;
    }

    /** @return 沙箱元数据不可变映射，未设置时返回 {@code null} */
    public Map<String, String> getMetadata() {
        return metadata == null ? null : Collections.unmodifiableMap(metadata);
    }

    /** @return 节点本地重启追踪状态，未设置时返回 {@code null} */
    public RestartStatus getRestartStatus() {
        return restartStatus;
    }

    /** @return 已挂载的持久化卷不可变列表，未设置时返回 {@code null} */
    public List<SandboxVolumeMount> getVolumeMounts() {
        return volumeMounts == null ? null : Collections.unmodifiableList(volumeMounts);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ListedSandbox that)) {
            return false;
        }
        return Objects.equals(templateId, that.templateId)
                && Objects.equals(sandboxId, that.sandboxId)
                && Objects.equals(clientId, that.clientId)
                && Objects.equals(alias, that.alias)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(endAt, that.endAt)
                && Objects.equals(cpuCount, that.cpuCount)
                && Objects.equals(cpuMilli, that.cpuMilli)
                && Objects.equals(memoryMb, that.memoryMb)
                && Objects.equals(diskSizeMb, that.diskSizeMb)
                && state == that.state
                && Objects.equals(envdVersion, that.envdVersion)
                && Objects.equals(metadata, that.metadata)
                && Objects.equals(restartStatus, that.restartStatus)
                && Objects.equals(volumeMounts, that.volumeMounts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(templateId, sandboxId, clientId, alias, startedAt, endAt, cpuCount, cpuMilli,
                memoryMb, diskSizeMb, state, envdVersion, metadata, restartStatus, volumeMounts);
    }

    @Override
    public String toString() {
        return "ListedSandbox{" +
                "templateId='" + templateId + '\'' +
                ", sandboxId='" + sandboxId + '\'' +
                ", state=" + state +
                ", startedAt=" + startedAt +
                '}';
    }

    /** {@link ListedSandbox} 的建造器。 */
    public static final class Builder {
        private String templateId;
        private String sandboxId;
        private String clientId;
        private String alias;
        private OffsetDateTime startedAt;
        private OffsetDateTime endAt;
        private Integer cpuCount;
        private Integer cpuMilli;
        private Integer memoryMb;
        private Integer diskSizeMb;
        private SandboxState state;
        private String envdVersion;
        private Map<String, String> metadata;
        private RestartStatus restartStatus;
        private List<SandboxVolumeMount> volumeMounts;

        private Builder() {
        }

        /**
         * @param templateId 模板 ID
         * @return 当前建造器
         */
        public Builder templateId(String templateId) {
            this.templateId = templateId;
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
         * @param clientId 客户端 ID
         * @return 当前建造器
         */
        public Builder clientId(String clientId) {
            this.clientId = clientId;
            return this;
        }

        /**
         * @param alias 模板别名
         * @return 当前建造器
         */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /**
         * @param startedAt 启动时间
         * @return 当前建造器
         */
        public Builder startedAt(OffsetDateTime startedAt) {
            this.startedAt = startedAt;
            return this;
        }

        /**
         * @param endAt 预计到期时间
         * @return 当前建造器
         */
        public Builder endAt(OffsetDateTime endAt) {
            this.endAt = endAt;
            return this;
        }

        /**
         * @param cpuCount vCPU 核数
         * @return 当前建造器
         */
        public Builder cpuCount(Integer cpuCount) {
            this.cpuCount = cpuCount;
            return this;
        }

        /**
         * @param cpuMilli CPU 毫核数
         * @return 当前建造器
         */
        public Builder cpuMilli(Integer cpuMilli) {
            this.cpuMilli = cpuMilli;
            return this;
        }

        /**
         * @param memoryMb 内存大小（MiB）
         * @return 当前建造器
         */
        public Builder memoryMb(Integer memoryMb) {
            this.memoryMb = memoryMb;
            return this;
        }

        /**
         * @param diskSizeMb 磁盘大小（MiB）
         * @return 当前建造器
         */
        public Builder diskSizeMb(Integer diskSizeMb) {
            this.diskSizeMb = diskSizeMb;
            return this;
        }

        /**
         * @param state 生命周期状态
         * @return 当前建造器
         */
        public Builder state(SandboxState state) {
            this.state = state;
            return this;
        }

        /**
         * @param envdVersion envd 版本
         * @return 当前建造器
         */
        public Builder envdVersion(String envdVersion) {
            this.envdVersion = envdVersion;
            return this;
        }

        /**
         * @param metadata 沙箱元数据
         * @return 当前建造器
         */
        public Builder metadata(Map<String, String> metadata) {
            this.metadata = metadata;
            return this;
        }

        /**
         * @param restartStatus 重启状态
         * @return 当前建造器
         */
        public Builder restartStatus(RestartStatus restartStatus) {
            this.restartStatus = restartStatus;
            return this;
        }

        /**
         * @param volumeMounts 卷挂载列表
         * @return 当前建造器
         */
        public Builder volumeMounts(List<SandboxVolumeMount> volumeMounts) {
            this.volumeMounts = volumeMounts;
            return this;
        }

        /** @return 新的 {@link ListedSandbox} 实例 */
        public ListedSandbox build() {
            return new ListedSandbox(this);
        }
    }
}
