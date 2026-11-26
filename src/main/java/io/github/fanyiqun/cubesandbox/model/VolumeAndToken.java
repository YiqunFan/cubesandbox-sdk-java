package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Persistent volume descriptor with auth token returned on volume creation or lookup.
 */
public class VolumeAndToken {
    private String volumeId;
    private String name;
    private String token;

    /**
     * Creates an empty {@link VolumeAndToken}.
     */
    public VolumeAndToken() {
    }

    private VolumeAndToken(Builder builder) {
        this.volumeId = builder.volumeId;
        this.name = builder.name;
        this.token = builder.token;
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

    /** @return auth token returned by the volume plugin */
    public String getToken() {
        return token;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof VolumeAndToken that)) {
            return false;
        }
        return Objects.equals(volumeId, that.volumeId)
                && Objects.equals(name, that.name)
                && Objects.equals(token, that.token);
    }

    @Override
    public int hashCode() {
        return Objects.hash(volumeId, name, token);
    }

    @Override
    public String toString() {
        return "VolumeAndToken{volumeId='" + volumeId + "', name='" + name + "', token='***'}";
    }

    /** Builder for {@link VolumeAndToken}. */
    public static final class Builder {
        private String volumeId;
        private String name;
        private String token;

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

        /** @param token auth token @return this builder */
        public Builder token(String token) {
            this.token = token;
            return this;
        }

        /** @return a new {@link VolumeAndToken} */
        public VolumeAndToken build() {
            return new VolumeAndToken(this);
        }
    }
}
