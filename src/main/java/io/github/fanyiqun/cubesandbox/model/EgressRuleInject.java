package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Credential injection rule for an {@link EgressRuleAction}.
 */
public class EgressRuleInject {
    private String format;
    private String header;
    private String secret;

    /**
     * Creates an empty {@link EgressRuleInject}.
     */
    public EgressRuleInject() {
    }

    private EgressRuleInject(Builder builder) {
        this.format = builder.format;
        this.header = builder.header;
        this.secret = builder.secret;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return header value format template containing {@code ${SECRET}} */
    public String getFormat() {
        return format;
    }

    /** @return target HTTP header name */
    public String getHeader() {
        return header;
    }

    /** @return secret reference or value */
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
        return "EgressRuleInject{" +
                "format='" + format + '\'' +
                ", header='" + header + '\'' +
                ", secret='***'" +
                '}';
    }

    /** Builder for {@link EgressRuleInject}. */
    public static final class Builder {
        private String format;
        private String header;
        private String secret;

        private Builder() {
        }

        /** @param format value format template @return this builder */
        public Builder format(String format) {
            this.format = format;
            return this;
        }

        /** @param header header name @return this builder */
        public Builder header(String header) {
            this.header = header;
            return this;
        }

        /** @param secret secret reference @return this builder */
        public Builder secret(String secret) {
            this.secret = secret;
            return this;
        }

        /** @return a new {@link EgressRuleInject} */
        public EgressRuleInject build() {
            return new EgressRuleInject(this);
        }
    }
}
