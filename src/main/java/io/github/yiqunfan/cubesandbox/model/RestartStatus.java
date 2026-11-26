package io.github.yiqunfan.cubesandbox.model;

import java.time.OffsetDateTime;
import java.util.Objects;

/**
 * 沙箱所在节点记录的本地重启追踪状态信息。
 */
public class RestartStatus {
    private Integer lastExitCode;
    private String lastExitReason;
    private OffsetDateTime lastFailedRestartAt;
    private OffsetDateTime lastRestartAt;
    private OffsetDateTime lastSuccessfulRestartAt;
    private OffsetDateTime nextRestartAt;
    private Integer restartCount;
    private String restartPolicy;
    private String restartState;

    /**
     * 创建空的 {@link RestartStatus} 实例。
     */
    public RestartStatus() {
    }

    private RestartStatus(Builder builder) {
        this.lastExitCode = builder.lastExitCode;
        this.lastExitReason = builder.lastExitReason;
        this.lastFailedRestartAt = builder.lastFailedRestartAt;
        this.lastRestartAt = builder.lastRestartAt;
        this.lastSuccessfulRestartAt = builder.lastSuccessfulRestartAt;
        this.nextRestartAt = builder.nextRestartAt;
        this.restartCount = builder.restartCount;
        this.restartPolicy = builder.restartPolicy;
        this.restartState = builder.restartState;
    }

    /**
     * 返回 {@link RestartStatus} 建造器。
     *
     * @return 新的建造器实例
     */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 最近一次容器退出的退出码 */
    public Integer getLastExitCode() {
        return lastExitCode;
    }

    /** @return 最近一次退出的原因说明 */
    public String getLastExitReason() {
        return lastExitReason;
    }

    /** @return 最近一次重启失败的时间戳 */
    public OffsetDateTime getLastFailedRestartAt() {
        return lastFailedRestartAt;
    }

    /** @return 最近一次尝试重启的时间戳 */
    public OffsetDateTime getLastRestartAt() {
        return lastRestartAt;
    }

    /** @return 最近一次成功重启的时间戳 */
    public OffsetDateTime getLastSuccessfulRestartAt() {
        return lastSuccessfulRestartAt;
    }

    /** @return 计划中的下一次重启时间戳 */
    public OffsetDateTime getNextRestartAt() {
        return nextRestartAt;
    }

    /** @return 累计重启次数 */
    public Integer getRestartCount() {
        return restartCount;
    }

    /** @return 当前配置的重启策略（如 {@code Never}、{@code OnFailure}、{@code Always}） */
    public String getRestartPolicy() {
        return restartPolicy;
    }

    /** @return 当前重启状态机状态 */
    public String getRestartState() {
        return restartState;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RestartStatus that)) {
            return false;
        }
        return Objects.equals(lastExitCode, that.lastExitCode)
                && Objects.equals(lastExitReason, that.lastExitReason)
                && Objects.equals(lastFailedRestartAt, that.lastFailedRestartAt)
                && Objects.equals(lastRestartAt, that.lastRestartAt)
                && Objects.equals(lastSuccessfulRestartAt, that.lastSuccessfulRestartAt)
                && Objects.equals(nextRestartAt, that.nextRestartAt)
                && Objects.equals(restartCount, that.restartCount)
                && Objects.equals(restartPolicy, that.restartPolicy)
                && Objects.equals(restartState, that.restartState);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lastExitCode, lastExitReason, lastFailedRestartAt, lastRestartAt,
                lastSuccessfulRestartAt, nextRestartAt, restartCount, restartPolicy, restartState);
    }

    @Override
    public String toString() {
        return "RestartStatus{" +
                "lastExitCode=" + lastExitCode +
                ", lastExitReason='" + lastExitReason + '\'' +
                ", restartCount=" + restartCount +
                ", restartPolicy='" + restartPolicy + '\'' +
                ", restartState='" + restartState + '\'' +
                '}';
    }

    /**
     * {@link RestartStatus} 的建造器。
     */
    public static final class Builder {
        private Integer lastExitCode;
        private String lastExitReason;
        private OffsetDateTime lastFailedRestartAt;
        private OffsetDateTime lastRestartAt;
        private OffsetDateTime lastSuccessfulRestartAt;
        private OffsetDateTime nextRestartAt;
        private Integer restartCount;
        private String restartPolicy;
        private String restartState;

        private Builder() {
        }

        /**
         * @param lastExitCode 最近退出码
         * @return 当前建造器
         */
        public Builder lastExitCode(Integer lastExitCode) {
            this.lastExitCode = lastExitCode;
            return this;
        }

        /**
         * @param lastExitReason 最近退出原因
         * @return 当前建造器
         */
        public Builder lastExitReason(String lastExitReason) {
            this.lastExitReason = lastExitReason;
            return this;
        }

        /**
         * @param lastFailedRestartAt 最近失败重启时间
         * @return 当前建造器
         */
        public Builder lastFailedRestartAt(OffsetDateTime lastFailedRestartAt) {
            this.lastFailedRestartAt = lastFailedRestartAt;
            return this;
        }

        /**
         * @param lastRestartAt 最近尝试重启时间
         * @return 当前建造器
         */
        public Builder lastRestartAt(OffsetDateTime lastRestartAt) {
            this.lastRestartAt = lastRestartAt;
            return this;
        }

        /**
         * @param lastSuccessfulRestartAt 最近成功重启时间
         * @return 当前建造器
         */
        public Builder lastSuccessfulRestartAt(OffsetDateTime lastSuccessfulRestartAt) {
            this.lastSuccessfulRestartAt = lastSuccessfulRestartAt;
            return this;
        }

        /**
         * @param nextRestartAt 下次计划重启时间
         * @return 当前建造器
         */
        public Builder nextRestartAt(OffsetDateTime nextRestartAt) {
            this.nextRestartAt = nextRestartAt;
            return this;
        }

        /**
         * @param restartCount 累计重启次数
         * @return 当前建造器
         */
        public Builder restartCount(Integer restartCount) {
            this.restartCount = restartCount;
            return this;
        }

        /**
         * @param restartPolicy 重启策略
         * @return 当前建造器
         */
        public Builder restartPolicy(String restartPolicy) {
            this.restartPolicy = restartPolicy;
            return this;
        }

        /**
         * @param restartState 当前重启状态
         * @return 当前建造器
         */
        public Builder restartState(String restartState) {
            this.restartState = restartState;
            return this;
        }

        /** @return 新的 {@link RestartStatus} 实例 */
        public RestartStatus build() {
            return new RestartStatus(this);
        }
    }
}
