package io.github.fanyiqun.cubesandbox.model;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Detailed sandbox information returned by {@code GET /sandboxes/{sandboxId}}.
 */
public class SandboxDetail {
    private String templateId;
    private String sandboxId;
    private String clientId;
    private String alias;
    private String domain;
    private String envdAccessToken;
    private String envdVersion;
    private OffsetDateTime startedAt;
    private OffsetDateTime endAt;
    private Integer cpuCount;
    private Integer cpuMilli;
    private Integer memoryMb;
    private Integer diskSizeMb;
    private SandboxState state;
    private Map<String, String> metadata;
    private RestartStatus restartStatus;
    private List<SandboxVolumeMount> volumeMounts;

    /**
     * Creates an empty {@link SandboxDetail}.
     */
    public SandboxDetail() {
    }

    private SandboxDetail(Builder builder) {
        this.templateId = builder.templateId;
        this.sandboxId = builder.sandboxId;
        this.clientId = builder.clientId;
        this.alias = builder.alias;
        this.domain = builder.domain;
        this.envdAccessToken = builder.envdAccessToken;
        this.envdVersion = builder.envdVersion;
        this.startedAt = builder.startedAt;
        this.endAt = builder.endAt;
        this.cpuCount = builder.cpuCount;
        this.cpuMilli = builder.cpuMilli;
        this.memoryMb = builder.memoryMb;
        this.diskSizeMb = builder.diskSizeMb;
        this.state = builder.state;
        this.metadata = builder.metadata != null ? new LinkedHashMap<>(builder.metadata) : null;
        this.restartStatus = builder.restartStatus;
        this.volumeMounts = builder.volumeMounts != null ? List.copyOf(builder.volumeMounts) : null;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return template ID */
    public String getTemplateId() {
        return templateId;
    }

    /** @return sandbox ID */
    public String getSandboxId() {
        return sandboxId;
    }

    /** @return client ID */
    public String getClientId() {
        return clientId;
    }

    /** @return template alias */
    public String getAlias() {
        return alias;
    }

    /** @return sandbox domain */
    public String getDomain() {
        return domain;
    }

    /** @return envd access token */
    public String getEnvdAccessToken() {
        return envdAccessToken;
    }

    /** @return envd version */
    public String getEnvdVersion() {
        return envdVersion;
    }

    /** @return sandbox start timestamp */
    public OffsetDateTime getStartedAt() {
        return startedAt;
    }

    /** @return projected next-timeout timestamp */
    public OffsetDateTime getEndAt() {
        return endAt;
    }

    /** @return CPU count */
    public Integer getCpuCount() {
        return cpuCount;
    }

    /** @return CPU allocation in millicores */
    public Integer getCpuMilli() {
        return cpuMilli;
    }

    /** @return memory in MiB */
    public Integer getMemoryMb() {
        return memoryMb;
    }

    /** @return disk size in MiB */
    public Integer getDiskSizeMb() {
        return diskSizeMb;
    }

    /** @return sandbox lifecycle state */
    public SandboxState getState() {
        return state;
    }

    /** @return unmodifiable sandbox metadata map, or {@code null} */
    public Map<String, String> getMetadata() {
        return metadata == null ? null : Collections.unmodifiableMap(metadata);
    }

    /** @return restart status, or {@code null} */
    public RestartStatus getRestartStatus() {
        return restartStatus;
    }

    /** @return unmodifiable list of volume mounts, or {@code null} */
    public List<SandboxVolumeMount> getVolumeMounts() {
        return volumeMounts == null ? null : Collections.unmodifiableList(volumeMounts);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SandboxDetail that)) {
            return false;
        }
        return Objects.equals(templateId, that.templateId)
                && Objects.equals(sandboxId, that.sandboxId)
                && Objects.equals(clientId, that.clientId)
                && Objects.equals(alias, that.alias)
                && Objects.equals(domain, that.domain)
                && Objects.equals(envdAccessToken, that.envdAccessToken)
                && Objects.equals(envdVersion, that.envdVersion)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(endAt, that.endAt)
                && Objects.equals(cpuCount, that.cpuCount)
                && Objects.equals(cpuMilli, that.cpuMilli)
                && Objects.equals(memoryMb, that.memoryMb)
                && Objects.equals(diskSizeMb, that.diskSizeMb)
                && state == that.state
                && Objects.equals(metadata, that.metadata)
                && Objects.equals(restartStatus, that.restartStatus)
                && Objects.equals(volumeMounts, that.volumeMounts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(templateId, sandboxId, clientId, alias, domain, envdAccessToken, envdVersion,
                startedAt, endAt, cpuCount, cpuMilli, memoryMb, diskSizeMb, state, metadata, restartStatus, volumeMounts);
    }

