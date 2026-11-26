package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Paginated v2 sandbox listing result containing items and an optional {@code x-next-token} cursor.
 */
public class SandboxPage {
    private List<ListedSandbox> sandboxes;
    private String nextToken;

    /**
     * Creates an empty {@link SandboxPage}.
     */
    public SandboxPage() {
    }

    private SandboxPage(Builder builder) {
        this.sandboxes = builder.sandboxes != null ? List.copyOf(builder.sandboxes) : Collections.emptyList();
        this.nextToken = builder.nextToken;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return unmodifiable list of sandboxes on this page */
    public List<ListedSandbox> getSandboxes() {
        return sandboxes == null ? Collections.emptyList() : Collections.unmodifiableList(sandboxes);
    }

    /** @return continuation cursor from {@code x-next-token}, or {@code null} on the last page */
    public String getNextToken() {
        return nextToken;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SandboxPage that)) {
            return false;
        }
        return Objects.equals(sandboxes, that.sandboxes) && Objects.equals(nextToken, that.nextToken);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sandboxes, nextToken);
    }

    @Override
    public String toString() {
        return "SandboxPage{sandboxes=" + sandboxes + ", nextToken='" + nextToken + "'}";
    }

    /** Builder for {@link SandboxPage}. */
    public static final class Builder {
        private List<ListedSandbox> sandboxes;
        private String nextToken;

        private Builder() {
        }

        /** @param sandboxes page items @return this builder */
        public Builder sandboxes(List<ListedSandbox> sandboxes) {
            this.sandboxes = sandboxes;
            return this;
        }

        /** @param nextToken continuation cursor @return this builder */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /** @return a new {@link SandboxPage} */
        public SandboxPage build() {
            return new SandboxPage(this);
        }
    }
}
