package io.github.fanyiqun.cubesandbox.exception;

/**
 * Unified runtime exception thrown by the CubeSandbox SDK for API, transport, and configuration errors.
 *
 * <p>When the server returns an {@code ApiError} payload, {@link #getStatusCode()}, {@link #getErrorCode()},
 * and {@link #getMessage()} are populated accordingly. For HTTP {@code 503 Service Unavailable} responses
 * carrying a {@code Retry-After} header, {@link #getRetryAfterSeconds()} exposes the server-suggested delay.</p>
 */
public class CubeSandboxException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    private final int statusCode;
    private final Integer errorCode;
    private final Long retryAfterSeconds;
    private final String responseBody;

    /**
     * Creates an exception with only a detail message.
     *
     * @param message detail message
     */
    public CubeSandboxException(String message) {
        super(message);
        this.statusCode = 0;
        this.errorCode = null;
        this.retryAfterSeconds = null;
        this.responseBody = null;
    }

    /**
     * Creates an exception with a detail message and underlying cause.
     *
     * @param message detail message
     * @param cause underlying cause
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
     * Returns a new builder for {@link CubeSandboxException}.
     *
     * @return a new builder instance
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns the HTTP status code, or {@code 0} if the failure occurred before receiving an HTTP response.
     *
     * @return HTTP status code or {@code 0}
     */
    public int getStatusCode() {
        return statusCode;
    }

    /**
     * Returns the application error code parsed from the server {@code ApiError} payload, if available.
     *
     * @return error code, or {@code null} if unavailable
     */
    public Integer getErrorCode() {
        return errorCode;
    }

    /**
     * Returns the parsed {@code Retry-After} delay in seconds if provided by the server.
     *
     * @return retry-after seconds, or {@code null} if not present
     */
    public Long getRetryAfterSeconds() {
        return retryAfterSeconds;
    }

    /**
     * Returns the raw HTTP error response body, if available.
     *
     * @return raw response body, or {@code null}
     */
    public String getResponseBody() {
        return responseBody;
    }

    /**
     * Builder for {@link CubeSandboxException}.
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
         * Sets the HTTP status code.
         *
         * @param statusCode HTTP status code
         * @return this builder
         */
        public Builder statusCode(int statusCode) {
            this.statusCode = statusCode;
            return this;
        }

        /**
         * Sets the server application error code.
         *
         * @param errorCode application error code
         * @return this builder
         */
        public Builder errorCode(Integer errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * Sets the exception message.
         *
         * @param message detail message
         * @return this builder
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * Sets the {@code Retry-After} value in seconds.
         *
         * @param retryAfterSeconds retry delay in seconds
         * @return this builder
         */
        public Builder retryAfterSeconds(Long retryAfterSeconds) {
            this.retryAfterSeconds = retryAfterSeconds;
            return this;
        }

        /**
         * Sets the raw HTTP response body.
         *
         * @param responseBody raw response body
         * @return this builder
         */
        public Builder responseBody(String responseBody) {
            this.responseBody = responseBody;
            return this;
        }

        /**
         * Sets the underlying cause.
         *
         * @param cause underlying cause
         * @return this builder
         */
        public Builder cause(Throwable cause) {
            this.cause = cause;
            return this;
        }

        /**
         * Builds the {@link CubeSandboxException}.
         *
         * @return a new {@link CubeSandboxException}
         */
        public CubeSandboxException build() {
            return new CubeSandboxException(this);
        }
    }
}
