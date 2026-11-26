package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Verdict and optional audit/credential-injection actions for an {@link EgressRule}.
 */
public class EgressRuleAction {
    private Boolean allow;
    private String audit;
    private List<EgressRuleInject> inject;

    /**
     * Creates an empty {@link EgressRuleAction}.
     */
    public EgressRuleAction() {
    }

    private EgressRuleAction(Builder builder) {
        this.allow = builder.allow;
        this.audit = builder.audit;
        this.inject = builder.inject != null ? List.copyOf(builder.inject) : null;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return whether matching traffic is allowed */
    public Boolean getAllow() {
        return allow;
    }

    /** @return audit level ({@code "full"}, {@code "metadata"}, or {@code "none"}) */
    public String getAudit() {
        return audit;
    }

    /** @return unmodifiable list of credential injections, or {@code null} */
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

    /** Builder for {@link EgressRuleAction}. */
    public static final class Builder {
        private Boolean allow;
        private String audit;
        private List<EgressRuleInject> inject;

        private Builder() {
        }

        /** @param allow allow or deny flag @return this builder */
        public Builder allow(Boolean allow) {
            this.allow = allow;
            return this;
        }

        /** @param audit audit level @return this builder */
        public Builder audit(String audit) {
            this.audit = audit;
            return this;
        }

        /** @param inject credential injections @return this builder */
        public Builder inject(List<EgressRuleInject> inject) {
            this.inject = inject;
            return this;
        }

        /** @return a new {@link EgressRuleAction} */
        public EgressRuleAction build() {
            return new EgressRuleAction(this);
        }
    }
}
