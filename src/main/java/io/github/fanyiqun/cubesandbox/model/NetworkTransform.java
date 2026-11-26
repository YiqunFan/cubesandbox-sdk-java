package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * E2B 兼容网络规则中的请求头改写配置。
 */
public class NetworkTransform {
    private Map<String, String> headers;

    /**
     * 创建空的 {@link NetworkTransform} 实例。
     */
    public NetworkTransform() {
    }

    private NetworkTransform(Builder builder) {
        this.headers = builder.headers != null ? new LinkedHashMap<>(builder.headers) : null;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 需要注入或覆盖的 HTTP 请求头不可变映射，未设置时返回 {@code null} */
    public Map<String, String> getHeaders() {
        return headers == null ? null : Collections.unmodifiableMap(headers);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NetworkTransform that)) {
            return false;
        }
        return Objects.equals(headers, that.headers);
    }

    @Override
    public int hashCode() {
        return Objects.hash(headers);
    }

    @Override
    public String toString() {
        return "NetworkTransform{headers=" + headers + '}';
    }

    /** {@link NetworkTransform} 的建造器。 */
    public static final class Builder {
        private Map<String, String> headers;

        private Builder() {
        }

        /**
         * @param headers 请求头键值映射
         * @return 当前建造器
         */
        public Builder headers(Map<String, String> headers) {
            this.headers = headers;
            return this;
        }

        /** @return 新的 {@link NetworkTransform} 实例 */
        public NetworkTransform build() {
            return new NetworkTransform(this);
        }
    }
}
