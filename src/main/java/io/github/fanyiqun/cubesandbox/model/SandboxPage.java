package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * {@code GET /v2/sandboxes} V2 沙箱分页查询结果，封装当前页数据列表及来自响应头 {@code x-next-token} 的游标。
 */
public class SandboxPage {
    private List<ListedSandbox> sandboxes;
    private String nextToken;

    /**
     * 创建空的 {@link SandboxPage} 实例。
     */
    public SandboxPage() {
    }

    private SandboxPage(Builder builder) {
        this.sandboxes = builder.sandboxes != null ? List.copyOf(builder.sandboxes) : Collections.emptyList();
        this.nextToken = builder.nextToken;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 当前页的沙箱摘要不可变列表 */
    public List<ListedSandbox> getSandboxes() {
        return sandboxes == null ? Collections.emptyList() : Collections.unmodifiableList(sandboxes);
    }

    /** @return 提取自响应头 {@code x-next-token} 的下一页游标；若已是最后一页则为 {@code null} */
    public String getNextToken() {
        return nextToken;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SandboxPage that)) {
            return false;
        }
        return Objects.equals(sandboxes, that.sandboxes) && Objects.equals(nextToken, that.nextToken);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sandboxes, nextToken);
    }

    @Override
    public String toString() {
        return "SandboxPage{sandboxes=" + sandboxes + ", nextToken='" + nextToken + "'}";
    }

    /** {@link SandboxPage} 的建造器。 */
    public static final class Builder {
        private List<ListedSandbox> sandboxes;
        private String nextToken;

        private Builder() {
        }

        /**
         * @param sandboxes 当前页沙箱列表
         * @return 当前建造器
         */
        public Builder sandboxes(List<ListedSandbox> sandboxes) {
            this.sandboxes = sandboxes;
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

        /** @return 新的 {@link SandboxPage} 实例 */
        public SandboxPage build() {
            return new SandboxPage(this);
        }
    }
}
