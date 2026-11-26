package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Status response returned by {@code GET /templates/{templateId}/builds/{buildId}/status}.
 */
public class TemplateBuildStatus {
    private String buildId;
    private String templateId;
    private String status;
    private Integer progress;
    private String message;

    /**
     * Creates an empty {@link TemplateBuildStatus}.
     */
    public TemplateBuildStatus() {
    }

    private TemplateBuildStatus(Builder builder) {
        this.buildId = builder.buildId;
        this.templateId = builder.templateId;
        this.status = builder.status;
        this.progress = builder.progress;
        this.message = builder.message;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return build identifier */
    public String getBuildId() {
        return buildId;
    }

    /** @return template identifier */
    public String getTemplateId() {
        return templateId;
    }

    /** @return build status */
    public String getStatus() {
        return status;
    }

    /** @return build progress percentage */
    public Integer getProgress() {
        return progress;
    }

    /** @return status message */
    public String getMessage() {
        return message;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TemplateBuildStatus that)) {
            return false;
        }
        return Objects.equals(buildId, that.buildId)
                && Objects.equals(templateId, that.templateId)
                && Objects.equals(status, that.status)
                && Objects.equals(progress, that.progress)
                && Objects.equals(message, that.message);
    }

    @Override
    public int hashCode() {
        return Objects.hash(buildId, templateId, status, progress, message);
    }

    @Override
    public String toString() {
        return "TemplateBuildStatus{" +
                "buildId='" + buildId + '\'' +
                ", templateId='" + templateId + '\'' +
                ", status='" + status + '\'' +
                ", progress=" + progress +
                ", message='" + message + '\'' +
                '}';
    }

    /** Builder for {@link TemplateBuildStatus}. */
    public static final class Builder {
        private String buildId;
        private String templateId;
        private String status;
        private Integer progress;
        private String message;

        private Builder() {
        }

        /** @param buildId build ID @return this builder */
        public Builder buildId(String buildId) {
            this.buildId = buildId;
            return this;
        }

        /** @param templateId template ID @return this builder */
        public Builder templateId(String templateId) {
            this.templateId = templateId;
            return this;
        }

        /** @param status status @return this builder */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /** @param progress progress @return this builder */
        public Builder progress(Integer progress) {
            this.progress = progress;
            return this;
        }

        /** @param message message @return this builder */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /** @return a new {@link TemplateBuildStatus} */
        public TemplateBuildStatus build() {
            return new TemplateBuildStatus(this);
        }
    }
}
