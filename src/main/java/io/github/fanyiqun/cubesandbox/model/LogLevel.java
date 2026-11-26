package io.github.fanyiqun.cubesandbox.model;

/**
 * 结构化沙箱日志条目的严重级别枚举。
 */
public enum LogLevel {
    /** 调试级别日志。 */
    DEBUG("debug"),
    /** 普通信息级别日志。 */
    INFO("info"),
    /** 警告级别日志。 */
    WARN("warn"),
    /** 错误级别日志。 */
    ERROR("error");

    private final String value;

    LogLevel(String value) {
        this.value = value;
    }

    /**
     * 返回协议线格式字符串。
     *
     * @return 线格式枚举值
     */
    public String getValue() {
        return value;
    }

    /**
     * 根据协议线格式字符串解析对应的 {@link LogLevel} 枚举常量。
     *
     * @param value 线格式字符串（允许为 {@code null}）
     * @return 匹配的枚举常量；当 {@code value} 为 {@code null} 时返回 {@code null}
     * @throws IllegalArgumentException 当传入未知级别字符串时抛出
     */
    public static LogLevel fromValue(String value) {
        if (value == null) {
            return null;
        }
        for (LogLevel level : values()) {
            if (level.value.equals(value)) {
                return level;
            }
        }
        throw new IllegalArgumentException("Unexpected LogLevel value: " + value);
    }

    @Override
    public String toString() {
        return value;
    }
}
