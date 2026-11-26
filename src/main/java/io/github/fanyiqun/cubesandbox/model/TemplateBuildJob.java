package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * 创建模板、重建模板或启动模板构建时返回的异步构建任务信封。
 */
public class TemplateBuildJob {
    private String jobId;
    private String templateId;
    private String status;
    private String phase;
    private Integer progress;
    private String errorMessage;

    /**
     * 创建空的 {@link TemplateBuildJob} 实例。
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

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 构建任务 ID */
    public String getJobId() {
        return jobId;
    }

    /** @return 关联的模板 ID */
    public String getTemplateId() {
        return templateId;
    }

    /** @return 构建任务状态 */
    public String getStatus() {
        return status;
    }

    /** @return 当前所处构建阶段 */
    public String getPhase() {
        return phase;
    }

    /** @return 构建进度百分比（0..100） */
    public Integer getProgress() {
        return progress;
    }

    /** @return 任务失败时的错误信息 */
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

    /** {@link TemplateBuildJob} 的建造器。 */
    public static final class Builder {
        private String jobId;
        private String templateId;
        private String status;
        private String phase;
        private Integer progress;
        private String errorMessage;

        private Builder() {
        }

        /**
         * @param jobId 任务 ID
         * @return 当前建造器
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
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
         * @param status 任务状态
         * @return 当前建造器
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * @param phase 构建阶段
         * @return 当前建造器
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * @param progress 构建进度百分比
         * @return 当前建造器
         */
        public Builder progress(Integer progress) {
            this.progress = progress;
            return this;
        }

        /**
         * @param errorMessage 错误信息
         * @return 当前建造器
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /** @return 新的 {@link TemplateBuildJob} 实例 */
        public TemplateBuildJob build() {
            return new TemplateBuildJob(this);
        }
    }
}
