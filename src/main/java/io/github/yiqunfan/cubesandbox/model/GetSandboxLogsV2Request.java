package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * {@code GET /v2/sandboxes/{sandboxId}/logs} V2 结构化沙箱日志查询请求参数。
 */
public class GetSandboxLogsV2Request {
    private Long cursor;
    private Integer limit;
    private String direction;

    /**
     * 创建空的 {@link GetSandboxLogsV2Request} 实例。
     */
    public GetSandboxLogsV2Request() {
    }

    private GetSandboxLogsV2Request(Builder builder) {
        this.cursor = builder.cursor;
        this.limit = builder.limit;
        this.direction = builder.direction;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 日志分页游标 */
    public Long getCursor() {
        return cursor;
    }

    /** @return 最大返回日志条数 */
    public Integer getLimit() {
        return limit;
    }

    /** @return 遍历方向（如 {@code forward} 或 {@code backward}） */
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

    /** {@link GetSandboxLogsV2Request} 的建造器。 */
    public static final class Builder {
        private Long cursor;
        private Integer limit;
        private String direction;

        private Builder() {
        }

        /**
         * @param cursor 分页游标
         * @return 当前建造器
         */
        public Builder cursor(Long cursor) {
            this.cursor = cursor;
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

        /**
         * @param direction 遍历方向
         * @return 当前建造器
         */
        public Builder direction(String direction) {
            this.direction = direction;
            return this;
        }

        /** @return 新的 {@link GetSandboxLogsV2Request} 实例 */
        public GetSandboxLogsV2Request build() {
            return new GetSandboxLogsV2Request(this);
        }
    }
}
