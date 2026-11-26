package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * 创建卷或查询单卷详情时返回的持久化卷描述符及其访问令牌。
 */
public class VolumeAndToken {
    private String volumeId;
    private String name;
    private String token;

    /**
     * 创建空的 {@link VolumeAndToken} 实例。
     */
    public VolumeAndToken() {
    }

    private VolumeAndToken(Builder builder) {
        this.volumeId = builder.volumeId;
        this.name = builder.name;
        this.token = builder.token;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 持久化卷 ID */
    public String getVolumeId() {
        return volumeId;
    }

    /** @return 持久化卷名称 */
    public String getName() {
        return name;
    }

    /** @return 存储卷插件签发的访问令牌 */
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
        // 脱敏输出访问令牌，防止凭据意外打印到日志
        return "VolumeAndToken{volumeId='" + volumeId + "', name='" + name + "', token='***'}";
    }

    /** {@link VolumeAndToken} 的建造器。 */
    public static final class Builder {
        private String volumeId;
        private String name;
        private String token;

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

        /**
         * @param token 访问令牌
         * @return 当前建造器
         */
        public Builder token(String token) {
            this.token = token;
            return this;
        }

        /** @return 新的 {@link VolumeAndToken} 实例 */
        public VolumeAndToken build() {
            return new VolumeAndToken(this);
        }
    }
}
