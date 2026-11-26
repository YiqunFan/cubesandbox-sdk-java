package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Per-node template compatibility status inside {@link TemplateCompatRow}.
 */
public class TemplateNodeCompat {
    private String nodeId;
    private String nodeIp;
    private String compatStatus;
    private String boundAgentVersion;
    private String boundGuestImageVersion;
    private String boundKernelVersion;
    private String currentAgentVersion;
    private String currentGuestImageVersion;
    private String currentKernelVersion;

    /**
     * Creates an empty {@link TemplateNodeCompat}.
     */
    public TemplateNodeCompat() {
    }

    private TemplateNodeCompat(Builder builder) {
        this.nodeId = builder.nodeId;
        this.nodeIp = builder.nodeIp;
        this.compatStatus = builder.compatStatus;
        this.boundAgentVersion = builder.boundAgentVersion;
        this.boundGuestImageVersion = builder.boundGuestImageVersion;
        this.boundKernelVersion = builder.boundKernelVersion;
        this.currentAgentVersion = builder.currentAgentVersion;
        this.currentGuestImageVersion = builder.currentGuestImageVersion;
        this.currentKernelVersion = builder.currentKernelVersion;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return node identifier */
    public String getNodeId() {
        return nodeId;
    }

    /** @return node IP address */
    public String getNodeIp() {
        return nodeIp;
    }

    /** @return compatibility status */
    public String getCompatStatus() {
        return compatStatus;
    }

    /** @return bound agent version */
    public String getBoundAgentVersion() {
        return boundAgentVersion;
    }

    /** @return bound guest image version */
    public String getBoundGuestImageVersion() {
        return boundGuestImageVersion;
    }

    /** @return bound kernel version */
    public String getBoundKernelVersion() {
        return boundKernelVersion;
    }

    /** @return current node agent version */
    public String getCurrentAgentVersion() {
        return currentAgentVersion;
    }

    /** @return current node guest image version */
    public String getCurrentGuestImageVersion() {
        return currentGuestImageVersion;
    }

    /** @return current node kernel version */
    public String getCurrentKernelVersion() {
        return currentKernelVersion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TemplateNodeCompat that)) {
            return false;
        }
        return Objects.equals(nodeId, that.nodeId)
                && Objects.equals(nodeIp, that.nodeIp)
                && Objects.equals(compatStatus, that.compatStatus)
                && Objects.equals(boundAgentVersion, that.boundAgentVersion)
                && Objects.equals(boundGuestImageVersion, that.boundGuestImageVersion)
                && Objects.equals(boundKernelVersion, that.boundKernelVersion)
                && Objects.equals(currentAgentVersion, that.currentAgentVersion)
                && Objects.equals(currentGuestImageVersion, that.currentGuestImageVersion)
                && Objects.equals(currentKernelVersion, that.currentKernelVersion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nodeId, nodeIp, compatStatus, boundAgentVersion, boundGuestImageVersion,
                boundKernelVersion, currentAgentVersion, currentGuestImageVersion, currentKernelVersion);
    }

    @Override
    public String toString() {
        return "TemplateNodeCompat{" +
                "nodeId='" + nodeId + '\'' +
                ", nodeIp='" + nodeIp + '\'' +
                ", compatStatus='" + compatStatus + '\'' +
                '}';
    }

    /** Builder for {@link TemplateNodeCompat}. */
    public static final class Builder {
        private String nodeId;
        private String nodeIp;
        private String compatStatus;
        private String boundAgentVersion;
        private String boundGuestImageVersion;
        private String boundKernelVersion;
        private String currentAgentVersion;
        private String currentGuestImageVersion;
        private String currentKernelVersion;

        private Builder() {
        }

        /** @param nodeId node ID @return this builder */
        public Builder nodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }

        /** @param nodeIp node IP @return this builder */
        public Builder nodeIp(String nodeIp) {
            this.nodeIp = nodeIp;
            return this;
        }

        /** @param compatStatus compatibility status @return this builder */
        public Builder compatStatus(String compatStatus) {
            this.compatStatus = compatStatus;
            return this;
        }

        /** @param boundAgentVersion bound agent version @return this builder */
        public Builder boundAgentVersion(String boundAgentVersion) {
            this.boundAgentVersion = boundAgentVersion;
            return this;
        }

        /** @param boundGuestImageVersion bound guest image version @return this builder */
        public Builder boundGuestImageVersion(String boundGuestImageVersion) {
            this.boundGuestImageVersion = boundGuestImageVersion;
            return this;
        }

        /** @param boundKernelVersion bound kernel version @return this builder */
        public Builder boundKernelVersion(String boundKernelVersion) {
            this.boundKernelVersion = boundKernelVersion;
            return this;
        }

        /** @param currentAgentVersion current agent version @return this builder */
        public Builder currentAgentVersion(String currentAgentVersion) {
            this.currentAgentVersion = currentAgentVersion;
            return this;
        }

        /** @param currentGuestImageVersion current guest image version @return this builder */
        public Builder currentGuestImageVersion(String currentGuestImageVersion) {
            this.currentGuestImageVersion = currentGuestImageVersion;
            return this;
        }

        /** @param currentKernelVersion current kernel version @return this builder */
        public Builder currentKernelVersion(String currentKernelVersion) {
            this.currentKernelVersion = currentKernelVersion;
            return this;
        }

        /** @return a new {@link TemplateNodeCompat} */
        public TemplateNodeCompat build() {
            return new TemplateNodeCompat(this);
        }
    }
}
