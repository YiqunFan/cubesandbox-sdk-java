package io.github.fanyiqun.cubesandbox.model;

/**
 * Severity level of structured sandbox log entries.
 */
public enum LogLevel {
    /** Debug-level log. */
    DEBUG("debug"),
    /** Info-level log. */
    INFO("info"),
    /** Warning-level log. */
    WARN("warn"),
    /** Error-level log. */
    ERROR("error");

    private final String value;

    LogLevel(String value) {
        this.value = value;
    }

    /**
     * Returns the wire string representation.
     *
     * @return wire value
     */
    public String getValue() {
        return value;
    }

    /**
     * Resolves a {@link LogLevel} from its wire string value.
     *
     * @param value wire value (may be {@code null})
     * @return matching enum constant, or {@code null} if {@code value} is {@code null}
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
