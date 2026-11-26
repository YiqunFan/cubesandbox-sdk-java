package io.github.yiqunfan.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * {@code GET /templates/{templateId}} 与 {@code PUT /templates/{templateId}/alias} 返回的模板详细信息。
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
     * 创建空的 {@link TemplateDetail} 实例。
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

    /** @return 模板状态 */
    public String getStatus() {
        return status;
    }

    /** @return 模板别名不可变列表 */
    public List<String> getAliases() {
        return aliases == null ? Collections.emptyList() : Collections.unmodifiableList(aliases);
    }

    /** @return 是否默认允许公网访问 */
    public Boolean getAllowInternetAccess() {
        return allowInternetAccess;
    }

    /** @return 创建该模板时的原始请求载荷（若可用） */
    public Object getCreateRequest() {
        return createRequest;
    }

    /** @return 创建时间字符串 */
    public String getCreatedAt() {
        return createdAt;
    }

    /** @return 实例规格类型 */
    public String getInstanceType() {
        return instanceType;
    }

    /** @return 最近一次创建或重建的任务 ID */
    public String getJobId() {
        return jobId;
    }

    /** @return 最近一次构建错误信息 */
    public String getLastError() {
        return lastError;
    }

    /** @return 网络模式（如 {@code "tap"}） */
    public String getNetworkType() {
        return networkType;
    }

    /** @return 各节点上的副本状态描述不可变列表 */
    public List<Object> getReplicas() {
        return replicas == null ? Collections.emptyList() : Collections.unmodifiableList(replicas);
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

    /** {@link TemplateDetail} 的建造器。 */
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
         * @param allowInternetAccess 是否允许公网访问
         * @return 当前建造器
         */
        public Builder allowInternetAccess(Boolean allowInternetAccess) {
            this.allowInternetAccess = allowInternetAccess;
            return this;
        }

        /**
         * @param createRequest 原始创建请求对象
         * @return 当前建造器
         */
        public Builder createRequest(Object createRequest) {
            this.createRequest = createRequest;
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
         * @param networkType 网络类型
         * @return 当前建造器
         */
        public Builder networkType(String networkType) {
            this.networkType = networkType;
            return this;
        }

        /**
         * @param replicas 节点副本列表
         * @return 当前建造器
         */
        public Builder replicas(List<Object> replicas) {
            this.replicas = replicas;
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

        /** @return 新的 {@link TemplateDetail} 实例 */
        public TemplateDetail build() {
            return new TemplateDetail(this);
        }
    }
}
