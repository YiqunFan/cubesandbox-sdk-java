package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * One element of a {@code fork} response: either {@link #getSandbox()} or {@link #getError()} is present.
 */
public class ForkResult {
    private Sandbox sandbox;
    private ForkError error;

    /**
     * Creates an empty {@link ForkResult}.
     */
    public ForkResult() {
    }

    private ForkResult(Builder builder) {
        this.sandbox = builder.sandbox;
        this.error = builder.error;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return forked sandbox info if this fork succeeded, otherwise {@code null} */
    public Sandbox getSandbox() {
        return sandbox;
    }

    /** @return per-fork error if this fork failed, otherwise {@code null} */
    public ForkError getError() {
        return error;
    }

    /** @return {@code true} if {@link #getSandbox()} is non-null and {@link #getError()} is {@code null} */
    public boolean isSuccess() {
        return sandbox != null && error == null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ForkResult that)) {
            return false;
        }
        return Objects.equals(sandbox, that.sandbox) && Objects.equals(error, that.error);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sandbox, error);
    }

    @Override
    public String toString() {
        return "ForkResult{sandbox=" + sandbox + ", error=" + error + '}';
    }

    /** Builder for {@link ForkResult}. */
    public static final class Builder {
        private Sandbox sandbox;
        private ForkError error;

        private Builder() {
        }

        /** @param sandbox forked sandbox @return this builder */
        public Builder sandbox(Sandbox sandbox) {
            this.sandbox = sandbox;
            return this;
        }

        /** @param error fork error @return this builder */
        public Builder error(ForkError error) {
            this.error = error;
            return this;
        }

        /** @return a new {@link ForkResult} */
        public ForkResult build() {
            return new ForkResult(this);
        }
    }
}
