package io.github.fanyiqun.cubesandbox.model;

import java.time.OffsetDateTime;
import java.util.Objects;

/**
 * Node-local restart bookkeeping status for a sandbox.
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
     * Creates an empty {@link RestartStatus}.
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
     * Returns a new builder for {@link RestartStatus}.
     *
     * @return a new builder instance
     */
    public static Builder builder() {
        return new Builder();
    }

    /** @return last container exit code */
    public Integer getLastExitCode() {
        return lastExitCode;
    }

    /** @return last exit reason */
    public String getLastExitReason() {
        return lastExitReason;
    }

    /** @return timestamp of the last failed restart */
    public OffsetDateTime getLastFailedRestartAt() {
        return lastFailedRestartAt;
    }

    /** @return timestamp of the last restart attempt */
    public OffsetDateTime getLastRestartAt() {
        return lastRestartAt;
    }

    /** @return timestamp of the last successful restart */
    public OffsetDateTime getLastSuccessfulRestartAt() {
        return lastSuccessfulRestartAt;
    }

    /** @return scheduled timestamp of the next restart attempt */
    public OffsetDateTime getNextRestartAt() {
        return nextRestartAt;
    }

    /** @return cumulative restart count */
    public Integer getRestartCount() {
        return restartCount;
    }

    /** @return configured restart policy */
    public String getRestartPolicy() {
        return restartPolicy;
    }

    /** @return current restart state */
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
     * Builder for {@link RestartStatus}.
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

        /** @param lastExitCode last exit code @return this builder */
        public Builder lastExitCode(Integer lastExitCode) {
            this.lastExitCode = lastExitCode;
            return this;
        }

        /** @param lastExitReason last exit reason @return this builder */
        public Builder lastExitReason(String lastExitReason) {
            this.lastExitReason = lastExitReason;
            return this;
        }

        /** @param lastFailedRestartAt last failed restart timestamp @return this builder */
        public Builder lastFailedRestartAt(OffsetDateTime lastFailedRestartAt) {
            this.lastFailedRestartAt = lastFailedRestartAt;
            return this;
        }

        /** @param lastRestartAt last restart timestamp @return this builder */
        public Builder lastRestartAt(OffsetDateTime lastRestartAt) {
            this.lastRestartAt = lastRestartAt;
            return this;
        }

        /** @param lastSuccessfulRestartAt last successful restart timestamp @return this builder */
        public Builder lastSuccessfulRestartAt(OffsetDateTime lastSuccessfulRestartAt) {
            this.lastSuccessfulRestartAt = lastSuccessfulRestartAt;
            return this;
        }

        /** @param nextRestartAt next scheduled restart timestamp @return this builder */
        public Builder nextRestartAt(OffsetDateTime nextRestartAt) {
            this.nextRestartAt = nextRestartAt;
            return this;
        }

        /** @param restartCount restart count @return this builder */
        public Builder restartCount(Integer restartCount) {
            this.restartCount = restartCount;
            return this;
        }

        /** @param restartPolicy restart policy @return this builder */
        public Builder restartPolicy(String restartPolicy) {
            this.restartPolicy = restartPolicy;
            return this;
        }

        /** @param restartState restart state @return this builder */
        public Builder restartState(String restartState) {
            this.restartState = restartState;
            return this;
        }

        /** @return a new {@link RestartStatus} */
        public RestartStatus build() {
            return new RestartStatus(this);
        }
    }
}
