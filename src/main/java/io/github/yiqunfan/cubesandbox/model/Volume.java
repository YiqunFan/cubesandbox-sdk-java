package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * {@code GET /volumes} 列表接口返回的持久化卷基础描述符。
 */
public class Volume {
    private String volumeId;
    private String name;

    /**
     * 创建空的 {@link Volume} 实例。
     */
    public Volume() {
    }

    private Volume(Builder builder) {
        this.volumeId = builder.volumeId;
        this.name = builder.name;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 持久化卷唯一标识 ID */
    public String getVolumeId() {
        return volumeId;
    }

    /** @return 持久化卷名称 */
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

    /** {@link Volume} 的建造器。 */
    public static final class Builder {
        private String volumeId;
        private String name;

        private Builder() {
        }

        /**
         * @param volumeId 卷 ID
         * @return 当前建造器
         */
        public Builder volumeId(String volumeId) {
            this.volumeId = volumeId;
            return this;
        }

        /**
         * @param name 卷名称
         * @return 当前建造器
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /** @return 新的 {@link Volume} 实例 */
        public Volume build() {
            return new Volume(this);
        }
    }
}
