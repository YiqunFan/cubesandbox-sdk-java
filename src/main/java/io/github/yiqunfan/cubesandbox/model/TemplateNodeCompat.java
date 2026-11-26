package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * {@link TemplateCompatRow} 中单个计算节点维度的模板兼容性详情。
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
     * 创建空的 {@link TemplateNodeCompat} 实例。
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

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 节点 ID */
    public String getNodeId() {
        return nodeId;
    }

    /** @return 节点 IP 地址 */
    public String getNodeIp() {
        return nodeIp;
    }

    /** @return 该节点上的兼容性状态（如 {@code ok}、{@code stale}、{@code missing}、{@code unknown}） */
    public String getCompatStatus() {
        return compatStatus;
    }

    /** @return 模板副本绑定时的 Agent 版本 */
    public String getBoundAgentVersion() {
        return boundAgentVersion;
    }

    /** @return 模板副本绑定时的 Guest Image 版本 */
    public String getBoundGuestImageVersion() {
        return boundGuestImageVersion;
    }

    /** @return 模板副本绑定时的 Kernel 版本 */
    public String getBoundKernelVersion() {
        return boundKernelVersion;
    }

    /** @return 节点当前运行的 Agent 版本 */
    public String getCurrentAgentVersion() {
        return currentAgentVersion;
    }

    /** @return 节点当前运行的 Guest Image 版本 */
    public String getCurrentGuestImageVersion() {
        return currentGuestImageVersion;
    }

    /** @return 节点当前运行的 Kernel 版本 */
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

    /** {@link TemplateNodeCompat} 的建造器。 */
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

        /**
         * @param nodeId 节点 ID
         * @return 当前建造器
         */
        public Builder nodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }

        /**
         * @param nodeIp 节点 IP
         * @return 当前建造器
         */
        public Builder nodeIp(String nodeIp) {
            this.nodeIp = nodeIp;
            return this;
        }

        /**
         * @param compatStatus 兼容性状态
         * @return 当前建造器
         */
        public Builder compatStatus(String compatStatus) {
            this.compatStatus = compatStatus;
            return this;
        }

        /**
         * @param boundAgentVersion 绑定 Agent 版本
         * @return 当前建造器
         */
        public Builder boundAgentVersion(String boundAgentVersion) {
            this.boundAgentVersion = boundAgentVersion;
            return this;
        }

        /**
         * @param boundGuestImageVersion 绑定 Guest Image 版本
         * @return 当前建造器
         */
        public Builder boundGuestImageVersion(String boundGuestImageVersion) {
            this.boundGuestImageVersion = boundGuestImageVersion;
            return this;
        }

        /**
         * @param boundKernelVersion 绑定 Kernel 版本
         * @return 当前建造器
         */
        public Builder boundKernelVersion(String boundKernelVersion) {
            this.boundKernelVersion = boundKernelVersion;
            return this;
        }

        /**
         * @param currentAgentVersion 当前 Agent 版本
         * @return 当前建造器
         */
        public Builder currentAgentVersion(String currentAgentVersion) {
            this.currentAgentVersion = currentAgentVersion;
            return this;
        }

        /**
         * @param currentGuestImageVersion 当前 Guest Image 版本
         * @return 当前建造器
         */
        public Builder currentGuestImageVersion(String currentGuestImageVersion) {
            this.currentGuestImageVersion = currentGuestImageVersion;
            return this;
        }

        /**
         * @param currentKernelVersion 当前 Kernel 版本
         * @return 当前建造器
         */
        public Builder currentKernelVersion(String currentKernelVersion) {
            this.currentKernelVersion = currentKernelVersion;
            return this;
        }

        /** @return 新的 {@link TemplateNodeCompat} 实例 */
        public TemplateNodeCompat build() {
            return new TemplateNodeCompat(this);
        }
    }
}
