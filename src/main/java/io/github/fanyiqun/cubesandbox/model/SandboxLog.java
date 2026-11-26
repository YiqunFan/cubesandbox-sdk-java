package io.github.fanyiqun.cubesandbox.model;

import java.time.OffsetDateTime;
import java.util.Objects;

/**
 * Single raw log line returned by {@code GET /sandboxes/{sandboxId}/logs}.
 */
public class SandboxLog {
    private OffsetDateTime timestamp;
    private String line;

    /**
     * Creates an empty {@link SandboxLog}.
     */
    public SandboxLog() {
    }

    private SandboxLog(Builder builder) {
        this.timestamp = builder.timestamp;
        this.line = builder.line;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return log timestamp */
    public OffsetDateTime getTimestamp() {
        return timestamp;
    }

    /** @return raw log line */
    public String getLine() {
        return line;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SandboxLog that)) {
            return false;
        }
        return Objects.equals(timestamp, that.timestamp) && Objects.equals(line, that.line);
    }

    @Override
    public int hashCode() {
        return Objects.hash(timestamp, line);
    }

    @Override
    public String toString() {
        return "SandboxLog{timestamp=" + timestamp + ", line='" + line + "'}";
    }

    /** Builder for {@link SandboxLog}. */
    public static final class Builder {
        private OffsetDateTime timestamp;
        private String line;

        private Builder() {
        }

        /** @param timestamp log timestamp @return this builder */
        public Builder timestamp(OffsetDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        /** @param line log line @return this builder */
        public Builder line(String line) {
            this.line = line;
            return this;
        }

        /** @return a new {@link SandboxLog} */
        public SandboxLog build() {
            return new SandboxLog(this);
        }
    }
}
