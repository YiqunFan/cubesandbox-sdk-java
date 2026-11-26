package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Job envelope returned by template create, rebuild, and build-start operations.
 */
public class TemplateBuildJob {
    private String jobId;
    private String templateId;
    private String status;
    private String phase;
    private Integer progress;
    private String errorMessage;

    /**
     * Creates an empty {@link TemplateBuildJob}.
     */
    public TemplateBuildJob() {
    }

    private TemplateBuildJob(Builder builder) {
        this.jobId = builder.jobId;
        this.templateId = builder.templateId;
        this.status = builder.status;
        this.phase = builder.phase;
        this.progress = builder.progress;
        this.errorMessage = builder.errorMessage;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return build job identifier */
    public String getJobId() {
        return jobId;
    }

    /** @return template identifier */
    public String getTemplateId() {
        return templateId;
    }

    /** @return job status */
    public String getStatus() {
        return status;
    }

    /** @return current build phase */
    public String getPhase() {
        return phase;
    }

    /** @return build progress percentage */
    public Integer getProgress() {
        return progress;
    }

    /** @return error message if the job failed */
    public String getErrorMessage() {
        return errorMessage;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TemplateBuildJob that)) {
            return false;
        }
        return Objects.equals(jobId, that.jobId)
                && Objects.equals(templateId, that.templateId)
                && Objects.equals(status, that.status)
                && Objects.equals(phase, that.phase)
                && Objects.equals(progress, that.progress)
                && Objects.equals(errorMessage, that.errorMessage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(jobId, templateId, status, phase, progress, errorMessage);
    }

    @Override
    public String toString() {
        return "TemplateBuildJob{" +
                "jobId='" + jobId + '\'' +
                ", templateId='" + templateId + '\'' +
                ", status='" + status + '\'' +
                ", phase='" + phase + '\'' +
                ", progress=" + progress +
                '}';
    }

    /** Builder for {@link TemplateBuildJob}. */
    public static final class Builder {
        private String jobId;
        private String templateId;
        private String status;
        private String phase;
        private Integer progress;
        private String errorMessage;

        private Builder() {
        }

        /** @param jobId job ID @return this builder */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /** @param templateId template ID @return this builder */
        public Builder templateId(String templateId) {
            this.templateId = templateId;
            return this;
        }

        /** @param status job status @return this builder */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /** @param phase build phase @return this builder */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /** @param progress progress percentage @return this builder */
        public Builder progress(Integer progress) {
            this.progress = progress;
            return this;
        }

        /** @param errorMessage error message @return this builder */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /** @return a new {@link TemplateBuildJob} */
        public TemplateBuildJob build() {
            return new TemplateBuildJob(this);
        }
    }
}
