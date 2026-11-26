package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Request body for replacing a sandbox's network policy via {@code PUT /sandboxes/{sandboxId}/network}.
 *
 * <p>Uses full-replacement semantics: omitted fields clear the corresponding policy dimension.</p>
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
     * Creates an empty {@link UpdateSandboxNetworkRequest}.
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

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return whether public internet egress is allowed */
    public Boolean getAllowInternetAccess() {
        return allowInternetAccess;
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

    /** @return masked request host authority */
    public String getMaskRequestHost() {
        return maskRequestHost;
    }

    /** @return ordered L7 egress rules, or {@code null} */
    public List<EgressRule> getRules() {
        return rules == null ? null : Collections.unmodifiableList(rules);
    }

    /** @return E2B host-keyed transform rules, or {@code null} */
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

    /** Builder for {@link UpdateSandboxNetworkRequest}. */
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

        /** @param allowInternetAccess allow public internet egress @return this builder */
        public Builder allowInternetAccess(Boolean allowInternetAccess) {
            this.allowInternetAccess = allowInternetAccess;
            return this;
        }

        /** @param allowOut allowed outbound CIDRs @return this builder */
        public Builder allowOut(List<String> allowOut) {
            this.allowOut = allowOut;
            return this;
        }

        /** @param allowPublicTraffic allow public inbound traffic @return this builder */
        public Builder allowPublicTraffic(Boolean allowPublicTraffic) {
            this.allowPublicTraffic = allowPublicTraffic;
            return this;
        }

        /** @param denyOut denied outbound CIDRs @return this builder */
        public Builder denyOut(List<String> denyOut) {
            this.denyOut = denyOut;
            return this;
        }

        /** @param maskRequestHost masked request host @return this builder */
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

        /** @return a new {@link UpdateSandboxNetworkRequest} */
        public UpdateSandboxNetworkRequest build() {
            return new UpdateSandboxNetworkRequest(this);
        }
    }
}
