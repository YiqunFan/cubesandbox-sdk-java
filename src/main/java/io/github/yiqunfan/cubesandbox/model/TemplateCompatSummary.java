package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * 模板兼容性矩阵中的全局汇总统计指标。
 */
public class TemplateCompatSummary {
    private Integer affectedNodes;
    private Integer missingReplicas;
    private Integer staleReplicas;
    private Integer staleTemplates;
    private Integer unknownReplicas;

    /**
     * 创建空的 {@link TemplateCompatSummary} 实例。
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

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 受兼容性问题影响的节点数量 */
    public Integer getAffectedNodes() {
        return affectedNodes;
    }

    /** @return 缺失副本数量 */
    public Integer getMissingReplicas() {
        return missingReplicas;
    }

    /** @return 过期（版本不兼容）副本数量 */
    public Integer getStaleReplicas() {
        return staleReplicas;
    }

    /** @return 存在过期副本的模板数量 */
    public Integer getStaleTemplates() {
        return staleTemplates;
    }

    /** @return 状态未知的副本数量 */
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

    /** {@link TemplateCompatSummary} 的建造器。 */
    public static final class Builder {
        private Integer affectedNodes;
        private Integer missingReplicas;
        private Integer staleReplicas;
        private Integer staleTemplates;
        private Integer unknownReplicas;

        private Builder() {
        }

        /**
         * @param affectedNodes 受影响节点数
         * @return 当前建造器
         */
        public Builder affectedNodes(Integer affectedNodes) {
            this.affectedNodes = affectedNodes;
            return this;
        }

        /**
         * @param missingReplicas 缺失副本数
         * @return 当前建造器
         */
        public Builder missingReplicas(Integer missingReplicas) {
            this.missingReplicas = missingReplicas;
            return this;
        }

        /**
         * @param staleReplicas 过期副本数
         * @return 当前建造器
         */
        public Builder staleReplicas(Integer staleReplicas) {
            this.staleReplicas = staleReplicas;
            return this;
        }

        /**
         * @param staleTemplates 过期模板数
         * @return 当前建造器
         */
        public Builder staleTemplates(Integer staleTemplates) {
            this.staleTemplates = staleTemplates;
            return this;
        }

        /**
         * @param unknownReplicas 未知副本数
         * @return 当前建造器
         */
        public Builder unknownReplicas(Integer unknownReplicas) {
            this.unknownReplicas = unknownReplicas;
            return this;
        }

        /** @return 新的 {@link TemplateCompatSummary} 实例 */
        public TemplateCompatSummary build() {
            return new TemplateCompatSummary(this);
        }
    }
}
