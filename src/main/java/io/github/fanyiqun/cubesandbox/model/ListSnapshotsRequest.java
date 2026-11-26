package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Query parameters for listing snapshots via {@code GET /snapshots}.
 */
public class ListSnapshotsRequest {
    private String sandboxId;
    private Integer limit;
    private String nextToken;
    private String name;
    private String backend;

    /**
     * Creates an empty {@link ListSnapshotsRequest}.
     */
    public ListSnapshotsRequest() {
    }

    private ListSnapshotsRequest(Builder builder) {
        this.sandboxId = builder.sandboxId;
        this.limit = builder.limit;
        this.nextToken = builder.nextToken;
        this.name = builder.name;
        this.backend = builder.backend;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return originating sandbox ID filter */
    public String getSandboxId() {
        return sandboxId;
    }

    /** @return maximum items per page */
    public Integer getLimit() {
        return limit;
    }

    /** @return pagination cursor */
    public String getNextToken() {
        return nextToken;
    }

    /** @return snapshot name or ID filter */
    public String getName() {
        return name;
    }

    /** @return CoW backend filter ({@code "xfs"} | {@code "s3"}) */
    public String getBackend() {
        return backend;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ListSnapshotsRequest that)) {
            return false;
        }
        return Objects.equals(sandboxId, that.sandboxId)
                && Objects.equals(limit, that.limit)
                && Objects.equals(nextToken, that.nextToken)
                && Objects.equals(name, that.name)
                && Objects.equals(backend, that.backend);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sandboxId, limit, nextToken, name, backend);
    }

    @Override
    public String toString() {
        return "ListSnapshotsRequest{" +
                "sandboxId='" + sandboxId + '\'' +
                ", limit=" + limit +
                ", nextToken='" + nextToken + '\'' +
                ", name='" + name + '\'' +
                ", backend='" + backend + '\'' +
                '}';
    }

    /** Builder for {@link ListSnapshotsRequest}. */
    public static final class Builder {
        private String sandboxId;
        private Integer limit;
        private String nextToken;
        private String name;
        private String backend;

        private Builder() {
        }

        /** @param sandboxId filter by originating sandbox ID @return this builder */
        public Builder sandboxId(String sandboxId) {
            this.sandboxId = sandboxId;
            return this;
        }

        /** @param limit max items per page @return this builder */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /** @param nextToken pagination cursor @return this builder */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /** @param name filter by snapshot name or ID @return this builder */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /** @param backend filter by CoW backend @return this builder */
        public Builder backend(String backend) {
            this.backend = backend;
            return this;
        }

        /** @return a new {@link ListSnapshotsRequest} */
        public ListSnapshotsRequest build() {
            return new ListSnapshotsRequest(this);
        }
    }
}
