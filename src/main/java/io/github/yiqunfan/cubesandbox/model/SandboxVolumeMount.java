package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * 沙箱内持久化卷挂载配置项。
 */
public class SandboxVolumeMount {
    private String name;
    private String path;
    private Boolean readOnly;

    /**
     * 创建空的 {@link SandboxVolumeMount} 实例。
     */
    public SandboxVolumeMount() {
    }

    private SandboxVolumeMount(Builder builder) {
        this.name = builder.name;
        this.path = builder.path;
        this.readOnly = builder.readOnly;
    }

    /**
     * 返回 {@link SandboxVolumeMount} 建造器。
     *
     * @return 新的建造器实例
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * 返回要挂载的持久化卷名称。
     *
     * @return 卷名称
     */
    public String getName() {
        return name;
    }

    /**
     * 返回挂载到沙箱容器内的目标目录路径。
     *
     * @return 沙箱内挂载路径
     */
    public String getPath() {
        return path;
    }

    /**
     * 返回是否以只读模式挂载该卷。
     *
     * @return 只读标志，未指定（采用服务端默认）时返回 {@code null}
     */
    public Boolean getReadOnly() {
        return readOnly;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SandboxVolumeMount that)) {
            return false;
        }
        return Objects.equals(name, that.name)
                && Objects.equals(path, that.path)
                && Objects.equals(readOnly, that.readOnly);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, path, readOnly);
    }

    @Override
    public String toString() {
        return "SandboxVolumeMount{" +
                "name='" + name + '\'' +
                ", path='" + path + '\'' +
                ", readOnly=" + readOnly +
                '}';
    }

    /**
     * {@link SandboxVolumeMount} 的建造器。
     */
    public static final class Builder {
        private String name;
        private String path;
        private Boolean readOnly;

        private Builder() {
        }

        /**
         * 设置持久化卷名称。
         *
         * @param name 卷名称
         * @return 当前建造器
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * 设置沙箱内的目标挂载路径。
         *
         * @param path 挂载路径
         * @return 当前建造器
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * 设置是否只读挂载。
         *
         * @param readOnly 只读标志
         * @return 当前建造器
         */
        public Builder readOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }

        /**
         * 构建 {@link SandboxVolumeMount} 实例。
         *
         * @return 新的 {@link SandboxVolumeMount} 实例
         */
        public SandboxVolumeMount build() {
            return new SandboxVolumeMount(this);
        }
    }
}
