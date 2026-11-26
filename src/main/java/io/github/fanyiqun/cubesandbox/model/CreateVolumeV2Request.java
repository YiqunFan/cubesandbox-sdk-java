package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * {@code POST /v2/volumes} V2 创建持久化卷请求体（支持向存储插件透传不透明私有参数）。
 */
public class CreateVolumeV2Request {
    private String driver;
    private String name;
    private String privateData;

    /**
     * 创建空的 {@link CreateVolumeV2Request} 实例。
     */
    public CreateVolumeV2Request() {
    }

    private CreateVolumeV2Request(Builder builder) {
        this.driver = builder.driver;
        this.name = builder.name;
        this.privateData = builder.privateData;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 存储卷插件/驱动名称 */
    public String getDriver() {
        return driver;
    }

    /** @return 持久化卷名称 */
    public String getName() {
        return name;
    }

    /** @return 透传给底层存储卷插件的不透明私有参数字符串（线上映射为 {@code private_data}） */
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
        // 脱敏输出 privateData，防止插件凭证或敏感引用信息写入日志
        return "CreateVolumeV2Request{driver='" + driver + "', name='" + name + "', privateData='***'}";
    }

    /** {@link CreateVolumeV2Request} 的建造器。 */
    public static final class Builder {
        private String driver;
        private String name;
        private String privateData;

        private Builder() {
        }

        /**
         * @param driver 卷驱动名称
         * @return 当前建造器
         */
        public Builder driver(String driver) {
            this.driver = driver;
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
         * @param privateData 透传给存储插件的私有参数
         * @return 当前建造器
         */
        public Builder privateData(String privateData) {
            this.privateData = privateData;
            return this;
        }

        /** @return 新的 {@link CreateVolumeV2Request} 实例 */
        public CreateVolumeV2Request build() {
            return new CreateVolumeV2Request(this);
        }
    }
}
