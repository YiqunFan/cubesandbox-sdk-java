package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * E2B-compatible per-host network rule entry.
 */
public class NetworkHostRule {
    private NetworkTransform transform;

    /**
     * Creates an empty {@link NetworkHostRule}.
     */
    public NetworkHostRule() {
    }

    private NetworkHostRule(Builder builder) {
        this.transform = builder.transform;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return header rewrite transform */
    public NetworkTransform getTransform() {
        return transform;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NetworkHostRule that)) {
            return false;
        }
        return Objects.equals(transform, that.transform);
    }

    @Override
    public int hashCode() {
        return Objects.hash(transform);
    }

    @Override
    public String toString() {
        return "NetworkHostRule{transform=" + transform + '}';
    }

    /** Builder for {@link NetworkHostRule}. */
    public static final class Builder {
        private NetworkTransform transform;

        private Builder() {
        }

        /** @param transform header transform @return this builder */
        public Builder transform(NetworkTransform transform) {
            this.transform = transform;
            return this;
        }

        /** @return a new {@link NetworkHostRule} */
        public NetworkHostRule build() {
            return new NetworkHostRule(this);
        }
    }
}
