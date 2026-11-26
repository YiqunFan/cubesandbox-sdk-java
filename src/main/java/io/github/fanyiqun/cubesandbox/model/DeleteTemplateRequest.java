package io.github.fanyiqun.cubesandbox.model;

import java.util.Objects;

/**
 * Query options for deleting a template or snapshot via {@code DELETE /templates/{templateId}}.
 */
public class DeleteTemplateRequest {
    private String instanceType;
    private Boolean sync;
    private Boolean snapshotOnly;

    /**
     * Creates an empty {@link DeleteTemplateRequest}.
     */
    public DeleteTemplateRequest() {
    }

    private DeleteTemplateRequest(Builder builder) {
        this.instanceType = builder.instanceType;
        this.sync = builder.sync;
        this.snapshotOnly = builder.snapshotOnly;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return CubeMaster instance type filter */
    public String getInstanceType() {
        return instanceType;
    }

    /** @return whether to wait for deletion completion before returning */
    public Boolean getSync() {
        return sync;
    }

    /** @return whether to match snapshots only and never delete a template */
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

    /** Builder for {@link DeleteTemplateRequest}. */
    public static final class Builder {
        private String instanceType;
        private Boolean sync;
        private Boolean snapshotOnly;

        private Builder() {
        }

        /** @param instanceType instance type filter @return this builder */
        public Builder instanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }

        /** @param sync wait synchronously for completion @return this builder */
        public Builder sync(Boolean sync) {
            this.sync = sync;
            return this;
        }

        /** @param snapshotOnly only match snapshots @return this builder */
        public Builder snapshotOnly(Boolean snapshotOnly) {
            this.snapshotOnly = snapshotOnly;
            return this;
        }

        /** @return a new {@link DeleteTemplateRequest} */
        public DeleteTemplateRequest build() {
            return new DeleteTemplateRequest(this);
        }
    }
}
