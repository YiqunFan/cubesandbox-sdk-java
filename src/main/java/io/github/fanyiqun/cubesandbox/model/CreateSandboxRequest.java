package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Request body for creating a sandbox via {@code POST /sandboxes}.
 */
public class CreateSandboxRequest {
    private String templateId;
    private Integer timeout;
    private Boolean allowInternetAccess;
    private Boolean autoPause;
    private SandboxAutoResume autoResume;
    private String backend;
    private List<String> distributionScope;
    private Map<String, String> envVars;
    private LivenessProbe livenessProbe;
    private SandboxLifecycleConfig lifecycle;
    private Map<String, Object> mcp;
    private Map<String, String> metadata;
    private SandboxNetworkConfig network;
    private RestartBackoff restartBackoff;
    private String restartPolicy;
    private Boolean secure;
    private List<SandboxVolumeMount> volumeMounts;

    /**
     * Creates an empty {@link CreateSandboxRequest}.
     */
    public CreateSandboxRequest() {
    }

    private CreateSandboxRequest(Builder builder) {
        this.templateId = builder.templateId;
        this.timeout = builder.timeout;
        this.allowInternetAccess = builder.allowInternetAccess;
        this.autoPause = builder.autoPause;
        this.autoResume = builder.autoResume;
        this.backend = builder.backend;
        this.distributionScope = builder.distributionScope != null ? List.copyOf(builder.distributionScope) : null;
        this.envVars = builder.envVars != null ? new LinkedHashMap<>(builder.envVars) : null;
        this.livenessProbe = builder.livenessProbe;
        this.lifecycle = builder.lifecycle;
        this.mcp = builder.mcp != null ? new LinkedHashMap<>(builder.mcp) : null;
        this.metadata = builder.metadata != null ? new LinkedHashMap<>(builder.metadata) : null;
        this.network = builder.network;
        this.restartBackoff = builder.restartBackoff;
        this.restartPolicy = builder.restartPolicy;
        this.secure = builder.secure;
        this.volumeMounts = builder.volumeMounts != null ? List.copyOf(builder.volumeMounts) : null;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return template identifier or alias */
    public String getTemplateId() {
        return templateId;
    }

    /** @return idle TTL in seconds */
    public Integer getTimeout() {
        return timeout;
    }

    /** @return whether public internet access is allowed */
    public Boolean getAllowInternetAccess() {
        return allowInternetAccess;
    }

    /** @return whether to pause instead of killing on timeout */
    public Boolean getAutoPause() {
        return autoPause;
    }

    /** @return auto-resume configuration */
    public SandboxAutoResume getAutoResume() {
        return autoResume;
    }

    /** @return CoW backend ({@code "xfs"} | {@code "s3"}) */
    public String getBackend() {
        return backend;
    }

    /** @return unmodifiable list of target node IDs/IPs, or {@code null} */
    public List<String> getDistributionScope() {
        return distributionScope == null ? null : Collections.unmodifiableList(distributionScope);
    }

    /** @return unmodifiable map of environment variables, or {@code null} */
    public Map<String, String> getEnvVars() {
        return envVars == null ? null : Collections.unmodifiableMap(envVars);
    }

    /** @return liveness probe configuration */
    public LivenessProbe getLivenessProbe() {
        return livenessProbe;
    }

    /** @return lifecycle configuration */
    public SandboxLifecycleConfig getLifecycle() {
        return lifecycle;
    }

    /** @return unmodifiable MCP server configuration map, or {@code null} */
    public Map<String, Object> getMcp() {
        return mcp == null ? null : Collections.unmodifiableMap(mcp);
    }

    /** @return unmodifiable metadata map, or {@code null} */
    public Map<String, String> getMetadata() {
        return metadata == null ? null : Collections.unmodifiableMap(metadata);
    }

    /** @return network configuration */
    public SandboxNetworkConfig getNetwork() {
        return network;
    }

    /** @return restart backoff configuration */
    public RestartBackoff getRestartBackoff() {
        return restartBackoff;
    }

    /** @return restart policy ({@code "Never"}, {@code "OnFailure"}, or {@code "Always"}) */
    public String getRestartPolicy() {
        return restartPolicy;
    }

    /** @return whether envd access token security is enabled */
    public Boolean getSecure() {
        return secure;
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
        if (!(o instanceof CreateSandboxRequest that)) {
            return false;
        }
        return Objects.equals(templateId, that.templateId)
                && Objects.equals(timeout, that.timeout)
                && Objects.equals(allowInternetAccess, that.allowInternetAccess)
                && Objects.equals(autoPause, that.autoPause)
                && Objects.equals(autoResume, that.autoResume)
                && Objects.equals(backend, that.backend)
                && Objects.equals(distributionScope, that.distributionScope)
                && Objects.equals(envVars, that.envVars)
                && Objects.equals(livenessProbe, that.livenessProbe)
                && Objects.equals(lifecycle, that.lifecycle)
                && Objects.equals(mcp, that.mcp)
                && Objects.equals(metadata, that.metadata)
                && Objects.equals(network, that.network)
                && Objects.equals(restartBackoff, that.restartBackoff)
                && Objects.equals(restartPolicy, that.restartPolicy)
                && Objects.equals(secure, that.secure)
                && Objects.equals(volumeMounts, that.volumeMounts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(templateId, timeout, allowInternetAccess, autoPause, autoResume, backend,
                distributionScope, envVars, livenessProbe, lifecycle, mcp, metadata, network,
                restartBackoff, restartPolicy, secure, volumeMounts);
    }

    @Override
    public String toString() {
        return "CreateSandboxRequest{" +
                "templateId='" + templateId + '\'' +
                ", timeout=" + timeout +
                ", allowInternetAccess=" + allowInternetAccess +
                ", backend='" + backend + '\'' +
                '}';
    }

    /** Builder for {@link CreateSandboxRequest}. */
    public static final class Builder {
        private String templateId;
        private Integer timeout;
        private Boolean allowInternetAccess;
        private Boolean autoPause;
        private SandboxAutoResume autoResume;
        private String backend;
        private List<String> distributionScope;
        private Map<String, String> envVars;
        private LivenessProbe livenessProbe;
        private SandboxLifecycleConfig lifecycle;
        private Map<String, Object> mcp;
        private Map<String, String> metadata;
        private SandboxNetworkConfig network;
        private RestartBackoff restartBackoff;
        private String restartPolicy;
        private Boolean secure;
        private List<SandboxVolumeMount> volumeMounts;

        private Builder() {
        }

        /** @param templateId template identifier or alias (required) @return this builder */
        public Builder templateId(String templateId) {
            this.templateId = templateId;
            return this;
        }

        /** @param timeout idle TTL in seconds @return this builder */
        public Builder timeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }

        /** @param allowInternetAccess allow public internet access @return this builder */
        public Builder allowInternetAccess(Boolean allowInternetAccess) {
            this.allowInternetAccess = allowInternetAccess;
            return this;
        }

        /** @param autoPause pause instead of killing on timeout @return this builder */
        public Builder autoPause(Boolean autoPause) {
            this.autoPause = autoPause;
            return this;
        }

        /** @param autoResume bare-boolean auto-resume flag @return this builder */
        public Builder autoResume(Boolean autoResume) {
            this.autoResume = autoResume == null ? null : SandboxAutoResume.ofBoolean(autoResume);
            return this;
        }

        /** @param autoResume auto-resume configuration @return this builder */
        public Builder autoResume(SandboxAutoResume autoResume) {
            this.autoResume = autoResume;
            return this;
        }

        /** @param backend CoW backend ({@code "xfs"} | {@code "s3"}) @return this builder */
        public Builder backend(String backend) {
            this.backend = backend;
            return this;
        }

        /** @param distributionScope target node IDs/IPs @return this builder */
        public Builder distributionScope(List<String> distributionScope) {
            this.distributionScope = distributionScope;
            return this;
        }

        /** @param envVars environment variables @return this builder */
        public Builder envVars(Map<String, String> envVars) {
            this.envVars = envVars;
            return this;
        }

        /** @param livenessProbe liveness probe configuration @return this builder */
        public Builder livenessProbe(LivenessProbe livenessProbe) {
            this.livenessProbe = livenessProbe;
            return this;
        }

        /** @param lifecycle lifecycle configuration @return this builder */
        public Builder lifecycle(SandboxLifecycleConfig lifecycle) {
            this.lifecycle = lifecycle;
            return this;
        }

        /** @param mcp MCP server map @return this builder */
        public Builder mcp(Map<String, Object> mcp) {
            this.mcp = mcp;
            return this;
        }

        /** @param metadata sandbox metadata @return this builder */
        public Builder metadata(Map<String, String> metadata) {
            this.metadata = metadata;
            return this;
        }

        /** @param network network policy configuration @return this builder */
        public Builder network(SandboxNetworkConfig network) {
            this.network = network;
            return this;
        }

        /** @param restartBackoff restart backoff configuration @return this builder */
        public Builder restartBackoff(RestartBackoff restartBackoff) {
            this.restartBackoff = restartBackoff;
            return this;
        }

        /** @param restartPolicy restart policy @return this builder */
        public Builder restartPolicy(String restartPolicy) {
            this.restartPolicy = restartPolicy;
            return this;
        }

        /** @param secure envd access token security flag @return this builder */
        public Builder secure(Boolean secure) {
            this.secure = secure;
            return this;
        }

        /** @param volumeMounts volume mounts @return this builder */
        public Builder volumeMounts(List<SandboxVolumeMount> volumeMounts) {
            this.volumeMounts = volumeMounts;
            return this;
        }

        /** @return a new {@link CreateSandboxRequest} */
        public CreateSandboxRequest build() {
            if (templateId == null || templateId.isBlank()) {
                throw new IllegalArgumentException("templateId must not be null or blank");
            }
            return new CreateSandboxRequest(this);
        }
    }
}
