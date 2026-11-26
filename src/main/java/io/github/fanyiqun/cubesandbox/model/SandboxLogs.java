package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * {@code GET /sandboxes/{sandboxId}/logs} 旧版沙箱日志响应。
 */
public class SandboxLogs {
    private List<SandboxLog> logs;
    private List<SandboxLogEntry> logEntries;

    /**
     * 创建空的 {@link SandboxLogs} 实例。
     */
    public SandboxLogs() {
    }

    private SandboxLogs(Builder builder) {
        this.logs = builder.logs != null ? List.copyOf(builder.logs) : Collections.emptyList();
        this.logEntries = builder.logEntries != null ? List.copyOf(builder.logEntries) : Collections.emptyList();
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 原始日志行不可变列表 */
    public List<SandboxLog> getLogs() {
        return logs == null ? Collections.emptyList() : Collections.unmodifiableList(logs);
    }

    /** @return 结构化日志条目不可变列表 */
    public List<SandboxLogEntry> getLogEntries() {
        return logEntries == null ? Collections.emptyList() : Collections.unmodifiableList(logEntries);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SandboxLogs that)) {
            return false;
        }
        return Objects.equals(logs, that.logs) && Objects.equals(logEntries, that.logEntries);
    }

    @Override
    public int hashCode() {
        return Objects.hash(logs, logEntries);
    }

    @Override
    public String toString() {
        return "SandboxLogs{logs=" + logs + ", logEntries=" + logEntries + '}';
    }

    /** {@link SandboxLogs} 的建造器。 */
    public static final class Builder {
        private List<SandboxLog> logs;
        private List<SandboxLogEntry> logEntries;

        private Builder() {
        }

        /**
         * @param logs 原始日志行列表
         * @return 当前建造器
         */
        public Builder logs(List<SandboxLog> logs) {
            this.logs = logs;
            return this;
        }

        /**
         * @param logEntries 结构化日志条目列表
         * @return 当前建造器
         */
        public Builder logEntries(List<SandboxLogEntry> logEntries) {
            this.logEntries = logEntries;
            return this;
        }

        /** @return 新的 {@link SandboxLogs} 实例 */
        public SandboxLogs build() {
            return new SandboxLogs(this);
        }
    }
}
