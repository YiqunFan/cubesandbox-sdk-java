package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Query parameters for fetching legacy sandbox logs via {@code GET /sandboxes/{sandboxId}/logs}.
 */
public class GetSandboxLogsRequest {
    private Long start;
    private Integer limit;

    /**
     * Creates an empty {@link GetSandboxLogsRequest}.
     */
    public GetSandboxLogsRequest() {
    }

    private GetSandboxLogsRequest(Builder builder) {
        this.start = builder.start;
        this.limit = builder.limit;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return start timestamp/offset */
    public Long getStart() {
        return start;
    }

    /** @return max log lines */
    public Integer getLimit() {
        return limit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GetSandboxLogsRequest that)) {
            return false;
        }
        return Objects.equals(start, that.start) && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, limit);
    }

    @Override
    public String toString() {
        return "GetSandboxLogsRequest{start=" + start + ", limit=" + limit + '}';
    }

    /** Builder for {@link GetSandboxLogsRequest}. */
    public static final class Builder {
        private Long start;
        private Integer limit;

        private Builder() {
        }

        /** @param start start offset @return this builder */
        public Builder start(Long start) {
            this.start = start;
            return this;
        }

        /** @param limit max items @return this builder */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /** @return a new {@link GetSandboxLogsRequest} */
        public GetSandboxLogsRequest build() {
            return new GetSandboxLogsRequest(this);
        }
    }
}
