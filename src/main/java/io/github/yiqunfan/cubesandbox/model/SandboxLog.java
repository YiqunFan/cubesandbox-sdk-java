package io.github.yiqunfan.cubesandbox.model;

import java.time.OffsetDateTime;
import java.util.Objects;

/**
 * {@code GET /sandboxes/{sandboxId}/logs} 返回的单行原始沙箱日志。
 */
public class SandboxLog {
    private OffsetDateTime timestamp;
    private String line;

    /**
     * 创建空的 {@link SandboxLog} 实例。
     */
    public SandboxLog() {
    }

    private SandboxLog(Builder builder) {
        this.timestamp = builder.timestamp;
        this.line = builder.line;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 日志产生时间戳 */
    public OffsetDateTime getTimestamp() {
        return timestamp;
    }

    /** @return 原始日志文本行 */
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

    /** {@link SandboxLog} 的建造器。 */
    public static final class Builder {
        private OffsetDateTime timestamp;
        private String line;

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
         * @param line 原始日志文本
         * @return 当前建造器
         */
        public Builder line(String line) {
            this.line = line;
            return this;
        }

        /** @return 新的 {@link SandboxLog} 实例 */
        public SandboxLog build() {
            return new SandboxLog(this);
        }
    }
}