    @Override
    public String toString() {
        return "SandboxDetail{" +
                "templateId='" + templateId + '\'' +
                ", sandboxId='" + sandboxId + '\'' +
                ", state=" + state +
                ", startedAt=" + startedAt +
                '}';
    }

    /** Builder for {@link SandboxDetail}. */
    public static final class Builder {
        private String templateId;
        private String sandboxId;
        private String clientId;
        private String alias;
        private String domain;
        private String envdAccessToken;
        private String envdVersion;
        private OffsetDateTime startedAt;
        private OffsetDateTime endAt;
        private Integer cpuCount;
        private Integer cpuMilli;
        private Integer memoryMb;
        private Integer diskSizeMb;
        private SandboxState state;
        private Map<String, String> metadata;
        private RestartStatus restartStatus;
        private List<SandboxVolumeMount> volumeMounts;

        private Builder() {
        }

        /** @param templateId template ID @return this builder */
        public Builder templateId(String templateId) {
            this.templateId = templateId;
            return this;
        }

        /** @param sandboxId sandbox ID @return this builder */
        public Builder sandboxId(String sandboxId) {
            this.sandboxId = sandboxId;
            return this;
        }

        /** @param clientId client ID @return this builder */
        public Builder clientId(String clientId) {
            this.clientId = clientId;
            return this;
        }

        /** @param alias template alias @return this builder */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /** @param domain domain @return this builder */
        public Builder domain(String domain) {
            this.domain = domain;
            return this;
        }

        /** @param envdAccessToken envd access token @return this builder */
        public Builder envdAccessToken(String envdAccessToken) {
            this.envdAccessToken = envdAccessToken;
            return this;
        }

        /** @param envdVersion envd version @return this builder */
        public Builder envdVersion(String envdVersion) {
            this.envdVersion = envdVersion;
            return this;
        }

        /** @param startedAt start timestamp @return this builder */
        public Builder startedAt(OffsetDateTime startedAt) {
            this.startedAt = startedAt;
            return this;
        }

        /** @param endAt projected end timestamp @return this builder */
        public Builder endAt(OffsetDateTime endAt) {
            this.endAt = endAt;
            return this;
        }

        /** @param cpuCount CPU count @return this builder */
        public Builder cpuCount(Integer cpuCount) {
            this.cpuCount = cpuCount;
            return this;
        }

        /** @param cpuMilli CPU millicores @return this builder */
        public Builder cpuMilli(Integer cpuMilli) {
            this.cpuMilli = cpuMilli;
            return this;
        }

        /** @param memoryMb memory in MiB @return this builder */
        public Builder memoryMb(Integer memoryMb) {
            this.memoryMb = memoryMb;
            return this;
        }

        /** @param diskSizeMb disk size in MiB @return this builder */
        public Builder diskSizeMb(Integer diskSizeMb) {
            this.diskSizeMb = diskSizeMb;
            return this;
        }

        /** @param state lifecycle state @return this builder */
        public Builder state(SandboxState state) {
            this.state = state;
            return this;
        }

        /** @param metadata sandbox metadata @return this builder */
        public Builder metadata(Map<String, String> metadata) {
            this.metadata = metadata;
            return this;
        }

        /** @param restartStatus restart status @return this builder */
        public Builder restartStatus(RestartStatus restartStatus) {
            this.restartStatus = restartStatus;
            return this;
        }

        /** @param volumeMounts volume mounts @return this builder */
        public Builder volumeMounts(List<SandboxVolumeMount> volumeMounts) {
            this.volumeMounts = volumeMounts;
            return this;
        }

        /** @return a new {@link SandboxDetail} */
        public SandboxDetail build() {
            return new SandboxDetail(this);
        }
    }
}
