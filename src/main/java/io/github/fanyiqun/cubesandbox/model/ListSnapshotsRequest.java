package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * {@code GET /snapshots} 分页查询快照列表的请求参数。
 */
public class ListSnapshotsRequest {
    private String sandboxId;
    private Integer limit;
    private String nextToken;
    private String name;
    private String backend;

    /**
     * 创建空的 {@link ListSnapshotsRequest} 实例。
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

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 按源沙箱 ID 过滤 */
    public String getSandboxId() {
        return sandboxId;
    }

    /** @return 单页最大返回条数 */
    public Integer getLimit() {
        return limit;
    }

    /** @return 分页游标（来自上一页响应头 {@code x-next-token}） */
    public String getNextToken() {
        return nextToken;
    }

    /** @return 按快照名称或 ID 过滤 */
    public String getName() {
        return name;
    }

    /** @return 按 CoW 后端过滤（{@code "xfs"} | {@code "s3"}） */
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

    /** {@link ListSnapshotsRequest} 的建造器。 */
    public static final class Builder {
        private String sandboxId;
        private Integer limit;
        private String nextToken;
        private String name;
        private String backend;

        private Builder() {
        }

        /**
         * @param sandboxId 按源沙箱 ID 过滤
         * @return 当前建造器
         */
        public Builder sandboxId(String sandboxId) {
            this.sandboxId = sandboxId;
            return this;
        }

        /**
         * @param limit 单页条数上限
         * @return 当前建造器
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * @param nextToken 分页游标
         * @return 当前建造器
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * @param name 按快照名称或 ID 过滤
         * @return 当前建造器
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * @param backend 按 CoW 后端过滤
         * @return 当前建造器
         */
        public Builder backend(String backend) {
            this.backend = backend;
            return this;
        }

        /** @return 新的 {@link ListSnapshotsRequest} 实例 */
        public ListSnapshotsRequest build() {
            return new ListSnapshotsRequest(this);
        }
    }
}
