package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * {@code GET /sandboxes/{sandboxId}/logs} 旧版沙箱日志查询请求参数。
 */
public class GetSandboxLogsRequest {
    private Long start;
    private Integer limit;

    /**
     * 创建空的 {@link GetSandboxLogsRequest} 实例。
     */
    public GetSandboxLogsRequest() {
    }

    private GetSandboxLogsRequest(Builder builder) {
        this.start = builder.start;
        this.limit = builder.limit;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 起始时间戳或偏移量 */
    public Long getStart() {
        return start;
    }

    /** @return 最大返回日志条数 */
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

    /** {@link GetSandboxLogsRequest} 的建造器。 */
    public static final class Builder {
        private Long start;
        private Integer limit;

        private Builder() {
        }

        /**
         * @param start 起始偏移量/时间戳
         * @return 当前建造器
         */
        public Builder start(Long start) {
            this.start = start;
            return this;
        }

        /**
         * @param limit 最大返回条数
         * @return 当前建造器
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /** @return 新的 {@link GetSandboxLogsRequest} 实例 */
        public GetSandboxLogsRequest build() {
            return new GetSandboxLogsRequest(this);
        }
    }
}
