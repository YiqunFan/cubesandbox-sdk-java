package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * {@code GET /templates/aliases/{alias}} 按别名查询模板的响应。
 */
public class TemplateAliasLookupResponse {
    private String templateId;
    private Boolean isPublic;

    /**
     * 创建空的 {@link TemplateAliasLookupResponse} 实例。
     */
    public TemplateAliasLookupResponse() {
    }

    private TemplateAliasLookupResponse(Builder builder) {
        this.templateId = builder.templateId;
        this.isPublic = builder.isPublic;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 解析出的模板 ID */
    public String getTemplateId() {
        return templateId;
    }

    /** @return 该模板是否为公开模板 */
    public Boolean getPublic() {
        return isPublic;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TemplateAliasLookupResponse that)) {
            return false;
        }
        return Objects.equals(templateId, that.templateId) && Objects.equals(isPublic, that.isPublic);
    }

    @Override
    public int hashCode() {
        return Objects.hash(templateId, isPublic);
    }

    @Override
    public String toString() {
        return "TemplateAliasLookupResponse{templateId='" + templateId + "', isPublic=" + isPublic + '}';
    }

    /** {@link TemplateAliasLookupResponse} 的建造器。 */
    public static final class Builder {
        private String templateId;
        private Boolean isPublic;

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

        /** @return 新的 {@link TemplateAliasLookupResponse} 实例 */
        public TemplateAliasLookupResponse build() {
            return new TemplateAliasLookupResponse(this);
        }
    }
}
