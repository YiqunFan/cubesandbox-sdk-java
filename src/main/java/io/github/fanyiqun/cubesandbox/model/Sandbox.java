package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Sandbox connection details returned on sandbox creation, connection, or resume.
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
     * Creates an empty {@link Sandbox}.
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

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return template identifier */
    public String getTemplateId() {
        return templateId;
    }

    /** @return sandbox identifier */
    public String getSandboxId() {
        return sandboxId;
    }

    /** @return client identifier */
    public String getClientId() {
        return clientId;
    }

    /** @return envd daemon version */
    public String getEnvdVersion() {
        return envdVersion;
    }

    /** @return template alias, if any */
    public String getAlias() {
        return alias;
    }

    /** @return sandbox domain, if any */
    public String getDomain() {
        return domain;
    }

    /** @return envd access token, if any */
    public String getEnvdAccessToken() {
        return envdAccessToken;
    }

    /** @return traffic access token, if any */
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
        return "Sandbox{" +
                "templateId='" + templateId + '\'' +
                ", sandboxId='" + sandboxId + '\'' +
                ", clientId='" + clientId + '\'' +
                ", envdVersion='" + envdVersion + '\'' +
                ", alias='" + alias + '\'' +
                ", domain='" + domain + '\'' +
                '}';
    }

    /** Builder for {@link Sandbox}. */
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

        /** @param envdVersion envd version @return this builder */
        public Builder envdVersion(String envdVersion) {
            this.envdVersion = envdVersion;
            return this;
        }

        /** @param alias template alias @return this builder */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /** @param domain sandbox domain @return this builder */
        public Builder domain(String domain) {
            this.domain = domain;
            return this;
        }

        /** @param envdAccessToken envd access token @return this builder */
        public Builder envdAccessToken(String envdAccessToken) {
            this.envdAccessToken = envdAccessToken;
            return this;
        }

        /** @param trafficAccessToken traffic access token @return this builder */
        public Builder trafficAccessToken(String trafficAccessToken) {
            this.trafficAccessToken = trafficAccessToken;
            return this;
        }

        /** @return a new {@link Sandbox} */
        public Sandbox build() {
            return new Sandbox(this);
        }
    }
}
