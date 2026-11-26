package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Response returned by {@code POST /templates/compat/{templateId}/adopt-baseline}.
 */
public class TemplateCompatAdoptResponse {
    private Integer updated;

    /**
     * Creates an empty {@link TemplateCompatAdoptResponse}.
     */
    public TemplateCompatAdoptResponse() {
    }

    private TemplateCompatAdoptResponse(Builder builder) {
        this.updated = builder.updated;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return number of UNKNOWN replicas adopted to the current baseline */
    public Integer getUpdated() {
        return updated;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TemplateCompatAdoptResponse that)) {
            return false;
        }
        return Objects.equals(updated, that.updated);
    }

    @Override
    public int hashCode() {
        return Objects.hash(updated);
    }

    @Override
    public String toString() {
        return "TemplateCompatAdoptResponse{updated=" + updated + '}';
    }

    /** Builder for {@link TemplateCompatAdoptResponse}. */
    public static final class Builder {
        private Integer updated;

        private Builder() {
        }

        /** @param updated updated replica count @return this builder */
        public Builder updated(Integer updated) {
            this.updated = updated;
            return this;
        }

        /** @return a new {@link TemplateCompatAdoptResponse} */
        public TemplateCompatAdoptResponse build() {
            return new TemplateCompatAdoptResponse(this);
        }
    }
}
