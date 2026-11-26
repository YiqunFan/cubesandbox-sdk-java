package io.github.fanyiqun.cubesandbox.model;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Structured sandbox log entry returned by sandbox log endpoints.
 */
public class SandboxLogEntry {
    private OffsetDateTime timestamp;
    private String message;
    private LogLevel level;
    private Map<String, String> fields;

    /**
     * Creates an empty {@link SandboxLogEntry}.
     */
    public SandboxLogEntry() {
    }

    private SandboxLogEntry(Builder builder) {
        this.timestamp = builder.timestamp;
        this.message = builder.message;
        this.level = builder.level;
        this.fields = builder.fields != null ? new LinkedHashMap<>(builder.fields) : null;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return entry timestamp */
    public OffsetDateTime getTimestamp() {
        return timestamp;
    }

    /** @return log message */
    public String getMessage() {
        return message;
    }

    /** @return log severity level */
    public LogLevel getLevel() {
        return level;
    }

    /** @return unmodifiable map of structured log fields, or {@code null} */
    public Map<String, String> getFields() {
        return fields == null ? null : Collections.unmodifiableMap(fields);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SandboxLogEntry that)) {
            return false;
        }
        return Objects.equals(timestamp, that.timestamp)
                && Objects.equals(message, that.message)
                && level == that.level
                && Objects.equals(fields, that.fields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(timestamp, message, level, fields);
    }

    @Override
    public String toString() {
        return "SandboxLogEntry{" +
                "timestamp=" + timestamp +
                ", message='" + message + '\'' +
                ", level=" + level +
                ", fields=" + fields +
                '}';
    }

    /** Builder for {@link SandboxLogEntry}. */
    public static final class Builder {
        private OffsetDateTime timestamp;
        private String message;
        private LogLevel level;
        private Map<String, String> fields;

        private Builder() {
        }

        /** @param timestamp timestamp @return this builder */
        public Builder timestamp(OffsetDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        /** @param message log message @return this builder */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /** @param level log level @return this builder */
        public Builder level(LogLevel level) {
            this.level = level;
            return this;
        }

        /** @param fields structured fields @return this builder */
        public Builder fields(Map<String, String> fields) {
            this.fields = fields;
            return this;
        }

        /** @return a new {@link SandboxLogEntry} */
        public SandboxLogEntry build() {
            return new SandboxLogEntry(this);
        }
    }
}
