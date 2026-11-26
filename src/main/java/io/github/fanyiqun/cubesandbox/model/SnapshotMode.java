package io.github.fanyiqun.cubesandbox.model;

/**
 * 快照制品持久化模式枚举。
 */
public enum SnapshotMode {
    /** 全量快照，同时包含运行内存与文件系统状态。 */
    FULL("full"),
    /** 仅保存文件系统快照，不含运行内存状态。 */
    FS_ONLY("fs-only");

    private final String value;

    SnapshotMode(String value) {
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
     * 根据协议线格式字符串解析对应的 {@link SnapshotMode} 枚举常量。
     *
     * @param value 线格式字符串（允许为 {@code null}）
     * @return 匹配的枚举常量；当 {@code value} 为 {@code null} 时返回 {@code null}
     * @throws IllegalArgumentException 当传入未知模式字符串时抛出
     */
    public static SnapshotMode fromValue(String value) {
        if (value == null) {
            return null;
        }
        for (SnapshotMode mode : values()) {
            if (mode.value.equals(value)) {
                return mode;
            }
        }
        throw new IllegalArgumentException("Unexpected SnapshotMode value: " + value);
    }

    @Override
    public String toString() {
        return value;
    }
}
