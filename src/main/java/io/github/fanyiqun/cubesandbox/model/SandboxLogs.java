package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Legacy sandbox log response returned by {@code GET /sandboxes/{sandboxId}/logs}.
 */
public class SandboxLogs {
    private List<SandboxLog> logs;
    private List<SandboxLogEntry> logEntries;

    /**
     * Creates an empty {@link SandboxLogs}.
     */
    public SandboxLogs() {
    }

    private SandboxLogs(Builder builder) {
        this.logs = builder.logs != null ? List.copyOf(builder.logs) : Collections.emptyList();
        this.logEntries = builder.logEntries != null ? List.copyOf(builder.logEntries) : Collections.emptyList();
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return unmodifiable list of raw log lines */
    public List<SandboxLog> getLogs() {
        return logs == null ? Collections.emptyList() : Collections.unmodifiableList(logs);
    }

    /** @return unmodifiable list of structured log entries */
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

    /** Builder for {@link SandboxLogs}. */
    public static final class Builder {
        private List<SandboxLog> logs;
        private List<SandboxLogEntry> logEntries;

        private Builder() {
        }

        /** @param logs raw logs @return this builder */
        public Builder logs(List<SandboxLog> logs) {
            this.logs = logs;
            return this;
        }

        /** @param logEntries structured log entries @return this builder */
        public Builder logEntries(List<SandboxLogEntry> logEntries) {
            this.logEntries = logEntries;
            return this;
        }

        /** @return a new {@link SandboxLogs} */
        public SandboxLogs build() {
            return new SandboxLogs(this);
        }
    }
}
