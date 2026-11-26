package io.github.fanyiqun.cubesandbox.client;

import io.github.fanyiqun.cubesandbox.exception.CubeSandboxException;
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
 * 沙箱快照领域子客户端，负责快照创建、分页列举与沙箱回滚操作。
 *
 * <p>说明：根据 CubeSandbox OpenAPI 设计，删除快照由 {@link TemplatesClient#delete(String, io.github.fanyiqun.cubesandbox.model.DeleteTemplateRequest)}
 * 配合 {@code snapshotOnly = true} 统一承担。</p>
 */
public final class SnapshotsClient {
    private final HandlersSnapshotsApi api;
    private final ApiExecutor executor;

    SnapshotsClient(HandlersSnapshotsApi api, ApiExecutor executor) {
        this.api = api;
        this.executor = executor;
    }

    /**
     * 使用默认参数为指定沙箱创建快照（{@code POST /sandboxes/{sandboxId}/snapshots}）。
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @return 创建的快照信息 {@link SnapshotInfo}
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public SnapshotInfo create(String sandboxId) {
        return create(sandboxId, CreateSnapshotRequest.builder().build());
    }

    /**
     * 为指定沙箱创建快照（{@code POST /sandboxes/{sandboxId}/snapshots}）。
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @param request   创建快照选项（如 {@code mode}、{@code backend}、{@code name}）
     * @return 创建的快照信息 {@link SnapshotInfo}
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public SnapshotInfo create(String sandboxId, CreateSnapshotRequest request) {
        requireSandboxId(sandboxId);
        return executor.execute(() -> SnapshotAdapter.fromGenerated(
                api.createSnapshot(sandboxId, SnapshotAdapter.toGenerated(request))));
    }

    /**
     * 使用默认参数分页查询快照列表（{@code GET /snapshots}）。
     *
     * @return 快照分页结果 {@link SnapshotPage}
     * @throws CubeSandboxException 当服务端返回错误或网络异常时抛出
     */
    public SnapshotPage list() {
        return list(null);
    }

    /**
     * 按可选过滤条件与分页游标查询快照列表（{@code GET /snapshots}）。
     *
     * @param request 可选查询过滤条件与分页游标（为 {@code null} 时使用默认参数）
     * @return 快照分页结果，若服务端返回 {@code x-next-token} 响应头则填充至 {@link SnapshotPage#getNextToken()}
     * @throws CubeSandboxException 当服务端返回错误或网络异常时抛出
     */
    public SnapshotPage list(ListSnapshotsRequest request) {
        String sandboxId = request != null ? request.getSandboxId() : null;
        Integer limit = request != null ? request.getLimit() : null;
        String nextToken = request != null ? request.getNextToken() : null;
        String name = request != null ? request.getName() : null;
        String backend = request != null ? request.getBackend() : null;
        return executor.execute(() -> {
            // 通过 WithHttpInfo 获取完整响应头，以便提取 x-next-token 游标
            ApiResponse<List<SnapshotListItem>> response =
                    api.listSnapshotsWithHttpInfo(sandboxId, limit, nextToken, name, backend);
            return SnapshotPage.builder()
                    .snapshots(SnapshotAdapter.fromGeneratedList(response.getData()))
                    .nextToken(SandboxAdapter.extractHeader(response.getHeaders(), "x-next-token"))
                    .build();
        });
    }

    /**
     * 将沙箱原地回滚至指定快照（{@code POST /sandboxes/{sandboxId}/rollback}）。
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @param request   回滚请求参数（包含必填的 {@code snapshotId}）
     * @return 回滚操作响应 {@link RollbackResponse}
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白或 {@code request} 为 {@code null} 时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public RollbackResponse rollback(String sandboxId, RollbackSandboxRequest request) {
        requireSandboxId(sandboxId);
        return executor.execute(() -> SnapshotAdapter.fromGenerated(
                api.rollbackSandbox(sandboxId, SnapshotAdapter.toGenerated(request))));
    }

    /**
     * 校验路径参数 {@code sandboxId} 非空且非空白。
     */
    private static void requireSandboxId(String sandboxId) {
        if (sandboxId == null || sandboxId.isBlank()) {
            throw new IllegalArgumentException("sandboxId must not be null or blank");
        }
    }
}
