package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * L7 egress rule combining match conditions and an action verdict.
 */
public class EgressRule {
    private String name;
    private EgressRuleMatch match;
    private EgressRuleAction action;

    /**
     * Creates an empty {@link EgressRule}.
     */
    public EgressRule() {
    }

    private EgressRule(Builder builder) {
        this.name = builder.name;
        this.match = builder.match;
        this.action = builder.action;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return human-readable label used for audit logging */
    public String getName() {
        return name;
    }

    /** @return rule match conditions */
    public EgressRuleMatch getMatch() {
        return match;
    }

    /** @return rule action */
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

    /** Builder for {@link EgressRule}. */
    public static final class Builder {
        private String name;
        private EgressRuleMatch match;
        private EgressRuleAction action;

        private Builder() {
        }

        /** @param name rule label @return this builder */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /** @param match match conditions @return this builder */
        public Builder match(EgressRuleMatch match) {
            this.match = match;
            return this;
        }

        /** @param action rule action @return this builder */
        public Builder action(EgressRuleAction action) {
            this.action = action;
            return this;
        }

        /** @return a new {@link EgressRule} */
        public EgressRule build() {
            return new EgressRule(this);
        }
    }
}
