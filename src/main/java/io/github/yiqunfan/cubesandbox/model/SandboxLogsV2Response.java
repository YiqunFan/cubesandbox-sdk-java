package io.github.yiqunfan.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * {@code GET /v2/sandboxes/{sandboxId}/logs} V2 结构化沙箱日志响应。
 */
public class SandboxLogsV2Response {
    private List<SandboxLogEntry> logs;

    /**
     * 创建空的 {@link SandboxLogsV2Response} 实例。
     */
    public SandboxLogsV2Response() {
    }

    private SandboxLogsV2Response(Builder builder) {
        this.logs = builder.logs != null ? List.copyOf(builder.logs) : Collections.emptyList();
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 结构化日志条目不可变列表 */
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

    /** {@link SandboxLogsV2Response} 的建造器。 */
    public static final class Builder {
        private List<SandboxLogEntry> logs;

        private Builder() {
        }

        /**
         * @param logs 结构化日志条目列表
         * @return 当前建造器
         */
        public Builder logs(List<SandboxLogEntry> logs) {
            this.logs = logs;
            return this;
        }

        /** @return 新的 {@link SandboxLogsV2Response} 实例 */
        public SandboxLogsV2Response build() {
            return new SandboxLogsV2Response(this);
        }
    }
}
