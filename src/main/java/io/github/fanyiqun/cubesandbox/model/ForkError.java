package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * 批量分叉响应 {@link ForkResult} 中单个分叉实例失败时的错误详情。
 */
public class ForkError {
    private Integer code;
    private String message;

    /**
     * 创建空的 {@link ForkError} 实例。
     */
    public ForkError() {
    }

    private ForkError(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return CubeMaster 返回的业务错误码 */
    public Integer getCode() {
        return code;
    }

    /** @return 错误详情描述 */
    public String getMessage() {
        return message;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ForkError that)) {
            return false;
        }
        return Objects.equals(code, that.code) && Objects.equals(message, that.message);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, message);
    }

    @Override
    public String toString() {
        return "ForkError{code=" + code + ", message='" + message + "'}";
    }

    /** {@link ForkError} 的建造器。 */
    public static final class Builder {
        private Integer code;
        private String message;

        private Builder() {
        }

        /**
         * @param code 业务错误码
         * @return 当前建造器
         */
        public Builder code(Integer code) {
            this.code = code;
            return this;
        }

        /**
         * @param message 错误信息
         * @return 当前建造器
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /** @return 新的 {@link ForkError} 实例 */
        public ForkError build() {
            return new ForkError(this);
        }
    }
}
