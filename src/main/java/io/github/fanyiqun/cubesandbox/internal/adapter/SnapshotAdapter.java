package io.github.fanyiqun.cubesandbox.internal.adapter;

import io.github.fanyiqun.cubesandbox.internal.generated.model.CreateSnapshotRequest;
import io.github.fanyiqun.cubesandbox.internal.generated.model.RollbackRequest;
import io.github.fanyiqun.cubesandbox.internal.generated.model.RollbackResponse;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SnapshotInfo;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SnapshotListItem;
import io.github.fanyiqun.cubesandbox.model.RollbackSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.SnapshotMode;

import java.util.Collections;
import java.util.List;

/**
 * Converts between public snapshot DTOs and generated OpenAPI models.
 */
public final class SnapshotAdapter {
    private SnapshotAdapter() {
    }

    public static CreateSnapshotRequest toGenerated(io.github.fanyiqun.cubesandbox.model.CreateSnapshotRequest src) {
        CreateSnapshotRequest target = new CreateSnapshotRequest();
        if (src == null) {
            return target;
        }
        if (src.getBackend() != null) {
            target.setBackend(src.getBackend());
        }
        if (src.getKeepMemory() != null) {
            target.setKeepMemory(src.getKeepMemory());
        }
        if (src.getMemory() != null) {
            target.setMemory(src.getMemory());
        }
        if (src.getMode() != null) {
            target.setMode(src.getMode());
        }
        if (src.getName() != null) {
            target.setName(src.getName());
        }
        return target;
    }

    public static RollbackRequest toGenerated(RollbackSandboxRequest src) {
        if (src == null) {
            throw new IllegalArgumentException("RollbackSandboxRequest must not be null");
        }
        RollbackRequest target = new RollbackRequest();
        target.setSnapshotID(src.getSnapshotId());
        if (src.getBackend() != null) {
            target.setBackend(src.getBackend());
        }
        return target;
    }

    public static io.github.fanyiqun.cubesandbox.model.SnapshotInfo fromGenerated(SnapshotInfo src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.SnapshotInfo.builder()
                .snapshotId(src.getSnapshotID())
                .names(src.getNames())
                .mode(src.getMode() == null ? null : SnapshotMode.fromValue(src.getMode().getValue()))
                .backend(src.getBackend())
                .remoteStatus(src.getRemoteStatus())
                .build();
    }

    public static io.github.fanyiqun.cubesandbox.model.SnapshotListItem fromGenerated(SnapshotListItem src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.SnapshotListItem.builder()
                .snapshotId(src.getSnapshotID())
                .names(src.getNames())
                .status(src.getStatus())
                .mode(src.getMode() == null ? null : SnapshotMode.fromValue(src.getMode().getValue()))
                .backend(src.getBackend())
                .originSandboxId(src.getOriginSandboxID())
                .remoteStatus(src.getRemoteStatus())
                .createdAt(src.getCreatedAt())
                .updatedAt(src.getUpdatedAt())
                .build();
    }

    public static List<io.github.fanyiqun.cubesandbox.model.SnapshotListItem> fromGeneratedList(List<SnapshotListItem> src) {
        if (src == null) {
            return Collections.emptyList();
        }
        return src.stream().map(SnapshotAdapter::fromGenerated).toList();
    }

    public static io.github.fanyiqun.cubesandbox.model.RollbackResponse fromGenerated(RollbackResponse src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.RollbackResponse.builder()
                .operationId(src.getOperationID())
                .sandboxId(src.getSandboxID())
                .snapshotId(src.getSnapshotID())
                .status(src.getStatus())
                .build();
    }
}
