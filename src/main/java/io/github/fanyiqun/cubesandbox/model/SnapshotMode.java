package io.github.fanyiqun.cubesandbox.model;

/**
 * Canonical snapshot artifact mode.
 */
public enum SnapshotMode {
    /** Full snapshot including memory and filesystem state. */
    FULL("full"),
    /** Filesystem-only snapshot. */
    FS_ONLY("fs-only");

    private final String value;

    SnapshotMode(String value) {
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
     * Resolves a {@link SnapshotMode} from its wire string value.
     *
     * @param value wire value (may be {@code null})
     * @return matching enum constant, or {@code null} if {@code value} is {@code null}
     */
    public static SnapshotMode fromValue(String value) {
        if (value == null) {
            return null;
        }
        for (SnapshotMode mode : values()) {
            if (mode.value.equals(value)) {
                return mode;
            }
        }
        throw new IllegalArgumentException("Unexpected SnapshotMode value: " + value);
    }

    @Override
    public String toString() {
        return value;
    }
}
