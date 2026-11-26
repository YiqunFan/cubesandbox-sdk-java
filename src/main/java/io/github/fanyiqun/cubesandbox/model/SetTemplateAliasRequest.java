package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * {@code PUT /templates/{templateId}/alias} 设置、修改或清空模板别名的请求体。
 */
public class SetTemplateAliasRequest {
    private String alias;

    /**
     * 创建空的 {@link SetTemplateAliasRequest} 实例。
     */
    public SetTemplateAliasRequest() {
    }

    private SetTemplateAliasRequest(Builder builder) {
        this.alias = builder.alias;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 模板别名；为 {@code null} 或空字符串时表示清空当前别名 */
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

    /** {@link SetTemplateAliasRequest} 的建造器。 */
    public static final class Builder {
        private String alias;

        private Builder() {
        }

        /**
         * @param alias 新别名；传入 {@code null} 或空字符串表示清空
         * @return 当前建造器
         */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /**
         * 显式将别名置为 {@code null} 以触发清空当前别名的操作。
         *
         * @return 当前建造器
         */
        public Builder clearAlias() {
            this.alias = null;
            return this;
        }

        /** @return 新的 {@link SetTemplateAliasRequest} 实例 */
        public SetTemplateAliasRequest build() {
            return new SetTemplateAliasRequest(this);
        }
    }
}
