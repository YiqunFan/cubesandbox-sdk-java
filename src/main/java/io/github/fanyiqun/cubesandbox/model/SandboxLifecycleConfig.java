package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Sandbox lifecycle configuration controlling timeout behavior and auto-resume.
 */
public class SandboxLifecycleConfig {
    private Boolean autoResume;
    private SandboxOnTimeout onTimeout;

    /**
     * Creates an empty {@link SandboxLifecycleConfig}.
     */
    public SandboxLifecycleConfig() {
    }

    private SandboxLifecycleConfig(Builder builder) {
        this.autoResume = builder.autoResume;
        this.onTimeout = builder.onTimeout;
    }

    /**
     * Returns a new builder for {@link SandboxLifecycleConfig}.
     *
     * @return a new builder instance
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns whether auto-resume on activity is enabled when {@code onTimeout} is {@link SandboxOnTimeout#PAUSE}.
     *
     * @return auto-resume flag, or {@code null}
     */
    public Boolean getAutoResume() {
        return autoResume;
    }

    /**
     * Returns the action taken when the sandbox idle timer fires.
     *
     * @return timeout action, or {@code null}
     */
    public SandboxOnTimeout getOnTimeout() {
        return onTimeout;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SandboxLifecycleConfig that)) {
            return false;
        }
        return Objects.equals(autoResume, that.autoResume) && onTimeout == that.onTimeout;
    }

    @Override
    public int hashCode() {
        return Objects.hash(autoResume, onTimeout);
    }

    @Override
    public String toString() {
        return "SandboxLifecycleConfig{" +
                "autoResume=" + autoResume +
                ", onTimeout=" + onTimeout +
                '}';
    }

    /**
     * Builder for {@link SandboxLifecycleConfig}.
     */
    public static final class Builder {
        private Boolean autoResume;
        private SandboxOnTimeout onTimeout;

        private Builder() {
        }

        /**
         * Sets whether auto-resume is enabled on activity.
         *
         * @param autoResume auto-resume flag
         * @return this builder
         */
        public Builder autoResume(Boolean autoResume) {
            this.autoResume = autoResume;
            return this;
        }

        /**
         * Sets the timeout action ({@code kill} or {@code pause}).
         *
         * @param onTimeout timeout action
         * @return this builder
         */
        public Builder onTimeout(SandboxOnTimeout onTimeout) {
            this.onTimeout = onTimeout;
            return this;
        }

        /**
         * Builds the {@link SandboxLifecycleConfig}.
         *
         * @return a new {@link SandboxLifecycleConfig}
         */
        public SandboxLifecycleConfig build() {
            return new SandboxLifecycleConfig(this);
        }
    }
}
