package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * {@code GET /templates/compat} 返回的全节点模板兼容性矩阵响应。
 */
public class TemplateCompatMatrix {
    private TemplateCompatSummary summary;
    private List<TemplateCompatRow> templates;

    /**
     * 创建空的 {@link TemplateCompatMatrix} 实例。
     */
    public TemplateCompatMatrix() {
    }

    private TemplateCompatMatrix(Builder builder) {
        this.summary = builder.summary;
        this.templates = builder.templates != null ? List.copyOf(builder.templates) : Collections.emptyList();
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 兼容性汇总指标 */
    public TemplateCompatSummary getSummary() {
        return summary;
    }

    /** @return 按模板分组的兼容性行不可变列表 */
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

    /** {@link TemplateCompatMatrix} 的建造器。 */
    public static final class Builder {
        private TemplateCompatSummary summary;
        private List<TemplateCompatRow> templates;

        private Builder() {
        }

        /**
         * @param summary 汇总指标
         * @return 当前建造器
         */
        public Builder summary(TemplateCompatSummary summary) {
            this.summary = summary;
            return this;
        }

        /**
         * @param templates 模板兼容性行列表
         * @return 当前建造器
         */
        public Builder templates(List<TemplateCompatRow> templates) {
            this.templates = templates;
            return this;
        }

        /** @return 新的 {@link TemplateCompatMatrix} 实例 */
        public TemplateCompatMatrix build() {
            return new TemplateCompatMatrix(this);
        }
    }
}
