package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Request body for creating a persistent volume with plugin input via {@code POST /v2/volumes}.
 */
public class CreateVolumeV2Request {
    private String driver;
    private String name;
    private String privateData;

    /**
     * Creates an empty {@link CreateVolumeV2Request}.
     */
    public CreateVolumeV2Request() {
    }

    private CreateVolumeV2Request(Builder builder) {
        this.driver = builder.driver;
        this.name = builder.name;
        this.privateData = builder.privateData;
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

    /** @return opaque input forwarded to the volume plugin */
    public String getPrivateData() {
        return privateData;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CreateVolumeV2Request that)) {
            return false;
        }
        return Objects.equals(driver, that.driver)
                && Objects.equals(name, that.name)
                && Objects.equals(privateData, that.privateData);
    }

    @Override
    public int hashCode() {
        return Objects.hash(driver, name, privateData);
    }

    @Override
    public String toString() {
        return "CreateVolumeV2Request{driver='" + driver + "', name='" + name + "', privateData='***'}";
    }

    /** Builder for {@link CreateVolumeV2Request}. */
    public static final class Builder {
        private String driver;
        private String name;
        private String privateData;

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

        /** @param privateData opaque plugin input @return this builder */
        public Builder privateData(String privateData) {
            this.privateData = privateData;
            return this;
        }

        /** @return a new {@link CreateVolumeV2Request} */
        public CreateVolumeV2Request build() {
            return new CreateVolumeV2Request(this);
        }
    }
}
