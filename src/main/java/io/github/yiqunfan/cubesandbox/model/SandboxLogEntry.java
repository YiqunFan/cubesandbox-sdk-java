package io.github.yiqunfan.cubesandbox.model;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 沙箱日志接口（V1 {@code logEntries} 与 V2 {@code logs}）返回的结构化日志条目。
 */
public class SandboxLogEntry {
    private OffsetDateTime timestamp;
    private String message;
    private LogLevel level;
    private Map<String, String> fields;

    /**
     * 创建空的 {@link SandboxLogEntry} 实例。
     */
    public SandboxLogEntry() {
    }

    private SandboxLogEntry(Builder builder) {
        this.timestamp = builder.timestamp;
        this.message = builder.message;
        this.level = builder.level;
        this.fields = builder.fields != null ? new LinkedHashMap<>(builder.fields) : null;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 日志时间戳 */
    public OffsetDateTime getTimestamp() {
        return timestamp;
    }

    /** @return 日志消息内容 */
    public String getMessage() {
        return message;
    }

    /** @return 日志严重级别 */
    public LogLevel getLevel() {
        return level;
    }

    /** @return 结构化扩展字段不可变映射，未设置时返回 {@code null} */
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

    /** {@link SandboxLogEntry} 的建造器。 */
    public static final class Builder {
        private OffsetDateTime timestamp;
        private String message;
        private LogLevel level;
        private Map<String, String> fields;

        private Builder() {
        }

        /**
         * @param timestamp 日志时间戳
         * @return 当前建造器
         */
        public Builder timestamp(OffsetDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        /**
         * @param message 日志消息内容
         * @return 当前建造器
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * @param level 日志级别枚举
         * @return 当前建造器
         */
        public Builder level(LogLevel level) {
            this.level = level;
            return this;
        }

        /**
         * @param fields 结构化扩展字段
         * @return 当前建造器
         */
        public Builder fields(Map<String, String> fields) {
            this.fields = fields;
            return this;
        }

        /** @return 新的 {@link SandboxLogEntry} 实例 */
        public SandboxLogEntry build() {
            return new SandboxLogEntry(this);
        }
    }
}
