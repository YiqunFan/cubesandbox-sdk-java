package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * {@code GET /templates} 返回的模板列表摘要条目。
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
     * 创建空的 {@link TemplateSummary} 实例。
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

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 模板 ID */
    public String getTemplateId() {
        return templateId;
    }

    /** @return 是否为公开模板 */
    public Boolean getPublic() {
        return isPublic;
    }

    /** @return 模板当前状态 */
    public String getStatus() {
        return status;
    }

    /** @return 模板别名不可变列表 */
    public List<String> getAliases() {
        return aliases == null ? Collections.emptyList() : Collections.unmodifiableList(aliases);
    }

    /** @return 创建时间字符串 */
    public String getCreatedAt() {
        return createdAt;
    }

    /** @return 镜像元信息字符串 */
    public String getImageInfo() {
        return imageInfo;
    }

    /** @return 所属实例规格类型 */
    public String getInstanceType() {
        return instanceType;
    }

    /** @return 最近一次创建或重建的任务 ID */
    public String getJobId() {
        return jobId;
    }

    /** @return 最近一次构建失败时的错误信息 */
    public String getLastError() {
        return lastError;
    }

    /** @return 模板版本号 */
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

    /** {@link TemplateSummary} 的建造器。 */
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

        /**
         * @param templateId 模板 ID
         * @return 当前建造器
         */
        public Builder templateId(String templateId) {
            this.templateId = templateId;
            return this;
        }

        /**
         * @param isPublic 是否公开
         * @return 当前建造器
         */
        public Builder isPublic(Boolean isPublic) {
            this.isPublic = isPublic;
            return this;
        }

        /**
         * @param status 模板状态
         * @return 当前建造器
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * @param aliases 别名列表
         * @return 当前建造器
         */
        public Builder aliases(List<String> aliases) {
            this.aliases = aliases;
            return this;
        }

        /**
         * @param createdAt 创建时间字符串
         * @return 当前建造器
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * @param imageInfo 镜像信息
         * @return 当前建造器
         */
        public Builder imageInfo(String imageInfo) {
            this.imageInfo = imageInfo;
            return this;
        }

        /**
         * @param instanceType 实例类型
         * @return 当前建造器
         */
        public Builder instanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }

        /**
         * @param jobId 构建任务 ID
         * @return 当前建造器
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * @param lastError 最近错误信息
         * @return 当前建造器
         */
        public Builder lastError(String lastError) {
            this.lastError = lastError;
            return this;
        }

        /**
         * @param version 模板版本号
         * @return 当前建造器
         */
        public Builder version(String version) {
            this.version = version;
            return this;
        }

        /** @return 新的 {@link TemplateSummary} 实例 */
        public TemplateSummary build() {
            return new TemplateSummary(this);
        }
    }
}
