package io.github.yiqunfan.cubesandbox.model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * {@code POST /v2/sandboxes} V2 创建沙箱请求体。
 *
 * <p>相比 V1，额外支持 {@link #getAutoPauseMemory()} 以控制自动暂停时是否保留内存快照。</p>
 */
public class CreateSandboxV2Request {
    private String templateId;
    private Integer timeout;
    private Boolean allowInternetAccess;
    private Boolean autoPause;
    private Boolean autoPauseMemory;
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
     * 创建空的 {@link CreateSandboxV2Request} 实例。
     */
    public CreateSandboxV2Request() {
    }

    private CreateSandboxV2Request(Builder builder) {
        this.templateId = builder.templateId;
        this.timeout = builder.timeout;
        this.allowInternetAccess = builder.allowInternetAccess;
        this.autoPause = builder.autoPause;
        this.autoPauseMemory = builder.autoPauseMemory;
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

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 模板 ID 或别名（必填） */
    public String getTemplateId() {
        return templateId;
    }

    /** @return 沙箱空闲超时时长（单位：秒） */
    public Integer getTimeout() {
        return timeout;
    }

    /** @return 是否允许公网访问 */
    public Boolean getAllowInternetAccess() {
        return allowInternetAccess;
    }

    /** @return 超时后是否暂停沙箱而非销毁 */
    public Boolean getAutoPause() {
        return autoPause;
    }

    /** @return 自动暂停时是否保留完整内存快照（服务端默认 {@code true}） */
    public Boolean getAutoPauseMemory() {
        return autoPauseMemory;
    }

    /** @return 自动恢复配置 */
    public SandboxAutoResume getAutoResume() {
        return autoResume;
    }

    /** @return CoW 存储后端（{@code "xfs"} 或 {@code "s3"}） */
    public String getBackend() {
        return backend;
    }

    /** @return 目标调度节点 ID/IP 不可变列表，未设置时返回 {@code null} */
    public List<String> getDistributionScope() {
        return distributionScope == null ? null : Collections.unmodifiableList(distributionScope);
    }

    /** @return 环境变量不可变映射，未设置时返回 {@code null} */
    public Map<String, String> getEnvVars() {
        return envVars == null ? null : Collections.unmodifiableMap(envVars);
    }

    /** @return 存活探针配置 */
    public LivenessProbe getLivenessProbe() {
        return livenessProbe;
    }

    /** @return 生命周期配置 */
    public SandboxLifecycleConfig getLifecycle() {
        return lifecycle;
    }

    /** @return MCP 服务配置不可变映射，未设置时返回 {@code null} */
    public Map<String, Object> getMcp() {
        return mcp == null ? null : Collections.unmodifiableMap(mcp);
    }

    /** @return 元数据不可变映射，未设置时返回 {@code null} */
    public Map<String, String> getMetadata() {
        return metadata == null ? null : Collections.unmodifiableMap(metadata);
    }

    /** @return 网络策略配置 */
    public SandboxNetworkConfig getNetwork() {
        return network;
    }

    /** @return 重启退避配置 */
    public RestartBackoff getRestartBackoff() {
        return restartBackoff;
    }

    /** @return 重启策略 */
    public String getRestartPolicy() {
        return restartPolicy;
    }

    /** @return 是否启用 envd 访问令牌安全校验 */
    public Boolean getSecure() {
        return secure;
    }

    /** @return 持久化卷挂载列表（不可变），未设置时返回 {@code null} */
    public List<SandboxVolumeMount> getVolumeMounts() {
        return volumeMounts == null ? null : Collections.unmodifiableList(volumeMounts);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CreateSandboxV2Request that)) {
            return false;
        }
        return Objects.equals(templateId, that.templateId)
                && Objects.equals(timeout, that.timeout)
                && Objects.equals(allowInternetAccess, that.allowInternetAccess)
                && Objects.equals(autoPause, that.autoPause)
                && Objects.equals(autoPauseMemory, that.autoPauseMemory)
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
        return Objects.hash(templateId, timeout, allowInternetAccess, autoPause, autoPauseMemory, autoResume,
                backend, distributionScope, envVars, livenessProbe, lifecycle, mcp, metadata, network,
                restartBackoff, restartPolicy, secure, volumeMounts);
    }

    @Override
    public String toString() {
        return "CreateSandboxV2Request{" +
                "templateId='" + templateId + '\'' +
                ", timeout=" + timeout +
                ", autoPauseMemory=" + autoPauseMemory +
                '}';
    }

    /** {@link CreateSandboxV2Request} 的建造器。 */
    public static final class Builder {
        private String templateId;
        private Integer timeout;
        private Boolean allowInternetAccess;
        private Boolean autoPause;
        private Boolean autoPauseMemory;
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

        /**
         * @param templateId 模板 ID 或别名（必填）
         * @return 当前建造器
         */
        public Builder templateId(String templateId) {
            this.templateId = templateId;
            return this;
        }

        /**
         * @param timeout 空闲超时时长（秒）
         * @return 当前建造器
         */
        public Builder timeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }

        /**
         * @param allowInternetAccess 是否允许公网访问
         * @return 当前建造器
         */
        public Builder allowInternetAccess(Boolean allowInternetAccess) {
            this.allowInternetAccess = allowInternetAccess;
            return this;
        }

        /**
         * @param autoPause 超时后是否自动暂停
         * @return 当前建造器
         */
        public Builder autoPause(Boolean autoPause) {
            this.autoPause = autoPause;
            return this;
        }

        /**
         * @param autoPauseMemory 自动暂停时是否保留内存快照
         * @return 当前建造器
         */
        public Builder autoPauseMemory(Boolean autoPauseMemory) {
            this.autoPauseMemory = autoPauseMemory;
            return this;
        }

        /**
         * @param autoResume 裸布尔值形式的自动恢复开关
         * @return 当前建造器
         */
        public Builder autoResume(Boolean autoResume) {
            this.autoResume = autoResume == null ? null : SandboxAutoResume.ofBoolean(autoResume);
            return this;
        }

        /**
         * @param autoResume 自动恢复配置对象
         * @return 当前建造器
         */
        public Builder autoResume(SandboxAutoResume autoResume) {
            this.autoResume = autoResume;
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
         * @param distributionScope 目标节点 ID/IP 列表
         * @return 当前建造器
         */
        public Builder distributionScope(List<String> distributionScope) {
            this.distributionScope = distributionScope;
            return this;
        }

        /**
         * @param envVars 环境变量映射
         * @return 当前建造器
         */
        public Builder envVars(Map<String, String> envVars) {
            this.envVars = envVars;
            return this;
        }

        /**
         * @param livenessProbe 存活探针配置
         * @return 当前建造器
         */
        public Builder livenessProbe(LivenessProbe livenessProbe) {
            this.livenessProbe = livenessProbe;
            return this;
        }

        /**
         * @param lifecycle 生命周期配置
         * @return 当前建造器
         */
        public Builder lifecycle(SandboxLifecycleConfig lifecycle) {
            this.lifecycle = lifecycle;
            return this;
        }

        /**
         * @param mcp MCP 服务配置映射
         * @return 当前建造器
         */
        public Builder mcp(Map<String, Object> mcp) {
            this.mcp = mcp;
            return this;
        }

        /**
         * @param metadata 元数据映射
         * @return 当前建造器
         */
        public Builder metadata(Map<String, String> metadata) {
            this.metadata = metadata;
            return this;
        }

        /**
         * @param network 网络策略配置
         * @return 当前建造器
         */
        public Builder network(SandboxNetworkConfig network) {
            this.network = network;
            return this;
        }

        /**
         * @param restartBackoff 重启退避配置
         * @return 当前建造器
         */
        public Builder restartBackoff(RestartBackoff restartBackoff) {
            this.restartBackoff = restartBackoff;
            return this;
        }

        /**
         * @param restartPolicy 重启策略
         * @return 当前建造器
         */
        public Builder restartPolicy(String restartPolicy) {
            this.restartPolicy = restartPolicy;
            return this;
        }

        /**
         * @param secure envd 安全令牌开关
         * @return 当前建造器
         */
        public Builder secure(Boolean secure) {
            this.secure = secure;
            return this;
        }

        /**
         * @param volumeMounts 卷挂载配置列表
         * @return 当前建造器
         */
        public Builder volumeMounts(List<SandboxVolumeMount> volumeMounts) {
            this.volumeMounts = volumeMounts;
            return this;
        }

        /**
         * 构建 {@link CreateSandboxV2Request} 实例。
         *
         * @return 新的 {@link CreateSandboxV2Request} 实例
         * @throws IllegalArgumentException 当必填的 {@code templateId} 为 null 或空白时抛出
         */
        public CreateSandboxV2Request build() {
            if (templateId == null || templateId.isBlank()) {
                throw new IllegalArgumentException("templateId must not be null or blank");
            }
            return new CreateSandboxV2Request(this);
        }
    }
}
