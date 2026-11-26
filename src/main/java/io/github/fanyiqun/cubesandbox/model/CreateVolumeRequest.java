package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Request body for creating a persistent volume via {@code POST /volumes}.
 */
public class CreateVolumeRequest {
    private String driver;
    private String name;

    /**
     * Creates an empty {@link CreateVolumeRequest}.
     */
    public CreateVolumeRequest() {
    }

    private CreateVolumeRequest(Builder builder) {
        this.driver = builder.driver;
        this.name = builder.name;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return volume plugin/driver name */
    public String getDriver() {
        return driver;
    }

    /** @return volume name */
    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CreateVolumeRequest that)) {
            return false;
        }
        return Objects.equals(driver, that.driver) && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(driver, name);
    }

    @Override
    public String toString() {
        return "CreateVolumeRequest{driver='" + driver + "', name='" + name + "'}";
    }

    /** Builder for {@link CreateVolumeRequest}. */
    public static final class Builder {
        private String driver;
        private String name;

        private Builder() {
        }

        /** @param driver volume driver @return this builder */
        public Builder driver(String driver) {
            this.driver = driver;
            return this;
        }

        /** @param name volume name @return this builder */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /** @return a new {@link CreateVolumeRequest} */
        public CreateVolumeRequest build() {
            return new CreateVolumeRequest(this);
        }
    }
}
