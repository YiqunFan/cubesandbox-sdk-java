package io.github.yiqunfan.cubesandbox.model;

import java.util.Objects;

/**
 * {@code POST /sandboxes/{sandboxId}/fork} 批量分叉结果中的单项条目。
 *
 * <p>由于批量分叉支持部分成功，每个元素要么通过 {@link #getSandbox()} 携带新建沙箱信息，
 * 要么通过 {@link #getError()} 携带失败原因；可直接调用 {@link #isSuccess()} 判断单项状态。</p>
 */
public class ForkResult {
    private Sandbox sandbox;
    private ForkError error;

    /**
     * 创建空的 {@link ForkResult} 实例。
     */
    public ForkResult() {
    }

    private ForkResult(Builder builder) {
        this.sandbox = builder.sandbox;
        this.error = builder.error;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 分叉成功时的沙箱连接信息；若该项失败则返回 {@code null} */
    public Sandbox getSandbox() {
        return sandbox;
    }

    /** @return 分叉失败时的错误信息；若该项成功则返回 {@code null} */
    public ForkError getError() {
        return error;
    }

    /** @return 当 {@link #getSandbox()} 非空且 {@link #getError()} 为空时返回 {@code true} */
    public boolean isSuccess() {
        return sandbox != null && error == null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ForkResult that)) {
            return false;
        }
        return Objects.equals(sandbox, that.sandbox) && Objects.equals(error, that.error);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sandbox, error);
    }

    @Override
    public String toString() {
        return "ForkResult{sandbox=" + sandbox + ", error=" + error + '}';
    }

    /** {@link ForkResult} 的建造器。 */
    public static final class Builder {
        private Sandbox sandbox;
        private ForkError error;

        private Builder() {
        }

        /**
         * @param sandbox 分叉成功的沙箱
         * @return 当前建造器
         */
        public Builder sandbox(Sandbox sandbox) {
            this.sandbox = sandbox;
            return this;
        }

        /**
         * @param error 分叉失败的错误信息
         * @return 当前建造器
         */
        public Builder error(ForkError error) {
            this.error = error;
            return this;
        }

        /** @return 新的 {@link ForkResult} 实例 */
        public ForkResult build() {
            return new ForkResult(this);
        }
    }
}
