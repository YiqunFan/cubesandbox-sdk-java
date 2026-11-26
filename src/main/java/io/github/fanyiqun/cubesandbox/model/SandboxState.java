package io.github.fanyiqun.cubesandbox.model;

/**
 * Lifecycle state of a sandbox.
 */
public enum SandboxState {
    /** Sandbox is running and ready. */
    RUNNING("running"),
    /** Sandbox is paused. */
    PAUSED("paused"),
    /** Sandbox is in the process of pausing (Cube-native state). */
    PAUSING("pausing"),
    /** Sandbox state is unknown / stopped / errored. */
    UNKNOWN("unknown");

    private final String value;

    SandboxState(String value) {
        this.value = value;
    }

    /**
     * Returns the wire string representation of this state.
     *
     * @return wire value
     */
    public String getValue() {
        return value;
    }

    /**
     * Resolves a {@link SandboxState} from its wire string value.
     *
     * @param value wire value (may be {@code null})
     * @return matching {@link SandboxState}, or {@code null} if {@code value} is {@code null}
     * @throws IllegalArgumentException if {@code value} does not match any known state
     */
    public static SandboxState fromValue(String value) {
        if (value == null) {
            return null;
        }
        for (SandboxState state : values()) {
            if (state.value.equals(value)) {
                return state;
            }
        }
        throw new IllegalArgumentException("Unexpected SandboxState value: " + value);
    }

    @Override
    public String toString() {
        return value;
    }
}
