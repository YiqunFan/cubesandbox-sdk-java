package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * 七层出站规则 {@link EgressRule} 的流量匹配条件。
 */
public class EgressRuleMatch {
    private String host;
    private List<String> method;
    private String path;
    private Integer port;
    private String scheme;
    private String sni;

    /**
     * 创建空的 {@link EgressRuleMatch} 实例。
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

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 匹配的 HTTP Host 域名 */
    public String getHost() {
        return host;
    }

    /** @return 匹配的 HTTP 请求方法不可变列表，未指定时返回 {@code null} */
    public List<String> getMethod() {
        return method == null ? null : Collections.unmodifiableList(method);
    }

    /** @return 匹配的 URL 路径规则 */
    public String getPath() {
        return path;
    }

    /** @return 匹配的目标端口号 */
    public Integer getPort() {
        return port;
    }

    /** @return 匹配的协议（如 {@code http}、{@code https}） */
    public String getScheme() {
        return scheme;
    }

    /** @return 匹配的 TLS SNI 域名 */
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

    /** {@link EgressRuleMatch} 的建造器。 */
    public static final class Builder {
        private String host;
        private List<String> method;
        private String path;
        private Integer port;
        private String scheme;
        private String sni;

        private Builder() {
        }

        /**
         * @param host 目标 Host
         * @return 当前建造器
         */
        public Builder host(String host) {
            this.host = host;
            return this;
        }

        /**
         * @param method 匹配的 HTTP 方法列表
         * @return 当前建造器
         */
        public Builder method(List<String> method) {
            this.method = method;
            return this;
        }

        /**
         * @param path URL 路径模式
         * @return 当前建造器
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * @param port 目标端口号
         * @return 当前建造器
         */
        public Builder port(Integer port) {
            this.port = port;
            return this;
        }

        /**
         * @param scheme URL 协议方案
         * @return 当前建造器
         */
        public Builder scheme(String scheme) {
            this.scheme = scheme;
            return this;
        }

        /**
         * @param sni TLS SNI 主机名
         * @return 当前建造器
         */
        public Builder sni(String sni) {
            this.sni = sni;
            return this;
        }

        /** @return 新的 {@link EgressRuleMatch} 实例 */
        public EgressRuleMatch build() {
            return new EgressRuleMatch(this);
        }
    }
}
