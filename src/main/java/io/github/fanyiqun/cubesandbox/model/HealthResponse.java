package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Health check response returned by {@code GET /health}.
 */
public class HealthResponse {
    private String status;

    /**
     * Creates an empty {@link HealthResponse}.
     */
    public HealthResponse() {
    }

    private HealthResponse(Builder builder) {
        this.status = builder.status;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return service health status string */
    public String getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HealthResponse that)) {
            return false;
        }
        return Objects.equals(status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status);
    }

    @Override
    public String toString() {
        return "HealthResponse{status='" + status + '\'' + '}';
    }

    /** Builder for {@link HealthResponse}. */
    public static final class Builder {
        private String status;

        private Builder() {
        }

        /** @param status health status @return this builder */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /** @return a new {@link HealthResponse} */
        public HealthResponse build() {
            return new HealthResponse(this);
        }
    }
}
