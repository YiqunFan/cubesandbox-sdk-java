package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * HTTP GET action configuration for a sandbox {@link LivenessProbe}.
 */
public class LivenessHttpGet {
    private String path;
    private Integer port;

    /**
     * Creates an empty {@link LivenessHttpGet}.
     */
    public LivenessHttpGet() {
    }

    private LivenessHttpGet(Builder builder) {
        this.path = builder.path;
        this.port = builder.port;
    }

    /**
     * Returns a new builder for {@link LivenessHttpGet}.
     *
     * @return a new builder instance
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns the HTTP request path.
     *
     * @return probe path, or {@code null}
     */
    public String getPath() {
        return path;
    }

    /**
     * Returns the target TCP port.
     *
     * @return probe port
     */
    public Integer getPort() {
        return port;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LivenessHttpGet that)) {
            return false;
        }
        return Objects.equals(path, that.path) && Objects.equals(port, that.port);
    }

    @Override
    public int hashCode() {
        return Objects.hash(path, port);
    }

    @Override
    public String toString() {
        return "LivenessHttpGet{" +
                "path='" + path + '\'' +
                ", port=" + port +
                '}';
    }

    /**
     * Builder for {@link LivenessHttpGet}.
     */
    public static final class Builder {
        private String path;
        private Integer port;

        private Builder() {
        }

        /**
         * Sets the HTTP path to probe.
         *
         * @param path probe path
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * Sets the target TCP port.
         *
         * @param port probe port
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = port;
            return this;
        }

        /**
         * Builds the {@link LivenessHttpGet}.
         *
         * @return a new {@link LivenessHttpGet}
         */
        public LivenessHttpGet build() {
            return new LivenessHttpGet(this);
        }
    }
}
