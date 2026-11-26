package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Request body for setting, updating, or clearing a template alias via {@code PUT /templates/{templateId}/alias}.
 */
public class SetTemplateAliasRequest {
    private String alias;

    /**
     * Creates an empty {@link SetTemplateAliasRequest}.
     */
    public SetTemplateAliasRequest() {
    }

    private SetTemplateAliasRequest(Builder builder) {
        this.alias = builder.alias;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return template alias ({@code null} or empty string clears the current alias) */
    public String getAlias() {
        return alias;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SetTemplateAliasRequest that)) {
            return false;
        }
        return Objects.equals(alias, that.alias);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alias);
    }

    @Override
    public String toString() {
        return "SetTemplateAliasRequest{alias='" + alias + "'}";
    }

    /** Builder for {@link SetTemplateAliasRequest}. */
    public static final class Builder {
        private String alias;

        private Builder() {
        }

        /** @param alias new alias, or {@code null}/empty to clear @return this builder */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /** Clears the alias by setting it to {@code null}. @return this builder */
        public Builder clearAlias() {
            this.alias = null;
            return this;
        }

        /** @return a new {@link SetTemplateAliasRequest} */
        public SetTemplateAliasRequest build() {
            return new SetTemplateAliasRequest(this);
        }
    }
}
