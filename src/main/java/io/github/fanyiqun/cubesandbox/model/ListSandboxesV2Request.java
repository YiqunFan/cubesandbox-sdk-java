package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Query parameters for listing sandboxes via {@code GET /v2/sandboxes}.
 */
public class ListSandboxesV2Request {
    private String metadata;
    private String state;
    private String nextToken;
    private Integer limit;

    /**
     * Creates an empty {@link ListSandboxesV2Request}.
     */
    public ListSandboxesV2Request() {
    }

    private ListSandboxesV2Request(Builder builder) {
        this.metadata = builder.metadata;
        this.state = builder.state;
        this.nextToken = builder.nextToken;
        this.limit = builder.limit;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return metadata query string filter ({@code key=value} pairs joined by {@code &}) */
    public String getMetadata() {
        return metadata;
    }

    /** @return comma-separated sandbox states ({@code running}, {@code paused}, {@code pausing}, {@code unknown}) */
    public String getState() {
        return state;
    }

    /** @return pagination cursor from previous {@code x-next-token} response header */
    public String getNextToken() {
        return nextToken;
    }

    /** @return maximum number of items per page */
    public Integer getLimit() {
        return limit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ListSandboxesV2Request that)) {
            return false;
        }
        return Objects.equals(metadata, that.metadata)
                && Objects.equals(state, that.state)
                && Objects.equals(nextToken, that.nextToken)
                && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(metadata, state, nextToken, limit);
    }

    @Override
    public String toString() {
        return "ListSandboxesV2Request{" +
                "metadata='" + metadata + '\'' +
                ", state='" + state + '\'' +
                ", nextToken='" + nextToken + '\'' +
                ", limit=" + limit +
                '}';
    }

    /** Builder for {@link ListSandboxesV2Request}. */
    public static final class Builder {
        private String metadata;
        private String state;
        private String nextToken;
        private Integer limit;

        private Builder() {
        }

        /** @param metadata metadata filter string @return this builder */
        public Builder metadata(String metadata) {
            this.metadata = metadata;
            return this;
        }

        /** @param state comma-separated state filter @return this builder */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /** @param nextToken continuation token @return this builder */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /** @param limit page size limit @return this builder */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /** @return a new {@link ListSandboxesV2Request} */
        public ListSandboxesV2Request build() {
            return new ListSandboxesV2Request(this);
        }
    }
}
