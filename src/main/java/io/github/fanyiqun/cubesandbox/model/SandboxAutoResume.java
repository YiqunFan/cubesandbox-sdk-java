package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Auto-resume configuration for sandboxes using {@code autoPause}.
 *
 * <p>CubeAPI accepts both a bare boolean ({@code true}) and an object form ({@code {"enabled": true}}).
 * Both forms carry the same semantic meaning.</p>
 */
public class SandboxAutoResume {
    private boolean enabled;
    private boolean objectForm;

    /**
     * Creates an empty {@link SandboxAutoResume}.
     */
    public SandboxAutoResume() {
    }

    private SandboxAutoResume(Builder builder) {
        this.enabled = builder.enabled;
        this.objectForm = builder.objectForm;
    }

    /**
     * Returns a new builder for {@link SandboxAutoResume}.
     *
     * @return a new builder instance
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Creates a {@link SandboxAutoResume} serialized as a bare boolean.
     *
     * @param enabled whether auto-resume is enabled
     * @return a new {@link SandboxAutoResume}
     */
    public static SandboxAutoResume ofBoolean(boolean enabled) {
        return builder().enabled(enabled).objectForm(false).build();
    }

    /**
     * Creates a {@link SandboxAutoResume} serialized as {@code {"enabled": ...}}.
     *
     * @param enabled whether auto-resume is enabled
     * @return a new {@link SandboxAutoResume}
     */
    public static SandboxAutoResume ofObject(boolean enabled) {
        return builder().enabled(enabled).objectForm(true).build();
    }

    /**
     * Returns whether auto-resume on activity is enabled.
     *
     * @return {@code true} if enabled
     */
    public boolean isEnabled() {
        return enabled;
    }

    /**
     * Returns whether to serialize as {@code {"enabled": ...}} instead of a bare boolean.
     *
     * @return {@code true} for object form
     */
    public boolean isObjectForm() {
        return objectForm;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SandboxAutoResume that)) {
            return false;
        }
        return enabled == that.enabled && objectForm == that.objectForm;
    }

    @Override
    public int hashCode() {
        return Objects.hash(enabled, objectForm);
    }

    @Override
    public String toString() {
        return "SandboxAutoResume{" +
                "enabled=" + enabled +
                ", objectForm=" + objectForm +
                '}';
    }

    /**
     * Builder for {@link SandboxAutoResume}.
     */
    public static final class Builder {
        private boolean enabled;
        private boolean objectForm;

        private Builder() {
        }

        /**
         * Sets whether auto-resume is enabled.
         *
         * @param enabled whether auto-resume is enabled
         * @return this builder
         */
        public Builder enabled(boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * Sets whether to serialize as an object {@code {"enabled": ...}} instead of a bare boolean.
         *
         * @param objectForm {@code true} for object form
         * @return this builder
         */
        public Builder objectForm(boolean objectForm) {
            this.objectForm = objectForm;
            return this;
        }

        /**
         * Builds the {@link SandboxAutoResume}.
         *
         * @return a new {@link SandboxAutoResume}
         */
        public SandboxAutoResume build() {
            return new SandboxAutoResume(this);
        }
    }
}
