package io.github.yiqunfan.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * 七层出站规则 {@link EgressRule} 的裁决与附加动作（审计、凭据注入）。
 */
public class EgressRuleAction {
    private Boolean allow;
    private String audit;
    private List<EgressRuleInject> inject;

    /**
     * 创建空的 {@link EgressRuleAction} 实例。
     */
    public EgressRuleAction() {
    }

    private EgressRuleAction(Builder builder) {
        this.allow = builder.allow;
        this.audit = builder.audit;
        this.inject = builder.inject != null ? List.copyOf(builder.inject) : null;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 是否放行匹配的出站流量 */
    public Boolean getAllow() {
        return allow;
    }

    /** @return 审计日志级别（{@code "full"}、{@code "metadata"} 或 {@code "none"}） */
    public String getAudit() {
        return audit;
    }

    /** @return 出站请求头凭据注入规则不可变列表，未设置时返回 {@code null} */
    public List<EgressRuleInject> getInject() {
        return inject == null ? null : Collections.unmodifiableList(inject);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EgressRuleAction that)) {
            return false;
        }
        return Objects.equals(allow, that.allow)
                && Objects.equals(audit, that.audit)
                && Objects.equals(inject, that.inject);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allow, audit, inject);
    }

    @Override
    public String toString() {
        return "EgressRuleAction{" +
                "allow=" + allow +
                ", audit='" + audit + '\'' +
                ", inject=" + inject +
                '}';
    }

    /** {@link EgressRuleAction} 的建造器。 */
    public static final class Builder {
        private Boolean allow;
        private String audit;
        private List<EgressRuleInject> inject;

        private Builder() {
        }

        /**
         * @param allow 是否允许通过
         * @return 当前建造器
         */
        public Builder allow(Boolean allow) {
            this.allow = allow;
            return this;
        }

        /**
         * @param audit 审计日志级别
         * @return 当前建造器
         */
        public Builder audit(String audit) {
            this.audit = audit;
            return this;
        }

        /**
         * @param inject 凭据注入规则列表
         * @return 当前建造器
         */
        public Builder inject(List<EgressRuleInject> inject) {
            this.inject = inject;
            return this;
        }

        /** @return 新的 {@link EgressRuleAction} 实例 */
        public EgressRuleAction build() {
            return new EgressRuleAction(this);
        }
    }
}
