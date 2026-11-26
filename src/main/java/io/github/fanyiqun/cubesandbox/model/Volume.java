package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Persistent volume descriptor returned in volume listing responses.
 */
public class Volume {
    private String volumeId;
    private String name;

    /**
     * Creates an empty {@link Volume}.
     */
    public Volume() {
    }

    private Volume(Builder builder) {
        this.volumeId = builder.volumeId;
        this.name = builder.name;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return volume identifier */
    public String getVolumeId() {
        return volumeId;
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
        if (!(o instanceof Volume that)) {
            return false;
        }
        return Objects.equals(volumeId, that.volumeId) && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(volumeId, name);
    }

    @Override
    public String toString() {
        return "Volume{volumeId='" + volumeId + "', name='" + name + "'}";
    }

    /** Builder for {@link Volume}. */
    public static final class Builder {
        private String volumeId;
        private String name;

        private Builder() {
        }

        /** @param volumeId volume ID @return this builder */
        public Builder volumeId(String volumeId) {
            this.volumeId = volumeId;
            return this;
        }

        /** @param name volume name @return this builder */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /** @return a new {@link Volume} */
        public Volume build() {
            return new Volume(this);
        }
    }
}
