package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Header rewrite transform in E2B-compatible per-host network rules.
 */
public class NetworkTransform {
    private Map<String, String> headers;

    /**
     * Creates an empty {@link NetworkTransform}.
     */
    public NetworkTransform() {
    }

    private NetworkTransform(Builder builder) {
        this.headers = builder.headers != null ? new LinkedHashMap<>(builder.headers) : null;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return unmodifiable map of headers to inject or override, or {@code null} */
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

    /** Builder for {@link NetworkTransform}. */
    public static final class Builder {
        private Map<String, String> headers;

        private Builder() {
        }

        /** @param headers headers map @return this builder */
        public Builder headers(Map<String, String> headers) {
            this.headers = headers;
            return this;
        }

        /** @return a new {@link NetworkTransform} */
        public NetworkTransform build() {
            return new NetworkTransform(this);
        }
    }
}
