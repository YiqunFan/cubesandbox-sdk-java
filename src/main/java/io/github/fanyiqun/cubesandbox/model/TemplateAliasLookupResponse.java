package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Response returned by {@code GET /templates/aliases/{alias}}.
 */
public class TemplateAliasLookupResponse {
    private String templateId;
    private Boolean isPublic;

    /**
     * Creates an empty {@link TemplateAliasLookupResponse}.
     */
    public TemplateAliasLookupResponse() {
    }

    private TemplateAliasLookupResponse(Builder builder) {
        this.templateId = builder.templateId;
        this.isPublic = builder.isPublic;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return resolved template identifier */
    public String getTemplateId() {
        return templateId;
    }

    /** @return whether the template is public */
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

    /** Builder for {@link TemplateAliasLookupResponse}. */
    public static final class Builder {
        private String templateId;
        private Boolean isPublic;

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

        /** @return a new {@link TemplateAliasLookupResponse} */
        public TemplateAliasLookupResponse build() {
            return new TemplateAliasLookupResponse(this);
        }
    }
}
