package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * {@code POST /templates/compat/{templateId}/adopt-baseline} 采纳基线操作响应。
 */
public class TemplateCompatAdoptResponse {
    private Integer updated;

    /**
     * 创建空的 {@link TemplateCompatAdoptResponse} 实例。
     */
    public TemplateCompatAdoptResponse() {
    }

    private TemplateCompatAdoptResponse(Builder builder) {
        this.updated = builder.updated;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 被更新并采纳为当前基线的 {@code UNKNOWN} 状态副本数量 */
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

    /** {@link TemplateCompatAdoptResponse} 的建造器。 */
    public static final class Builder {
        private Integer updated;

        private Builder() {
        }

        /**
         * @param updated 更新的副本数量
         * @return 当前建造器
         */
        public Builder updated(Integer updated) {
            this.updated = updated;
            return this;
        }

        /** @return 新的 {@link TemplateCompatAdoptResponse} 实例 */
        public TemplateCompatAdoptResponse build() {
            return new TemplateCompatAdoptResponse(this);
        }
    }
}
