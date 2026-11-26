package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Template compatibility matrix returned by {@code GET /templates/compat}.
 */
public class TemplateCompatMatrix {
    private TemplateCompatSummary summary;
    private List<TemplateCompatRow> templates;

    /**
     * Creates an empty {@link TemplateCompatMatrix}.
     */
    public TemplateCompatMatrix() {
    }

    private TemplateCompatMatrix(Builder builder) {
        this.summary = builder.summary;
        this.templates = builder.templates != null ? List.copyOf(builder.templates) : Collections.emptyList();
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return summary metrics */
    public TemplateCompatSummary getSummary() {
        return summary;
    }

    /** @return unmodifiable list of per-template compatibility rows */
    public List<TemplateCompatRow> getTemplates() {
        return templates == null ? Collections.emptyList() : Collections.unmodifiableList(templates);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TemplateCompatMatrix that)) {
            return false;
        }
        return Objects.equals(summary, that.summary) && Objects.equals(templates, that.templates);
    }

    @Override
    public int hashCode() {
        return Objects.hash(summary, templates);
    }

    @Override
    public String toString() {
        return "TemplateCompatMatrix{summary=" + summary + ", templates=" + templates + '}';
    }

    /** Builder for {@link TemplateCompatMatrix}. */
    public static final class Builder {
        private TemplateCompatSummary summary;
        private List<TemplateCompatRow> templates;

        private Builder() {
        }

        /** @param summary compatibility summary @return this builder */
        public Builder summary(TemplateCompatSummary summary) {
            this.summary = summary;
            return this;
        }

        /** @param templates template compatibility rows @return this builder */
        public Builder templates(List<TemplateCompatRow> templates) {
            this.templates = templates;
            return this;
        }

        /** @return a new {@link TemplateCompatMatrix} */
        public TemplateCompatMatrix build() {
            return new TemplateCompatMatrix(this);
        }
    }
}
