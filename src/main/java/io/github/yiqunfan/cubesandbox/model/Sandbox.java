package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * 创建、连接、恢复或分叉成功时返回的沙箱连接与访问凭据信息。
 */
public class Sandbox {
    private String templateId;
    private String sandboxId;
    private String clientId;
    private String envdVersion;
    private String alias;
    private String domain;
    private String envdAccessToken;
    private String trafficAccessToken;

    /**
     * 创建空的 {@link Sandbox} 实例。
     */
    public Sandbox() {
    }

    private Sandbox(Builder builder) {
        this.templateId = builder.templateId;
        this.sandboxId = builder.sandboxId;
        this.clientId = builder.clientId;
        this.envdVersion = builder.envdVersion;
        this.alias = builder.alias;
        this.domain = builder.domain;
        this.envdAccessToken = builder.envdAccessToken;
        this.trafficAccessToken = builder.trafficAccessToken;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 所属模板 ID */
    public String getTemplateId() {
        return templateId;
    }

    /** @return 沙箱唯一标识 ID */
    public String getSandboxId() {
        return sandboxId;
    }

    /** @return 调度节点/客户端标识 ID */
    public String getClientId() {
        return clientId;
    }

    /** @return 沙箱内 {@code envd} 守护进程版本 */
    public String getEnvdVersion() {
        return envdVersion;
    }

    /** @return 模板别名（若存在） */
    public String getAlias() {
        return alias;
    }

    /** @return 沙箱访问域名（若存在） */
    public String getDomain() {
        return domain;
    }

    /** @return {@code envd} 访问令牌（开启安全模式时返回） */
    public String getEnvdAccessToken() {
        return envdAccessToken;
    }

    /** @return 沙箱入站流量访问令牌（若存在） */
    public String getTrafficAccessToken() {
        return trafficAccessToken;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Sandbox that)) {
            return false;
        }
        return Objects.equals(templateId, that.templateId)
                && Objects.equals(sandboxId, that.sandboxId)
                && Objects.equals(clientId, that.clientId)
                && Objects.equals(envdVersion, that.envdVersion)
                && Objects.equals(alias, that.alias)
                && Objects.equals(domain, that.domain)
                && Objects.equals(envdAccessToken, that.envdAccessToken)
                && Objects.equals(trafficAccessToken, that.trafficAccessToken);
    }

    @Override
    public int hashCode() {
        return Objects.hash(templateId, sandboxId, clientId, envdVersion, alias, domain, envdAccessToken, trafficAccessToken);
    }

    @Override
    public String toString() {
        // 脱敏省略 envdAccessToken 与 trafficAccessToken，防止访问令牌意外打印到日志
        return "Sandbox{" +
                "templateId='" + templateId + '\'' +
                ", sandboxId='" + sandboxId + '\'' +
                ", clientId='" + clientId + '\'' +
                ", envdVersion='" + envdVersion + '\'' +
                ", alias='" + alias + '\'' +
                ", domain='" + domain + '\'' +
                '}';
    }

    /** {@link Sandbox} 的建造器。 */
    public static final class Builder {
        private String templateId;
        private String sandboxId;
        private String clientId;
        private String envdVersion;
        private String alias;
        private String domain;
        private String envdAccessToken;
        private String trafficAccessToken;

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
         * @param clientId 客户端/节点 ID
         * @return 当前建造器
         */
        public Builder clientId(String clientId) {
            this.clientId = clientId;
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
         * @param alias 模板别名
         * @return 当前建造器
         */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /**
         * @param domain 沙箱访问域名
         * @return 当前建造器
         */
        public Builder domain(String domain) {
            this.domain = domain;
            return this;
        }

        /**
         * @param envdAccessToken envd 访问令牌
         * @return 当前建造器
         */
        public Builder envdAccessToken(String envdAccessToken) {
            this.envdAccessToken = envdAccessToken;
            return this;
        }

        /**
         * @param trafficAccessToken 流量访问令牌
         * @return 当前建造器
         */
        public Builder trafficAccessToken(String trafficAccessToken) {
            this.trafficAccessToken = trafficAccessToken;
            return this;
        }

        /** @return 新的 {@link Sandbox} 实例 */
        public Sandbox build() {
            return new Sandbox(this);
        }
    }
}
