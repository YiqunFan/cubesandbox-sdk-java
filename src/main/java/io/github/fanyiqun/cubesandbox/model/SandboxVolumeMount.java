package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Persistent volume mount attachment inside a sandbox.
 */
public class SandboxVolumeMount {
    private String name;
    private String path;
    private Boolean readOnly;

    /**
     * Creates an empty {@link SandboxVolumeMount}.
     */
    public SandboxVolumeMount() {
    }

    private SandboxVolumeMount(Builder builder) {
        this.name = builder.name;
        this.path = builder.path;
        this.readOnly = builder.readOnly;
    }

    /**
     * Returns a new builder for {@link SandboxVolumeMount}.
     *
     * @return a new builder instance
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns the volume name.
     *
     * @return volume name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the mount path inside the sandbox.
     *
     * @return mount path
     */
    public String getPath() {
        return path;
    }

    /**
     * Returns whether the volume is mounted read-only.
     *
     * @return read-only flag, or {@code null} if server default applies
     */
    public Boolean getReadOnly() {
        return readOnly;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SandboxVolumeMount that)) {
            return false;
        }
        return Objects.equals(name, that.name)
                && Objects.equals(path, that.path)
                && Objects.equals(readOnly, that.readOnly);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, path, readOnly);
    }

    @Override
    public String toString() {
        return "SandboxVolumeMount{" +
                "name='" + name + '\'' +
                ", path='" + path + '\'' +
                ", readOnly=" + readOnly +
                '}';
    }

    /**
     * Builder for {@link SandboxVolumeMount}.
     */
    public static final class Builder {
        private String name;
        private String path;
        private Boolean readOnly;

        private Builder() {
        }

        /**
         * Sets the volume name.
         *
         * @param name volume name
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Sets the mount path inside the sandbox.
         *
         * @param path mount path
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * Sets whether to mount the volume read-only.
         *
         * @param readOnly read-only flag
         * @return this builder
         */
        public Builder readOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }

        /**
         * Builds the {@link SandboxVolumeMount}.
         *
         * @return a new {@link SandboxVolumeMount}
         */
        public SandboxVolumeMount build() {
            return new SandboxVolumeMount(this);
        }
    }
}
