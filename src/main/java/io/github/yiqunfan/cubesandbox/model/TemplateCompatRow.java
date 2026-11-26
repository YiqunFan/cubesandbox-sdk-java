package io.github.yiqunfan.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * {@link TemplateCompatMatrix} 中单个模板维度的兼容性行记录。
 */
public class TemplateCompatRow {
    private String templateId;
    private String instanceType;
    private String overall;
    private List<TemplateNodeCompat> nodes;

    /**
     * 创建空的 {@link TemplateCompatRow} 实例。
     */
    public TemplateCompatRow() {
    }

    private TemplateCompatRow(Builder builder) {
        this.templateId = builder.templateId;
        this.instanceType = builder.instanceType;
        this.overall = builder.overall;
        this.nodes = builder.nodes != null ? List.copyOf(builder.nodes) : Collections.emptyList();
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 模板 ID */
    public String getTemplateId() {
        return templateId;
    }

    /** @return 实例规格类型 */
    public String getInstanceType() {
        return instanceType;
    }

    /** @return 该模板的总体兼容性状态 */
    public String getOverall() {
        return overall;
    }

    /** @return 该模板在各节点上的兼容性状态不可变列表 */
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

    /** {@link TemplateCompatRow} 的建造器。 */
    public static final class Builder {
        private String templateId;
        private String instanceType;
        private String overall;
        private List<TemplateNodeCompat> nodes;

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
         * @param instanceType 实例类型
         * @return 当前建造器
         */
        public Builder instanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }

        /**
         * @param overall 总体兼容性状态
         * @return 当前建造器
         */
        public Builder overall(String overall) {
            this.overall = overall;
            return this;
        }

        /**
         * @param nodes 节点兼容性列表
         * @return 当前建造器
         */
        public Builder nodes(List<TemplateNodeCompat> nodes) {
            this.nodes = nodes;
            return this;
        }

        /** @return 新的 {@link TemplateCompatRow} 实例 */
        public TemplateCompatRow build() {
            return new TemplateCompatRow(this);
        }
    }
}
