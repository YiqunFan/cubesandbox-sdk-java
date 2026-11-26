package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Detailed template response returned by {@code GET /templates/{templateId}} and {@code PUT /templates/{templateId}/alias}.
 */
public class TemplateDetail {
    private String templateId;
    private Boolean isPublic;
    private String status;
    private List<String> aliases;
    private Boolean allowInternetAccess;
    private Object createRequest;
    private String createdAt;
    private String instanceType;
    private String jobId;
    private String lastError;
    private String networkType;
    private List<Object> replicas;
    private String version;

    /**
     * Creates an empty {@link TemplateDetail}.
     */
    public TemplateDetail() {
    }

    private TemplateDetail(Builder builder) {
        this.templateId = builder.templateId;
        this.isPublic = builder.isPublic;
        this.status = builder.status;
        this.aliases = builder.aliases != null ? List.copyOf(builder.aliases) : Collections.emptyList();
        this.allowInternetAccess = builder.allowInternetAccess;
        this.createRequest = builder.createRequest;
        this.createdAt = builder.createdAt;
        this.instanceType = builder.instanceType;
        this.jobId = builder.jobId;
        this.lastError = builder.lastError;
        this.networkType = builder.networkType;
        this.replicas = builder.replicas != null ? List.copyOf(builder.replicas) : Collections.emptyList();
        this.version = builder.version;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return template identifier */
    public String getTemplateId() {
        return templateId;
    }

    /** @return whether the template is public */
    public Boolean getPublic() {
        return isPublic;
    }

    /** @return template status */
    public String getStatus() {
        return status;
    }

    /** @return unmodifiable list of aliases */
    public List<String> getAliases() {
        return aliases == null ? Collections.emptyList() : Collections.unmodifiableList(aliases);
    }

    /** @return whether public internet access is allowed */
    public Boolean getAllowInternetAccess() {
        return allowInternetAccess;
    }

    /** @return original create request payload, if available */
    public Object getCreateRequest() {
        return createRequest;
    }

    /** @return creation timestamp string */
    public String getCreatedAt() {
        return createdAt;
    }

    /** @return instance type */
    public String getInstanceType() {
        return instanceType;
    }

    /** @return latest create/rebuild job ID */
    public String getJobId() {
        return jobId;
    }

    /** @return last build error message */
    public String getLastError() {
        return lastError;
    }

    /** @return network type (e.g. {@code "tap"}) */
    public String getNetworkType() {
        return networkType;
    }

    /** @return unmodifiable list of node replica descriptors */
    public List<Object> getReplicas() {
        return replicas == null ? Collections.emptyList() : Collections.unmodifiableList(replicas);
    }

    /** @return template version */
    public String getVersion() {
        return version;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TemplateDetail that)) {
            return false;
        }
        return Objects.equals(templateId, that.templateId)
                && Objects.equals(isPublic, that.isPublic)
                && Objects.equals(status, that.status)
                && Objects.equals(aliases, that.aliases)
                && Objects.equals(allowInternetAccess, that.allowInternetAccess)
                && Objects.equals(createRequest, that.createRequest)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(instanceType, that.instanceType)
                && Objects.equals(jobId, that.jobId)
                && Objects.equals(lastError, that.lastError)
                && Objects.equals(networkType, that.networkType)
                && Objects.equals(replicas, that.replicas)
                && Objects.equals(version, that.version);
    }

    @Override
    public int hashCode() {
        return Objects.hash(templateId, isPublic, status, aliases, allowInternetAccess, createRequest,
                createdAt, instanceType, jobId, lastError, networkType, replicas, version);
    }

    @Override
    public String toString() {
        return "TemplateDetail{" +
                "templateId='" + templateId + '\'' +
                ", isPublic=" + isPublic +
                ", status='" + status + '\'' +
                ", aliases=" + aliases +
                ", version='" + version + '\'' +
                '}';
    }

    /** Builder for {@link TemplateDetail}. */
    public static final class Builder {
        private String templateId;
        private Boolean isPublic;
        private String status;
        private List<String> aliases;
        private Boolean allowInternetAccess;
        private Object createRequest;
        private String createdAt;
        private String instanceType;
        private String jobId;
        private String lastError;
        private String networkType;
        private List<Object> replicas;
        private String version;

        private Builder() {
        }

        /** @param templateId template ID @return this builder */
        public Builder templateId(String templateId) {
            this.templateId = templateId;
            return this;
        }

        /** @param isPublic public flag @return this builder */
        public Builder isPublic(Boolean isPublic) {
            this.isPublic = isPublic;
            return this;
        }

        /** @param status template status @return this builder */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /** @param aliases template aliases @return this builder */
        public Builder aliases(List<String> aliases) {
            this.aliases = aliases;
            return this;
        }

        /** @param allowInternetAccess public internet flag @return this builder */
        public Builder allowInternetAccess(Boolean allowInternetAccess) {
            this.allowInternetAccess = allowInternetAccess;
            return this;
        }

        /** @param createRequest original create request object @return this builder */
        public Builder createRequest(Object createRequest) {
            this.createRequest = createRequest;
            return this;
        }

        /** @param createdAt creation timestamp string @return this builder */
        public Builder createdAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /** @param instanceType instance type @return this builder */
        public Builder instanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }

        /** @param jobId job ID @return this builder */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /** @param lastError last error @return this builder */
        public Builder lastError(String lastError) {
            this.lastError = lastError;
            return this;
        }

        /** @param networkType network type @return this builder */
        public Builder networkType(String networkType) {
            this.networkType = networkType;
            return this;
        }

        /** @param replicas replica list @return this builder */
        public Builder replicas(List<Object> replicas) {
            this.replicas = replicas;
            return this;
        }

        /** @param version template version @return this builder */
        public Builder version(String version) {
            this.version = version;
            return this;
        }

        /** @return a new {@link TemplateDetail} */
        public TemplateDetail build() {
            return new TemplateDetail(this);
        }
    }
}
