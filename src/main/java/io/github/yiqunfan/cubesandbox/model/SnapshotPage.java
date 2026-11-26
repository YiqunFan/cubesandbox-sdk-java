package io.github.yiqunfan.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * {@code GET /snapshots} 快照分页查询结果，封装当前页数据列表及来自响应头 {@code x-next-token} 的游标。
 */
public class SnapshotPage {
    private List<SnapshotListItem> snapshots;
    private String nextToken;

    /**
     * 创建空的 {@link SnapshotPage} 实例。
     */
    public SnapshotPage() {
    }

    private SnapshotPage(Builder builder) {
        this.snapshots = builder.snapshots != null ? List.copyOf(builder.snapshots) : Collections.emptyList();
        this.nextToken = builder.nextToken;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 当前页快照条目不可变列表 */
    public List<SnapshotListItem> getSnapshots() {
        return snapshots == null ? Collections.emptyList() : Collections.unmodifiableList(snapshots);
    }

    /** @return 提取自响应头 {@code x-next-token} 的下一页分页游标；最后一页时返回 {@code null} */
    public String getNextToken() {
        return nextToken;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SnapshotPage that)) {
            return false;
        }
        return Objects.equals(snapshots, that.snapshots) && Objects.equals(nextToken, that.nextToken);
    }

    @Override
    public int hashCode() {
        return Objects.hash(snapshots, nextToken);
    }

    @Override
    public String toString() {
        return "SnapshotPage{snapshots=" + snapshots + ", nextToken='" + nextToken + "'}";
    }

    /** {@link SnapshotPage} 的建造器。 */
    public static final class Builder {
        private List<SnapshotListItem> snapshots;
        private String nextToken;

        private Builder() {
        }

        /**
         * @param snapshots 当前页快照列表
         * @return 当前建造器
         */
        public Builder snapshots(List<SnapshotListItem> snapshots) {
            this.snapshots = snapshots;
            return this;
        }

        /**
         * @param nextToken 下一页游标
         * @return 当前建造器
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /** @return 新的 {@link SnapshotPage} 实例 */
        public SnapshotPage build() {
            return new SnapshotPage(this);
        }
    }
}
