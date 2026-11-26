package io.github.yiqunfan.cubesandbox.model;

/**
 * 沙箱空闲超时到期后服务端执行的生命周期动作枚举。
 */
public enum SandboxOnTimeout {
    /** 超时后直接销毁并删除沙箱。 */
    KILL("kill"),
    /** 超时后自动暂停沙箱而非销毁。 */
    PAUSE("pause");

    private final String value;

    SandboxOnTimeout(String value) {
        this.value = value;
    }

    /**
     * 返回协议线格式字符串。
     *
     * @return 线格式枚举值
     */
    public String getValue() {
        return value;
    }

    /**
     * 根据协议线格式字符串解析对应的 {@link SandboxOnTimeout} 枚举常量。
     *
     * @param value 线格式字符串（允许为 {@code null}）
     * @return 匹配的枚举常量；当 {@code value} 为 {@code null} 时返回 {@code null}
     * @throws IllegalArgumentException 当传入未知枚举值时抛出
     */
    public static SandboxOnTimeout fromValue(String value) {
        if (value == null) {
            return null;
        }
        for (SandboxOnTimeout v : values()) {
            if (v.value.equals(value)) {
                return v;
            }
        }
        throw new IllegalArgumentException("Unexpected SandboxOnTimeout value: " + value);
    }

    @Override
    public String toString() {
        return value;
    }
}
