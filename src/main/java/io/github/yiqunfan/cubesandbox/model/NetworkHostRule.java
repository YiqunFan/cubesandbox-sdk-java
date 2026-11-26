package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * E2B 兼容格式的单 Host 网络规则条目。
 */
public class NetworkHostRule {
    private NetworkTransform transform;

    /**
     * 创建空的 {@link NetworkHostRule} 实例。
     */
    public NetworkHostRule() {
    }

    private NetworkHostRule(Builder builder) {
        this.transform = builder.transform;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 请求头改写变换配置 */
    public NetworkTransform getTransform() {
        return transform;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NetworkHostRule that)) {
            return false;
        }
        return Objects.equals(transform, that.transform);
    }

    @Override
    public int hashCode() {
        return Objects.hash(transform);
    }

    @Override
    public String toString() {
        return "NetworkHostRule{transform=" + transform + '}';
    }

    /** {@link NetworkHostRule} 的建造器。 */
    public static final class Builder {
        private NetworkTransform transform;

        private Builder() {
        }

        /**
         * @param transform 请求头改写配置
         * @return 当前建造器
         */
        public Builder transform(NetworkTransform transform) {
            this.transform = transform;
            return this;
        }

        /** @return 新的 {@link NetworkHostRule} 实例 */
        public NetworkHostRule build() {
            return new NetworkHostRule(this);
        }
    }
}
