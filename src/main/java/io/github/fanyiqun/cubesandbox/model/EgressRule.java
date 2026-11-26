package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * CubeSandbox 标准七层（L7）出站网络控制规则，组合匹配条件与裁决动作。
 */
public class EgressRule {
    private String name;
    private EgressRuleMatch match;
    private EgressRuleAction action;

    /**
     * 创建空的 {@link EgressRule} 实例。
     */
    public EgressRule() {
    }

    private EgressRule(Builder builder) {
        this.name = builder.name;
        this.match = builder.match;
        this.action = builder.action;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 便于审计日志追踪的规则名称标签 */
    public String getName() {
        return name;
    }

    /** @return 规则匹配条件 */
    public EgressRuleMatch getMatch() {
        return match;
    }

    /** @return 命中规则后执行的动作 */
    public EgressRuleAction getAction() {
        return action;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EgressRule that)) {
            return false;
        }
        return Objects.equals(name, that.name)
                && Objects.equals(match, that.match)
                && Objects.equals(action, that.action);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, match, action);
    }

    @Override
    public String toString() {
        return "EgressRule{" +
                "name='" + name + '\'' +
                ", match=" + match +
                ", action=" + action +
                '}';
    }

    /** {@link EgressRule} 的建造器。 */
    public static final class Builder {
        private String name;
        private EgressRuleMatch match;
        private EgressRuleAction action;

        private Builder() {
        }

        /**
         * @param name 规则标签名称
         * @return 当前建造器
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * @param match 匹配条件
         * @return 当前建造器
         */
        public Builder match(EgressRuleMatch match) {
            this.match = match;
            return this;
        }

        /**
         * @param action 规则动作
         * @return 当前建造器
         */
        public Builder action(EgressRuleAction action) {
            this.action = action;
            return this;
        }

        /** @return 新的 {@link EgressRule} 实例 */
        public EgressRule build() {
            return new EgressRule(this);
        }
    }
}
