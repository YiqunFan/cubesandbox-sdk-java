package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * {@code GET /templates/{templateId}/builds/{buildId}/status} 返回的构建状态响应。
 */
public class TemplateBuildStatus {
    private String buildId;
    private String templateId;
    private String status;
    private Integer progress;
    private String message;

    /**
     * 创建空的 {@link TemplateBuildStatus} 实例。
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

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 构建任务 ID */
    public String getBuildId() {
        return buildId;
    }

    /** @return 模板 ID */
    public String getTemplateId() {
        return templateId;
    }

    /** @return 当前构建状态 */
    public String getStatus() {
        return status;
    }

    /** @return 当前进度百分比（0..100） */
    public Integer getProgress() {
        return progress;
    }

    /** @return 状态附带描述消息 */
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

    /** {@link TemplateBuildStatus} 的建造器。 */
    public static final class Builder {
        private String buildId;
        private String templateId;
        private String status;
        private Integer progress;
        private String message;

        private Builder() {
        }

        /**
         * @param buildId 构建任务 ID
         * @return 当前建造器
         */
        public Builder buildId(String buildId) {
            this.buildId = buildId;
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
         * @param status 构建状态
         * @return 当前建造器
         */
        public Builder status(String status) {
            this.status = status;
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
         * @param message 状态描述消息
         * @return 当前建造器
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /** @return 新的 {@link TemplateBuildStatus} 实例 */
        public TemplateBuildStatus build() {
            return new TemplateBuildStatus(this);
        }
    }
}
