package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * 沙箱生命周期配置，控制空闲超时动作与自动唤醒行为。
 */
public class SandboxLifecycleConfig {
    private Boolean autoResume;
    private SandboxOnTimeout onTimeout;

    /**
     * 创建空的 {@link SandboxLifecycleConfig} 实例。
     */
    public SandboxLifecycleConfig() {
    }

    private SandboxLifecycleConfig(Builder builder) {
        this.autoResume = builder.autoResume;
        this.onTimeout = builder.onTimeout;
    }

    /**
     * 返回 {@link SandboxLifecycleConfig} 建造器。
     *
     * @return 新的建造器实例
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * 返回当 {@code onTimeout} 为 {@link SandboxOnTimeout#PAUSE} 时，是否在有新活动请求时自动恢复沙箱。
     *
     * @return 自动恢复开关，未设置时返回 {@code null}
     */
    public Boolean getAutoResume() {
        return autoResume;
    }

    /**
     * 返回沙箱空闲计时器到期后触发的动作。
     *
     * @return 超时动作枚举，未设置时返回 {@code null}
     */
    public SandboxOnTimeout getOnTimeout() {
        return onTimeout;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SandboxLifecycleConfig that)) {
            return false;
        }
        return Objects.equals(autoResume, that.autoResume) && onTimeout == that.onTimeout;
    }

    @Override
    public int hashCode() {
        return Objects.hash(autoResume, onTimeout);
    }

    @Override
    public String toString() {
        return "SandboxLifecycleConfig{" +
                "autoResume=" + autoResume +
                ", onTimeout=" + onTimeout +
                '}';
    }

    /**
     * {@link SandboxLifecycleConfig} 的建造器。
     */
    public static final class Builder {
        private Boolean autoResume;
        private SandboxOnTimeout onTimeout;

        private Builder() {
        }

        /**
         * 设置是否在收到访问请求时自动恢复已暂停沙箱。
         *
         * @param autoResume 自动恢复开关
         * @return 当前建造器
         */
        public Builder autoResume(Boolean autoResume) {
            this.autoResume = autoResume;
            return this;
        }

        /**
         * 设置空闲超时动作（{@code kill} 或 {@code pause}）。
         *
         * @param onTimeout 超时动作枚举
         * @return 当前建造器
         */
        public Builder onTimeout(SandboxOnTimeout onTimeout) {
            this.onTimeout = onTimeout;
            return this;
        }

        /**
         * 构建 {@link SandboxLifecycleConfig} 实例。
         *
         * @return 新的 {@link SandboxLifecycleConfig} 实例
         */
        public SandboxLifecycleConfig build() {
            return new SandboxLifecycleConfig(this);
        }
    }
}
