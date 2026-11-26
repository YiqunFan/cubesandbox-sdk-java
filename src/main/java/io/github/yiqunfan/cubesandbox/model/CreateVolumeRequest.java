package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * {@code POST /volumes} 创建持久化卷请求体。
 */
public class CreateVolumeRequest {
    private String driver;
    private String name;

    /**
     * 创建空的 {@link CreateVolumeRequest} 实例。
     */
    public CreateVolumeRequest() {
    }

    private CreateVolumeRequest(Builder builder) {
        this.driver = builder.driver;
        this.name = builder.name;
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

    /** {@link CreateVolumeRequest} 的建造器。 */
    public static final class Builder {
        private String driver;
        private String name;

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

        /** @return 新的 {@link CreateVolumeRequest} 实例 */
        public CreateVolumeRequest build() {
            return new CreateVolumeRequest(this);
        }
    }
}
