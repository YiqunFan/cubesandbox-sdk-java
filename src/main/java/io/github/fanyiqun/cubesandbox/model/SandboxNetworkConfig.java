package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Network configuration for sandbox egress and ingress control.
 *
 * <p>Supports either CubeSandbox canonical ordered L7 {@link #getRules()} or E2B-compatible per-host
 * {@link #getHostRules()}.</p>
 */
public class SandboxNetworkConfig {
    private List<String> allowOut;
    private Boolean allowPublicTraffic;
    private List<String> denyOut;
    private String maskRequestHost;
    private List<EgressRule> rules;
    private Map<String, List<NetworkHostRule>> hostRules;

    /**
     * Creates an empty {@link SandboxNetworkConfig}.
     */
    public SandboxNetworkConfig() {
    }

    private SandboxNetworkConfig(Builder builder) {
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

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return allowed outbound CIDRs/domains */
    public List<String> getAllowOut() {
        return allowOut == null ? null : Collections.unmodifiableList(allowOut);
    }

    /** @return whether public inbound traffic is allowed */
    public Boolean getAllowPublicTraffic() {
        return allowPublicTraffic;
    }

    /** @return denied outbound CIDRs/domains */
    public List<String> getDenyOut() {
        return denyOut == null ? null : Collections.unmodifiableList(denyOut);
    }

    /** @return host authority forwarded by CubeProxy */
    public String getMaskRequestHost() {
        return maskRequestHost;
    }

    /** @return ordered L7 egress rules, or {@code null} */
    public List<EgressRule> getRules() {
        return rules == null ? null : Collections.unmodifiableList(rules);
    }

    /** @return E2B-compatible host-keyed transform rules, or {@code null} */
    public Map<String, List<NetworkHostRule>> getHostRules() {
        return hostRules == null ? null : Collections.unmodifiableMap(hostRules);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SandboxNetworkConfig that)) {
            return false;
        }
        return Objects.equals(allowOut, that.allowOut)
                && Objects.equals(allowPublicTraffic, that.allowPublicTraffic)
                && Objects.equals(denyOut, that.denyOut)
                && Objects.equals(maskRequestHost, that.maskRequestHost)
                && Objects.equals(rules, that.rules)
                && Objects.equals(hostRules, that.hostRules);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allowOut, allowPublicTraffic, denyOut, maskRequestHost, rules, hostRules);
    }

    @Override
    public String toString() {
        return "SandboxNetworkConfig{" +
                "allowOut=" + allowOut +
                ", allowPublicTraffic=" + allowPublicTraffic +
                ", denyOut=" + denyOut +
                ", maskRequestHost='" + maskRequestHost + '\'' +
                ", rules=" + rules +
                ", hostRules=" + hostRules +
                '}';
    }

    /** Builder for {@link SandboxNetworkConfig}. */
    public static final class Builder {
        private List<String> allowOut;
        private Boolean allowPublicTraffic;
        private List<String> denyOut;
        private String maskRequestHost;
        private List<EgressRule> rules;
        private Map<String, List<NetworkHostRule>> hostRules;

        private Builder() {
        }

        /** @param allowOut allowed outbound CIDRs @return this builder */
        public Builder allowOut(List<String> allowOut) {
            this.allowOut = allowOut;
            return this;
        }

        /** @param allowPublicTraffic public inbound traffic flag @return this builder */
        public Builder allowPublicTraffic(Boolean allowPublicTraffic) {
            this.allowPublicTraffic = allowPublicTraffic;
            return this;
        }

        /** @param denyOut denied outbound CIDRs @return this builder */
        public Builder denyOut(List<String> denyOut) {
            this.denyOut = denyOut;
            return this;
        }

        /** @param maskRequestHost masked request host header @return this builder */
        public Builder maskRequestHost(String maskRequestHost) {
            this.maskRequestHost = maskRequestHost;
            return this;
        }

        /** @param rules ordered L7 egress rules @return this builder */
        public Builder rules(List<EgressRule> rules) {
            this.rules = rules;
            return this;
        }

        /** @param hostRules E2B host-keyed transform rules @return this builder */
        public Builder hostRules(Map<String, List<NetworkHostRule>> hostRules) {
            this.hostRules = hostRules;
            return this;
        }

        /** @return a new {@link SandboxNetworkConfig} */
        public SandboxNetworkConfig build() {
            return new SandboxNetworkConfig(this);
        }
    }
}
