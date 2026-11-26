package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * TCP socket check configuration for a sandbox {@link LivenessProbe}.
 */
public class LivenessTcp {
    private Integer port;

    /**
     * Creates an empty {@link LivenessTcp}.
     */
    public LivenessTcp() {
    }

    private LivenessTcp(Builder builder) {
        this.port = builder.port;
    }

    /**
     * Returns a new builder for {@link LivenessTcp}.
     *
     * @return a new builder instance
     */
    public static Builder builder() {
        return new Builder();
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
        if (!(o instanceof LivenessTcp that)) {
            return false;
        }
        return Objects.equals(port, that.port);
    }

    @Override
    public int hashCode() {
        return Objects.hash(port);
    }

    @Override
    public String toString() {
        return "LivenessTcp{" +
                "port=" + port +
                '}';
    }

    /**
     * Builder for {@link LivenessTcp}.
     */
    public static final class Builder {
        private Integer port;

        private Builder() {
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
         * Builds the {@link LivenessTcp}.
         *
         * @return a new {@link LivenessTcp}
         */
        public LivenessTcp build() {
            return new LivenessTcp(this);
        }
    }
}
