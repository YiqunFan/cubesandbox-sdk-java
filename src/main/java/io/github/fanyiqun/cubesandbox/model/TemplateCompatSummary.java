package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Summary metrics of the template compatibility matrix.
 */
public class TemplateCompatSummary {
    private Integer affectedNodes;
    private Integer missingReplicas;
    private Integer staleReplicas;
    private Integer staleTemplates;
    private Integer unknownReplicas;

    /**
     * Creates an empty {@link TemplateCompatSummary}.
     */
    public TemplateCompatSummary() {
    }

    private TemplateCompatSummary(Builder builder) {
        this.affectedNodes = builder.affectedNodes;
        this.missingReplicas = builder.missingReplicas;
        this.staleReplicas = builder.staleReplicas;
        this.staleTemplates = builder.staleTemplates;
        this.unknownReplicas = builder.unknownReplicas;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return number of affected nodes */
    public Integer getAffectedNodes() {
        return affectedNodes;
    }

    /** @return number of missing replicas */
    public Integer getMissingReplicas() {
        return missingReplicas;
    }

    /** @return number of stale replicas */
    public Integer getStaleReplicas() {
        return staleReplicas;
    }

    /** @return number of stale templates */
    public Integer getStaleTemplates() {
        return staleTemplates;
    }

    /** @return number of unknown replicas */
    public Integer getUnknownReplicas() {
        return unknownReplicas;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TemplateCompatSummary that)) {
            return false;
        }
        return Objects.equals(affectedNodes, that.affectedNodes)
                && Objects.equals(missingReplicas, that.missingReplicas)
                && Objects.equals(staleReplicas, that.staleReplicas)
                && Objects.equals(staleTemplates, that.staleTemplates)
                && Objects.equals(unknownReplicas, that.unknownReplicas);
    }

    @Override
    public int hashCode() {
        return Objects.hash(affectedNodes, missingReplicas, staleReplicas, staleTemplates, unknownReplicas);
    }

    @Override
    public String toString() {
        return "TemplateCompatSummary{" +
                "affectedNodes=" + affectedNodes +
                ", missingReplicas=" + missingReplicas +
                ", staleReplicas=" + staleReplicas +
                ", staleTemplates=" + staleTemplates +
                ", unknownReplicas=" + unknownReplicas +
                '}';
    }

    /** Builder for {@link TemplateCompatSummary}. */
    public static final class Builder {
        private Integer affectedNodes;
        private Integer missingReplicas;
        private Integer staleReplicas;
        private Integer staleTemplates;
        private Integer unknownReplicas;

        private Builder() {
        }

        /** @param affectedNodes affected node count @return this builder */
        public Builder affectedNodes(Integer affectedNodes) {
            this.affectedNodes = affectedNodes;
            return this;
        }

        /** @param missingReplicas missing replica count @return this builder */
        public Builder missingReplicas(Integer missingReplicas) {
            this.missingReplicas = missingReplicas;
            return this;
        }

        /** @param staleReplicas stale replica count @return this builder */
        public Builder staleReplicas(Integer staleReplicas) {
            this.staleReplicas = staleReplicas;
            return this;
        }

        /** @param staleTemplates stale template count @return this builder */
        public Builder staleTemplates(Integer staleTemplates) {
            this.staleTemplates = staleTemplates;
            return this;
        }

        /** @param unknownReplicas unknown replica count @return this builder */
        public Builder unknownReplicas(Integer unknownReplicas) {
            this.unknownReplicas = unknownReplicas;
            return this;
        }

        /** @return a new {@link TemplateCompatSummary} */
        public TemplateCompatSummary build() {
            return new TemplateCompatSummary(this);
        }
    }
}
