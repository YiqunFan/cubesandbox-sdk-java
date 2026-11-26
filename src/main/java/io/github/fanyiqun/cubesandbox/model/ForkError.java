package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Per-fork failure details inside a {@link ForkResult}.
 */
public class ForkError {
    private Integer code;
    private String message;

    /**
     * Creates an empty {@link ForkError}.
     */
    public ForkError() {
    }

    private ForkError(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return CubeMaster business return code */
    public Integer getCode() {
        return code;
    }

    /** @return error description */
    public String getMessage() {
        return message;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ForkError that)) {
            return false;
        }
        return Objects.equals(code, that.code) && Objects.equals(message, that.message);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, message);
    }

    @Override
    public String toString() {
        return "ForkError{code=" + code + ", message='" + message + "'}";
    }

    /** Builder for {@link ForkError}. */
    public static final class Builder {
        private Integer code;
        private String message;

        private Builder() {
        }

        /** @param code business error code @return this builder */
        public Builder code(Integer code) {
            this.code = code;
            return this;
        }

        /** @param message error message @return this builder */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /** @return a new {@link ForkError} */
        public ForkError build() {
            return new ForkError(this);
        }
    }
}
