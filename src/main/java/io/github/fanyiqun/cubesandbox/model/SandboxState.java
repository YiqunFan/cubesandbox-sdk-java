package io.github.fanyiqun.cubesandbox.model;

/**
 * 沙箱生命周期状态枚举。
 */
public enum SandboxState {
    /** 运行中且就绪。 */
    RUNNING("running"),
    /** 已暂停（内存/磁盘状态已冻结保存）。 */
    PAUSED("paused"),
    /** 正在暂停转换中（Cube 原生中间状态）。 */
    PAUSING("pausing"),
    /** 未知、已停止或异常状态。 */
    UNKNOWN("unknown");

    private final String value;

    SandboxState(String value) {
        this.value = value;
    }

    /**
     * 返回协议线格式中的状态字符串。
     *
     * @return 线格式枚举值
     */
    public String getValue() {
        return value;
    }

    /**
     * 根据协议线格式字符串解析对应的 {@link SandboxState} 枚举常量。
     *
     * @param value 线格式字符串（允许为 {@code null}）
     * @return 匹配的 {@link SandboxState}；当 {@code value} 为 {@code null} 时返回 {@code null}
     * @throws IllegalArgumentException 当传入未知状态值时抛出
     */
    public static SandboxState fromValue(String value) {
        if (value == null) {
            return null;
        }
        for (SandboxState state : values()) {
            if (state.value.equals(value)) {
                return state;
            }
        }
        throw new IllegalArgumentException("Unexpected SandboxState value: " + value);
    }

    @Override
    public String toString() {
        return value;
    }
}
