package io.github.fanyiqun.cubesandbox.exception;

/**
 * CubeSandbox SDK 统一运行时异常，用于封装 API 业务错误、网络传输异常与客户端调用失败。
 *
 * <p>当服务端返回 {@code ApiError} 载荷时，{@link #getStatusCode()}、{@link #getErrorCode()} 与
 * {@link #getMessage()} 会被自动填充为服务端返回的对应字段；当服务端返回 HTTP {@code 503 Service Unavailable}
 * 且携带 {@code Retry-After} 响应头时，{@link #getRetryAfterSeconds()} 会暴露解析后的建议等待秒数。</p>
 */
public class CubeSandboxException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    /** HTTP 状态码；若在收到响应前发生本地网络/中断异常则为 {@code 0}。 */
    private final int statusCode;
    /** 服务端 {@code ApiError.code} 业务错误码（无结构化错误体时为 {@code null}）。 */
    private final Integer errorCode;
    /** 解析自 {@code Retry-After} 响应头的建议重试等待秒数（无此响应头时为 {@code null}）。 */
    private final Long retryAfterSeconds;
    /** 服务端返回的原始 HTTP 响应体文本（无响应体时为 {@code null}）。 */
    private final String responseBody;

    /**
     * 仅使用错误描述构造异常（默认 {@code statusCode = 0}）。
     *
     * @param message 错误描述信息
     */
    public CubeSandboxException(String message) {
        super(message);
        this.statusCode = 0;
        this.errorCode = null;
        this.retryAfterSeconds = null;
        this.responseBody = null;
    }

    /**
     * 使用错误描述与底层原因构造异常（默认 {@code statusCode = 0}）。
     *
     * @param message 错误描述信息
     * @param cause   底层原因异常
     */
    public CubeSandboxException(String message, Throwable cause) {
        super(message, cause);
        this.statusCode = 0;
        this.errorCode = null;
        this.retryAfterSeconds = null;
        this.responseBody = null;
    }

    private CubeSandboxException(Builder builder) {
        super(builder.message, builder.cause);
        this.statusCode = builder.statusCode;
        this.errorCode = builder.errorCode;
        this.retryAfterSeconds = builder.retryAfterSeconds;
        this.responseBody = builder.responseBody;
    }

    /**
     * 返回用于构建 {@link CubeSandboxException} 的流式建造器。
     *
     * @return 新的建造器实例
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * 返回 HTTP 状态码；若请求尚未收到服务端响应（如连接超时、DNS 失败或重试被中断），则返回 {@code 0}。
     *
     * @return HTTP 状态码，或 {@code 0}
     */
    public int getStatusCode() {
        return statusCode;
    }

    /**
     * 返回从服务端 {@code ApiError} 响应体中解析出的业务错误码（若存在）。
     *
     * @return 业务错误码，不可用时返回 {@code null}
     */
    public Integer getErrorCode() {
        return errorCode;
    }

    /**
     * 返回从服务端 {@code Retry-After} 响应头中解析出的建议重试等待秒数。
     *
     * @return 建议重试秒数，未提供或格式无效时返回 {@code null}
     */
    public Long getRetryAfterSeconds() {
        return retryAfterSeconds;
    }

    /**
     * 返回原始 HTTP 错误响应体字符串，便于排查非标准错误载荷。
     *
     * @return 原始响应体，无响应体时返回 {@code null}
     */
    public String getResponseBody() {
        return responseBody;
    }

    /**
     * {@link CubeSandboxException} 的建造器。
     */
    public static final class Builder {
        private int statusCode;
        private Integer errorCode;
        private String message;
        private Long retryAfterSeconds;
        private String responseBody;
        private Throwable cause;

        private Builder() {
        }

        /**
         * 设置 HTTP 状态码。
         *
         * @param statusCode HTTP 状态码（无 HTTP 响应时传入 {@code 0}）
         * @return 当前建造器
         */
        public Builder statusCode(int statusCode) {
            this.statusCode = statusCode;
            return this;
        }

        /**
         * 设置服务端业务错误码。
         *
         * @param errorCode 业务错误码
         * @return 当前建造器
         */
        public Builder errorCode(Integer errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * 设置异常描述信息。
         *
         * @param message 错误描述信息
         * @return 当前建造器
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * 设置 {@code Retry-After} 建议等待秒数。
         *
         * @param retryAfterSeconds 重试等待秒数
         * @return 当前建造器
         */
        public Builder retryAfterSeconds(Long retryAfterSeconds) {
            this.retryAfterSeconds = retryAfterSeconds;
            return this;
        }

        /**
         * 设置原始 HTTP 错误响应体。
         *
         * @param responseBody 原始响应体字符串
         * @return 当前建造器
         */
        public Builder responseBody(String responseBody) {
            this.responseBody = responseBody;
            return this;
        }

        /**
         * 设置底层原因异常。
         *
         * @param cause 底层原因异常
         * @return 当前建造器
         */
        public Builder cause(Throwable cause) {
            this.cause = cause;
            return this;
        }

        /**
         * 构建 {@link CubeSandboxException} 实例。
         *
         * @return 新的 {@link CubeSandboxException} 实例
         */
        public CubeSandboxException build() {
            return new CubeSandboxException(this);
        }
    }
}
