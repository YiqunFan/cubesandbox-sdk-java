package io.github.fanyiqun.cubesandbox.client;

import io.github.fanyiqun.cubesandbox.internal.adapter.ApiExecutor;
import io.github.fanyiqun.cubesandbox.internal.adapter.SandboxAdapter;
import io.github.fanyiqun.cubesandbox.internal.adapter.SnapshotAdapter;
import io.github.fanyiqun.cubesandbox.internal.generated.api.HandlersSnapshotsApi;
import io.github.fanyiqun.cubesandbox.internal.generated.invoker.ApiResponse;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SnapshotListItem;
import io.github.fanyiqun.cubesandbox.model.CreateSnapshotRequest;
import io.github.fanyiqun.cubesandbox.model.ListSnapshotsRequest;
import io.github.fanyiqun.cubesandbox.model.RollbackResponse;
import io.github.fanyiqun.cubesandbox.model.RollbackSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.SnapshotInfo;
import io.github.fanyiqun.cubesandbox.model.SnapshotPage;

import java.util.List;

/**
 * Sub-client for sandbox snapshot creation, listing, and rollback endpoints.
 *
 * <p>Note: Deleting a snapshot is served by {@link TemplatesClient#delete(String, io.github.fanyiqun.cubesandbox.model.DeleteTemplateRequest)}
 * with {@code snapshotOnly = true}.</p>
 */
public final class SnapshotsClient {
    private final HandlersSnapshotsApi api;
    private final ApiExecutor executor;

    SnapshotsClient(HandlersSnapshotsApi api, ApiExecutor executor) {
        this.api = api;
        this.executor = executor;
    }

    /**
     * Captures a snapshot of a sandbox with default parameters ({@code POST /sandboxes/{sandboxId}/snapshots}).
     *
     * @param sandboxId sandbox identifier
     * @return created snapshot info
     */
    public SnapshotInfo create(String sandboxId) {
        return create(sandboxId, CreateSnapshotRequest.builder().build());
    }

    /**
     * Captures a snapshot of a sandbox ({@code POST /sandboxes/{sandboxId}/snapshots}).
     *
     * @param sandboxId sandbox identifier
     * @param request snapshot capture options
     * @return created snapshot info
     */
    public SnapshotInfo create(String sandboxId, CreateSnapshotRequest request) {
        requireSandboxId(sandboxId);
        return executor.execute(() -> SnapshotAdapter.fromGenerated(
                api.createSnapshot(sandboxId, SnapshotAdapter.toGenerated(request))));
    }

    /**
     * Lists snapshots with default query parameters ({@code GET /snapshots}).
     *
     * @return paginated snapshot response
     */
    public SnapshotPage list() {
        return list(null);
    }

    /**
     * Lists snapshots with optional filtering and pagination ({@code GET /snapshots}).
     *
     * @param request optional filters and pagination cursor
     * @return paginated snapshot response including {@code nextToken} if returned in {@code x-next-token}
     */
    public SnapshotPage list(ListSnapshotsRequest request) {
        String sandboxId = request != null ? request.getSandboxId() : null;
        Integer limit = request != null ? request.getLimit() : null;
        String nextToken = request != null ? request.getNextToken() : null;
        String name = request != null ? request.getName() : null;
        String backend = request != null ? request.getBackend() : null;
        return executor.execute(() -> {
            ApiResponse<List<SnapshotListItem>> response =
                    api.listSnapshotsWithHttpInfo(sandboxId, limit, nextToken, name, backend);
            return SnapshotPage.builder()
                    .snapshots(SnapshotAdapter.fromGeneratedList(response.getData()))
                    .nextToken(SandboxAdapter.extractHeader(response.getHeaders(), "x-next-token"))
                    .build();
        });
    }

    /**
     * Rolls back a sandbox to a previously captured snapshot ({@code POST /sandboxes/{sandboxId}/rollback}).
     *
     * @param sandboxId sandbox identifier
     * @param request rollback parameters
     * @return rollback operation result
     */
    public RollbackResponse rollback(String sandboxId, RollbackSandboxRequest request) {
        requireSandboxId(sandboxId);
        return executor.execute(() -> SnapshotAdapter.fromGenerated(
                api.rollbackSandbox(sandboxId, SnapshotAdapter.toGenerated(request))));
    }

    private static void requireSandboxId(String sandboxId) {
        if (sandboxId == null || sandboxId.isBlank()) {
            throw new IllegalArgumentException("sandboxId must not be null or blank");
        }
    }
}
