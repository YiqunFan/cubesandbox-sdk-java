package io.github.yiqunfan.cubesandbox.model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * {@code PUT /sandboxes/{sandboxId}/network} 更新沙箱网络策略请求体。
 *
 * <p>本接口采用<strong>全量替换语义</strong>（非局部补丁）：请求体中省略的策略字段将清空沙箱现有的对应网络规则配置。</p>
 */
public class UpdateSandboxNetworkRequest {
    private Boolean allowInternetAccess;
    private List<String> allowOut;
    private Boolean allowPublicTraffic;
    private List<String> denyOut;
    private String maskRequestHost;
    private List<EgressRule> rules;
    private Map<String, List<NetworkHostRule>> hostRules;

    /**
     * 创建空的 {@link UpdateSandboxNetworkRequest} 实例。
     */
    public UpdateSandboxNetworkRequest() {
    }

    private UpdateSandboxNetworkRequest(Builder builder) {
        this.allowInternetAccess = builder.allowInternetAccess;
        this.allowOut = builder.allowOut != null ? List.copyOf(builder.allowOut) : null;
        this.allowPublicTraffic = builder.allowPublicTraffic;
        this.denyOut = builder.denyOut != null ? List.copyOf(builder.denyOut) : null;
        this.maskRequestHost = builder.maskRequestHost;
        this.rules = builder.rules != null ? List.copyOf(builder.rules) : null;
        this.hostRules = copyHostRules(builder.hostRules);
    }

    private static Map<String, List<NetworkHostRule>> copyHostRules(Map<String, List<NetworkHostRule>> source) {
        if (source == null) {
            return null;
        }
        Map<String, List<NetworkHostRule>> copy = new LinkedHashMap<>();
        source.forEach((k, v) -> copy.put(k, v == null ? null : List.copyOf(v)));
        return copy;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 是否允许沙箱访问公网出站 */
    public Boolean getAllowInternetAccess() {
        return allowInternetAccess;
    }

    /** @return 允许出站访问的 CIDR 网段或域名不可变列表 */
    public List<String> getAllowOut() {
        return allowOut == null ? null : Collections.unmodifiableList(allowOut);
    }

    /** @return 是否允许公网入站流量访问沙箱 */
    public Boolean getAllowPublicTraffic() {
        return allowPublicTraffic;
    }

    /** @return 拒绝出站访问的 CIDR 网段或域名不可变列表 */
    public List<String> getDenyOut() {
        return denyOut == null ? null : Collections.unmodifiableList(denyOut);
    }

    /** @return CubeProxy 转发请求时伪装的 Host 请求头 */
    public String getMaskRequestHost() {
        return maskRequestHost;
    }

    /** @return CubeSandbox 规范的有序 L7 出站规则不可变列表，未设置时返回 {@code null} */
    public List<EgressRule> getRules() {
        return rules == null ? null : Collections.unmodifiableList(rules);
    }

    /** @return E2B 兼容的按 Host 分组的请求头改写规则不可变映射，未设置时返回 {@code null} */
    public Map<String, List<NetworkHostRule>> getHostRules() {
        return hostRules == null ? null : Collections.unmodifiableMap(hostRules);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UpdateSandboxNetworkRequest that)) {
            return false;
        }
        return Objects.equals(allowInternetAccess, that.allowInternetAccess)
                && Objects.equals(allowOut, that.allowOut)
                && Objects.equals(allowPublicTraffic, that.allowPublicTraffic)
                && Objects.equals(denyOut, that.denyOut)
                && Objects.equals(maskRequestHost, that.maskRequestHost)
                && Objects.equals(rules, that.rules)
                && Objects.equals(hostRules, that.hostRules);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allowInternetAccess, allowOut, allowPublicTraffic, denyOut, maskRequestHost, rules, hostRules);
    }

    @Override
    public String toString() {
        return "UpdateSandboxNetworkRequest{" +
                "allowInternetAccess=" + allowInternetAccess +
                ", allowOut=" + allowOut +
                ", allowPublicTraffic=" + allowPublicTraffic +
                ", denyOut=" + denyOut +
                ", maskRequestHost='" + maskRequestHost + '\'' +
                ", rules=" + rules +
                ", hostRules=" + hostRules +
                '}';
    }

    /** {@link UpdateSandboxNetworkRequest} 的建造器。 */
    public static final class Builder {
        private Boolean allowInternetAccess;
        private List<String> allowOut;
        private Boolean allowPublicTraffic;
        private List<String> denyOut;
        private String maskRequestHost;
        private List<EgressRule> rules;
        private Map<String, List<NetworkHostRule>> hostRules;

        private Builder() {
        }

        /**
         * @param allowInternetAccess 是否允许公网出站
         * @return 当前建造器
         */
        public Builder allowInternetAccess(Boolean allowInternetAccess) {
            this.allowInternetAccess = allowInternetAccess;
            return this;
        }

        /**
         * @param allowOut 允许出站 CIDR/域名列表
         * @return 当前建造器
         */
        public Builder allowOut(List<String> allowOut) {
            this.allowOut = allowOut;
            return this;
        }

        /**
         * @param allowPublicTraffic 是否允许公网入站流量
         * @return 当前建造器
         */
        public Builder allowPublicTraffic(Boolean allowPublicTraffic) {
            this.allowPublicTraffic = allowPublicTraffic;
            return this;
        }

        /**
         * @param denyOut 拒绝出站 CIDR/域名列表
         * @return 当前建造器
         */
        public Builder denyOut(List<String> denyOut) {
            this.denyOut = denyOut;
            return this;
        }

        /**
         * @param maskRequestHost 伪装请求 Host 头
         * @return 当前建造器
         */
        public Builder maskRequestHost(String maskRequestHost) {
            this.maskRequestHost = maskRequestHost;
            return this;
        }

        /**
         * @param rules 有序 L7 出站规则列表
         * @return 当前建造器
         */
        public Builder rules(List<EgressRule> rules) {
            this.rules = rules;
            return this;
        }

        /**
         * @param hostRules E2B 按 Host 分组改写规则
         * @return 当前建造器
         */
        public Builder hostRules(Map<String, List<NetworkHostRule>> hostRules) {
            this.hostRules = hostRules;
            return this;
        }

        /** @return 新的 {@link UpdateSandboxNetworkRequest} 实例 */
        public UpdateSandboxNetworkRequest build() {
            return new UpdateSandboxNetworkRequest(this);
        }
    }
}
