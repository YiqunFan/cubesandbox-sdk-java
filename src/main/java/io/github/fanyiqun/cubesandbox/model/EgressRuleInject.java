package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * {@link EgressRuleAction} 中的出站 HTTP 请求头凭据注入规则。
 */
public class EgressRuleInject {
    private String format;
    private String header;
    private String secret;

    /**
     * 创建空的 {@link EgressRuleInject} 实例。
     */
    public EgressRuleInject() {
    }

    private EgressRuleInject(Builder builder) {
        this.format = builder.format;
        this.header = builder.header;
        this.secret = builder.secret;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 包含 {@code ${SECRET}} 占位符的请求头值格式模板（如 {@code Bearer ${SECRET}}） */
    public String getFormat() {
        return format;
    }

    /** @return 需要注入的目标 HTTP 请求头名称 */
    public String getHeader() {
        return header;
    }

    /** @return 密钥名称引用或原始密钥值 */
    public String getSecret() {
        return secret;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EgressRuleInject that)) {
            return false;
        }
        return Objects.equals(format, that.format)
                && Objects.equals(header, that.header)
                && Objects.equals(secret, that.secret);
    }

    @Override
    public int hashCode() {
        return Objects.hash(format, header, secret);
    }

    @Override
    public String toString() {
        // 脱敏输出 secret，避免日志意外泄露敏感凭据
        return "EgressRuleInject{" +
                "format='" + format + '\'' +
                ", header='" + header + '\'' +
                ", secret='***'" +
                '}';
    }

    /** {@link EgressRuleInject} 的建造器。 */
    public static final class Builder {
        private String format;
        private String header;
        private String secret;

        private Builder() {
        }

        /**
         * @param format 值格式模板
         * @return 当前建造器
         */
        public Builder format(String format) {
            this.format = format;
            return this;
        }

        /**
         * @param header 目标请求头名称
         * @return 当前建造器
         */
        public Builder header(String header) {
            this.header = header;
            return this;
        }

        /**
         * @param secret 密钥引用或值
         * @return 当前建造器
         */
        public Builder secret(String secret) {
            this.secret = secret;
            return this;
        }

        /** @return 新的 {@link EgressRuleInject} 实例 */
        public EgressRuleInject build() {
            return new EgressRuleInject(this);
        }
    }
}
