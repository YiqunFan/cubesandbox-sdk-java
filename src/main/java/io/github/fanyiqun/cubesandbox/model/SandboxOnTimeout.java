package io.github.fanyiqun.cubesandbox.model;

/**
 * Action taken when a sandbox idle timeout expires.
 */
public enum SandboxOnTimeout {
    /** Terminate and delete the sandbox on timeout. */
    KILL("kill"),
    /** Pause the sandbox on timeout instead of killing it. */
    PAUSE("pause");

    private final String value;

    SandboxOnTimeout(String value) {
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
     * Resolves a {@link SandboxOnTimeout} from its wire string value.
     *
     * @param value wire value (may be {@code null})
     * @return matching enum constant, or {@code null} if {@code value} is {@code null}
     */
    public static SandboxOnTimeout fromValue(String value) {
        if (value == null) {
            return null;
        }
        for (SandboxOnTimeout v : values()) {
            if (v.value.equals(value)) {
                return v;
            }
        }
        throw new IllegalArgumentException("Unexpected SandboxOnTimeout value: " + value);
    }

    @Override
    public String toString() {
        return value;
    }
}
