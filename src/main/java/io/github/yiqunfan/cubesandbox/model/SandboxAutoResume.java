package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * 启用 {@code autoPause} 时的沙箱自动恢复配置。
 *
 * <p>CubeAPI 同时兼容裸布尔值（{@code true}）与对象形式（{@code {"enabled": true}}）两种线格式，
 * 两者业务语义一致；可通过 {@link #ofBoolean(boolean)} 或 {@link #ofObject(boolean)} 按需构造。</p>
 */
public class SandboxAutoResume {
    private boolean enabled;
    private boolean objectForm;

    /**
     * 创建空的 {@link SandboxAutoResume} 实例。
     */
    public SandboxAutoResume() {
    }

    private SandboxAutoResume(Builder builder) {
        this.enabled = builder.enabled;
        this.objectForm = builder.objectForm;
    }

    /**
     * 返回 {@link SandboxAutoResume} 建造器。
     *
     * @return 新的建造器实例
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * 创建以裸布尔值形式序列化的 {@link SandboxAutoResume}。
     *
     * @param enabled 是否启用自动恢复
     * @return 新的 {@link SandboxAutoResume} 实例
     */
    public static SandboxAutoResume ofBoolean(boolean enabled) {
        return builder().enabled(enabled).objectForm(false).build();
    }

    /**
     * 创建以对象形式 {@code {"enabled": ...}} 序列化的 {@link SandboxAutoResume}。
     *
     * @param enabled 是否启用自动恢复
     * @return 新的 {@link SandboxAutoResume} 实例
     */
    public static SandboxAutoResume ofObject(boolean enabled) {
        return builder().enabled(enabled).objectForm(true).build();
    }

    /**
     * 返回是否启用在有请求访问时自动唤醒暂停沙箱。
     *
     * @return {@code true} 表示启用
     */
    public boolean isEnabled() {
        return enabled;
    }

    /**
     * 返回序列化时是否采用 {@code {"enabled": ...}} 对象形式而非裸布尔值。
     *
     * @return {@code true} 表示对象形式
     */
    public boolean isObjectForm() {
        return objectForm;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SandboxAutoResume that)) {
            return false;
        }
        return enabled == that.enabled && objectForm == that.objectForm;
    }

    @Override
    public int hashCode() {
        return Objects.hash(enabled, objectForm);
    }

    @Override
    public String toString() {
        return "SandboxAutoResume{" +
                "enabled=" + enabled +
                ", objectForm=" + objectForm +
                '}';
    }

    /**
     * {@link SandboxAutoResume} 的建造器。
     */
    public static final class Builder {
        private boolean enabled;
        private boolean objectForm;

        private Builder() {
        }

        /**
         * 设置是否启用自动恢复。
         *
         * @param enabled 是否启用自动恢复
         * @return 当前建造器
         */
        public Builder enabled(boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * 设置是否序列化为 {@code {"enabled": ...}} 对象形式而非裸布尔值。
         *
         * @param objectForm {@code true} 表示采用对象形式
         * @return 当前建造器
         */
        public Builder objectForm(boolean objectForm) {
            this.objectForm = objectForm;
            return this;
        }

        /**
         * 构建 {@link SandboxAutoResume} 实例。
         *
         * @return 新的 {@link SandboxAutoResume} 实例
         */
        public SandboxAutoResume build() {
            return new SandboxAutoResume(this);
        }
    }
}
