package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * {@code GET /v2/sandboxes} V2 分页查询沙箱列表请求参数。
 */
public class ListSandboxesV2Request {
    private String metadata;
    private String state;
    private String nextToken;
    private Integer limit;

    /**
     * 创建空的 {@link ListSandboxesV2Request} 实例。
     */
    public ListSandboxesV2Request() {
    }

    private ListSandboxesV2Request(Builder builder) {
        this.metadata = builder.metadata;
        this.state = builder.state;
        this.nextToken = builder.nextToken;
        this.limit = builder.limit;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 元数据过滤查询串（形如 {@code key=value}，多条件以 {@code &} 拼接） */
    public String getMetadata() {
        return metadata;
    }

    /** @return 逗号分隔的状态过滤条件（{@code running}、{@code paused}、{@code pausing}、{@code unknown}） */
    public String getState() {
        return state;
    }

    /** @return 上一页响应头 {@code x-next-token} 返回的分页游标 */
    public String getNextToken() {
        return nextToken;
    }

    /** @return 单页最大返回条数 */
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

    /** {@link ListSandboxesV2Request} 的建造器。 */
    public static final class Builder {
        private String metadata;
        private String state;
        private String nextToken;
        private Integer limit;

        private Builder() {
        }

        /**
         * @param metadata 元数据过滤字符串
         * @return 当前建造器
         */
        public Builder metadata(String metadata) {
            this.metadata = metadata;
            return this;
        }

        /**
         * @param state 逗号分隔的沙箱状态过滤串
         * @return 当前建造器
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * @param nextToken 下一页游标令牌
         * @return 当前建造器
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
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

        /** @return 新的 {@link ListSandboxesV2Request} 实例 */
        public ListSandboxesV2Request build() {
            return new ListSandboxesV2Request(this);
        }
    }
}
