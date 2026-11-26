package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Template summary item returned by {@code GET /templates}.
 */
public class TemplateSummary {
    private String templateId;
    private Boolean isPublic;
    private String status;
    private List<String> aliases;
    private String createdAt;
    private String imageInfo;
    private String instanceType;
    private String jobId;
    private String lastError;
    private String version;

    /**
     * Creates an empty {@link TemplateSummary}.
     */
    public TemplateSummary() {
    }

    private TemplateSummary(Builder builder) {
        this.templateId = builder.templateId;
        this.isPublic = builder.isPublic;
        this.status = builder.status;
        this.aliases = builder.aliases != null ? List.copyOf(builder.aliases) : Collections.emptyList();
        this.createdAt = builder.createdAt;
        this.imageInfo = builder.imageInfo;
        this.instanceType = builder.instanceType;
        this.jobId = builder.jobId;
        this.lastError = builder.lastError;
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

    /** @return creation timestamp string */
    public String getCreatedAt() {
        return createdAt;
    }

    /** @return image metadata string */
    public String getImageInfo() {
        return imageInfo;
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

    /** @return template version */
    public String getVersion() {
        return version;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TemplateSummary that)) {
            return false;
        }
        return Objects.equals(templateId, that.templateId)
                && Objects.equals(isPublic, that.isPublic)
                && Objects.equals(status, that.status)
                && Objects.equals(aliases, that.aliases)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(imageInfo, that.imageInfo)
                && Objects.equals(instanceType, that.instanceType)
                && Objects.equals(jobId, that.jobId)
                && Objects.equals(lastError, that.lastError)
                && Objects.equals(version, that.version);
    }

    @Override
    public int hashCode() {
        return Objects.hash(templateId, isPublic, status, aliases, createdAt, imageInfo, instanceType, jobId, lastError, version);
    }

    @Override
    public String toString() {
        return "TemplateSummary{" +
                "templateId='" + templateId + '\'' +
                ", isPublic=" + isPublic +
                ", status='" + status + '\'' +
                ", aliases=" + aliases +
                '}';
    }

    /** Builder for {@link TemplateSummary}. */
    public static final class Builder {
        private String templateId;
        private Boolean isPublic;
        private String status;
        private List<String> aliases;
        private String createdAt;
        private String imageInfo;
        private String instanceType;
        private String jobId;
        private String lastError;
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

        /** @param createdAt creation timestamp string @return this builder */
        public Builder createdAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /** @param imageInfo image info @return this builder */
        public Builder imageInfo(String imageInfo) {
            this.imageInfo = imageInfo;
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

        /** @param version template version @return this builder */
        public Builder version(String version) {
            this.version = version;
            return this;
        }

        /** @return a new {@link TemplateSummary} */
        public TemplateSummary build() {
            return new TemplateSummary(this);
        }
    }
}
