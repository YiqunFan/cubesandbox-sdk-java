package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Per-template compatibility row inside {@link TemplateCompatMatrix}.
 */
public class TemplateCompatRow {
    private String templateId;
    private String instanceType;
    private String overall;
    private List<TemplateNodeCompat> nodes;

    /**
     * Creates an empty {@link TemplateCompatRow}.
     */
    public TemplateCompatRow() {
    }

    private TemplateCompatRow(Builder builder) {
        this.templateId = builder.templateId;
        this.instanceType = builder.instanceType;
        this.overall = builder.overall;
        this.nodes = builder.nodes != null ? List.copyOf(builder.nodes) : Collections.emptyList();
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return template identifier */
    public String getTemplateId() {
        return templateId;
    }

    /** @return instance type */
    public String getInstanceType() {
        return instanceType;
    }

    /** @return overall compatibility status */
    public String getOverall() {
        return overall;
    }

    /** @return unmodifiable list of per-node compatibility statuses */
    public List<TemplateNodeCompat> getNodes() {
        return nodes == null ? Collections.emptyList() : Collections.unmodifiableList(nodes);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TemplateCompatRow that)) {
            return false;
        }
        return Objects.equals(templateId, that.templateId)
                && Objects.equals(instanceType, that.instanceType)
                && Objects.equals(overall, that.overall)
                && Objects.equals(nodes, that.nodes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(templateId, instanceType, overall, nodes);
    }

    @Override
    public String toString() {
        return "TemplateCompatRow{" +
                "templateId='" + templateId + '\'' +
                ", instanceType='" + instanceType + '\'' +
                ", overall='" + overall + '\'' +
                ", nodes=" + nodes +
                '}';
    }

    /** Builder for {@link TemplateCompatRow}. */
    public static final class Builder {
        private String templateId;
        private String instanceType;
        private String overall;
        private List<TemplateNodeCompat> nodes;

        private Builder() {
        }

        /** @param templateId template ID @return this builder */
        public Builder templateId(String templateId) {
            this.templateId = templateId;
            return this;
        }

        /** @param instanceType instance type @return this builder */
        public Builder instanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }

        /** @param overall overall status @return this builder */
        public Builder overall(String overall) {
            this.overall = overall;
            return this;
        }

        /** @param nodes node compatibility items @return this builder */
        public Builder nodes(List<TemplateNodeCompat> nodes) {
            this.nodes = nodes;
            return this;
        }

        /** @return a new {@link TemplateCompatRow} */
        public TemplateCompatRow build() {
            return new TemplateCompatRow(this);
        }
    }
}
