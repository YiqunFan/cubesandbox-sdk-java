package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Structured v2 sandbox log response returned by {@code GET /v2/sandboxes/{sandboxId}/logs}.
 */
public class SandboxLogsV2Response {
    private List<SandboxLogEntry> logs;

    /**
     * Creates an empty {@link SandboxLogsV2Response}.
     */
    public SandboxLogsV2Response() {
    }

    private SandboxLogsV2Response(Builder builder) {
        this.logs = builder.logs != null ? List.copyOf(builder.logs) : Collections.emptyList();
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return unmodifiable list of structured log entries */
    public List<SandboxLogEntry> getLogs() {
        return logs == null ? Collections.emptyList() : Collections.unmodifiableList(logs);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SandboxLogsV2Response that)) {
            return false;
        }
        return Objects.equals(logs, that.logs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(logs);
    }

    @Override
    public String toString() {
        return "SandboxLogsV2Response{logs=" + logs + '}';
    }

    /** Builder for {@link SandboxLogsV2Response}. */
    public static final class Builder {
        private List<SandboxLogEntry> logs;

        private Builder() {
        }

        /** @param logs structured log entries @return this builder */
        public Builder logs(List<SandboxLogEntry> logs) {
            this.logs = logs;
            return this;
        }

        /** @return a new {@link SandboxLogsV2Response} */
        public SandboxLogsV2Response build() {
            return new SandboxLogsV2Response(this);
        }
    }
}
