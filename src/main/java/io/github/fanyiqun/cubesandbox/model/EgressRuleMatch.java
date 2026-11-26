package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Match conditions for an L7 {@link EgressRule}.
 */
public class EgressRuleMatch {
    private String host;
    private List<String> method;
    private String path;
    private Integer port;
    private String scheme;
    private String sni;

    /**
     * Creates an empty {@link EgressRuleMatch}.
     */
    public EgressRuleMatch() {
    }

    private EgressRuleMatch(Builder builder) {
        this.host = builder.host;
        this.method = builder.method != null ? List.copyOf(builder.method) : null;
        this.path = builder.path;
        this.port = builder.port;
        this.scheme = builder.scheme;
        this.sni = builder.sni;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return matched HTTP Host */
    public String getHost() {
        return host;
    }

    /** @return unmodifiable list of matched HTTP methods, or {@code null} */
    public List<String> getMethod() {
        return method == null ? null : Collections.unmodifiableList(method);
    }

    /** @return matched URL path */
    public String getPath() {
        return path;
    }

    /** @return matched destination port */
    public Integer getPort() {
        return port;
    }

    /** @return matched URL scheme */
    public String getScheme() {
        return scheme;
    }

    /** @return matched TLS SNI */
    public String getSni() {
        return sni;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EgressRuleMatch that)) {
            return false;
        }
        return Objects.equals(host, that.host)
                && Objects.equals(method, that.method)
                && Objects.equals(path, that.path)
                && Objects.equals(port, that.port)
                && Objects.equals(scheme, that.scheme)
                && Objects.equals(sni, that.sni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(host, method, path, port, scheme, sni);
    }

    @Override
    public String toString() {
        return "EgressRuleMatch{" +
                "host='" + host + '\'' +
                ", method=" + method +
                ", path='" + path + '\'' +
                ", port=" + port +
                ", scheme='" + scheme + '\'' +
                ", sni='" + sni + '\'' +
                '}';
    }

    /** Builder for {@link EgressRuleMatch}. */
    public static final class Builder {
        private String host;
        private List<String> method;
        private String path;
        private Integer port;
        private String scheme;
        private String sni;

        private Builder() {
        }

        /** @param host target host @return this builder */
        public Builder host(String host) {
            this.host = host;
            return this;
        }

        /** @param method HTTP methods @return this builder */
        public Builder method(List<String> method) {
            this.method = method;
            return this;
        }

        /** @param path URL path @return this builder */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /** @param port target port @return this builder */
        public Builder port(Integer port) {
            this.port = port;
            return this;
        }

        /** @param scheme URL scheme @return this builder */
        public Builder scheme(String scheme) {
            this.scheme = scheme;
            return this;
        }

        /** @param sni TLS SNI @return this builder */
        public Builder sni(String sni) {
            this.sni = sni;
            return this;
        }

        /** @return a new {@link EgressRuleMatch} */
        public EgressRuleMatch build() {
            return new EgressRuleMatch(this);
        }
    }
}
