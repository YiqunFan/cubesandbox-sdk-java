package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * {@code DELETE /templates/{templateId}} 删除模板或快照时的查询参数选项。
 */
public class DeleteTemplateRequest {
    private String instanceType;
    private Boolean sync;
    private Boolean snapshotOnly;

    /**
     * 创建空的 {@link DeleteTemplateRequest} 实例。
     */
    public DeleteTemplateRequest() {
    }

    private DeleteTemplateRequest(Builder builder) {
        this.instanceType = builder.instanceType;
        this.sync = builder.sync;
        this.snapshotOnly = builder.snapshotOnly;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return CubeMaster 实例类型过滤条件 */
    public String getInstanceType() {
        return instanceType;
    }

    /** @return 是否同步阻塞等待清理完成后再返回 */
    public Boolean getSync() {
        return sync;
    }

    /** @return 是否仅匹配快照（为 {@code true} 时绝不误删模板） */
    public Boolean getSnapshotOnly() {
        return snapshotOnly;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DeleteTemplateRequest that)) {
            return false;
        }
        return Objects.equals(instanceType, that.instanceType)
                && Objects.equals(sync, that.sync)
                && Objects.equals(snapshotOnly, that.snapshotOnly);
    }

    @Override
    public int hashCode() {
        return Objects.hash(instanceType, sync, snapshotOnly);
    }

    @Override
    public String toString() {
        return "DeleteTemplateRequest{" +
                "instanceType='" + instanceType + '\'' +
                ", sync=" + sync +
                ", snapshotOnly=" + snapshotOnly +
                '}';
    }

    /** {@link DeleteTemplateRequest} 的建造器。 */
    public static final class Builder {
        private String instanceType;
        private Boolean sync;
        private Boolean snapshotOnly;

        private Builder() {
        }

        /**
         * @param instanceType 实例类型过滤
         * @return 当前建造器
         */
        public Builder instanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }

        /**
         * @param sync 是否同步等待删除完成
         * @return 当前建造器
         */
        public Builder sync(Boolean sync) {
            this.sync = sync;
            return this;
        }

        /**
         * @param snapshotOnly 是否仅允许删除快照
         * @return 当前建造器
         */
        public Builder snapshotOnly(Boolean snapshotOnly) {
            this.snapshotOnly = snapshotOnly;
            return this;
        }

        /** @return 新的 {@link DeleteTemplateRequest} 实例 */
        public DeleteTemplateRequest build() {
            return new DeleteTemplateRequest(this);
        }
    }
}
