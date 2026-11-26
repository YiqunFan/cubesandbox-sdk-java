package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Query parameters for fetching structured v2 sandbox logs via {@code GET /v2/sandboxes/{sandboxId}/logs}.
 */
public class GetSandboxLogsV2Request {
    private Long cursor;
    private Integer limit;
    private String direction;

    /**
     * Creates an empty {@link GetSandboxLogsV2Request}.
     */
    public GetSandboxLogsV2Request() {
    }

    private GetSandboxLogsV2Request(Builder builder) {
        this.cursor = builder.cursor;
        this.limit = builder.limit;
        this.direction = builder.direction;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return pagination cursor */
    public Long getCursor() {
        return cursor;
    }

    /** @return max log entries */
    public Integer getLimit() {
        return limit;
    }

    /** @return traversal direction */
    public String getDirection() {
        return direction;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GetSandboxLogsV2Request that)) {
            return false;
        }
        return Objects.equals(cursor, that.cursor)
                && Objects.equals(limit, that.limit)
                && Objects.equals(direction, that.direction);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cursor, limit, direction);
    }

    @Override
    public String toString() {
        return "GetSandboxLogsV2Request{cursor=" + cursor + ", limit=" + limit + ", direction='" + direction + "'}";
    }

    /** Builder for {@link GetSandboxLogsV2Request}. */
    public static final class Builder {
        private Long cursor;
        private Integer limit;
        private String direction;

        private Builder() {
        }

        /** @param cursor pagination cursor @return this builder */
        public Builder cursor(Long cursor) {
            this.cursor = cursor;
            return this;
        }

        /** @param limit max log entries @return this builder */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /** @param direction traversal direction @return this builder */
        public Builder direction(String direction) {
            this.direction = direction;
            return this;
        }

        /** @return a new {@link GetSandboxLogsV2Request} */
        public GetSandboxLogsV2Request build() {
            return new GetSandboxLogsV2Request(this);
        }
    }
}
