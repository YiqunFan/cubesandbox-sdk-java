package io.github.yiqunfan.cubesandbox.client;

import io.github.yiqunfan.cubesandbox.exception.CubeSandboxException;
import io.github.yiqunfan.cubesandbox.internal.adapter.ApiExecutor;
import io.github.yiqunfan.cubesandbox.internal.adapter.SandboxAdapter;
import io.github.yiqunfan.cubesandbox.internal.generated.api.HandlersSandboxesApi;
import io.github.yiqunfan.cubesandbox.internal.generated.invoker.ApiResponse;
import io.github.yiqunfan.cubesandbox.model.ConnectSandboxRequest;
import io.github.yiqunfan.cubesandbox.model.ConnectSandboxV2Request;
import io.github.yiqunfan.cubesandbox.model.CreateSandboxRequest;
import io.github.yiqunfan.cubesandbox.model.CreateSandboxV2Request;
import io.github.yiqunfan.cubesandbox.model.ForkResult;
import io.github.yiqunfan.cubesandbox.model.ForkSandboxRequest;
import io.github.yiqunfan.cubesandbox.model.GetSandboxLogsRequest;
import io.github.yiqunfan.cubesandbox.model.GetSandboxLogsV2Request;
import io.github.yiqunfan.cubesandbox.model.ListSandboxesV2Request;
import io.github.yiqunfan.cubesandbox.model.ListedSandbox;
import io.github.yiqunfan.cubesandbox.model.RefreshSandboxRequest;
import io.github.yiqunfan.cubesandbox.model.ResumeSandboxRequest;
import io.github.yiqunfan.cubesandbox.model.Sandbox;
import io.github.yiqunfan.cubesandbox.model.SandboxDetail;
import io.github.yiqunfan.cubesandbox.model.SandboxLogs;
import io.github.yiqunfan.cubesandbox.model.SandboxLogsV2Response;
import io.github.yiqunfan.cubesandbox.model.SandboxPage;
import io.github.yiqunfan.cubesandbox.model.SetSandboxTimeoutRequest;
import io.github.yiqunfan.cubesandbox.model.UpdateSandboxNetworkRequest;

import java.util.List;

/**
 * 沙箱生命周期管理子客户端，涵盖沙箱创建、查询、连接/恢复、分叉、网络策略、暂停、续期、销毁及日志查询等全部接口。
 */
public final class SandboxesClient {
    private final HandlersSandboxesApi api;
    private final ApiExecutor executor;

    SandboxesClient(HandlersSandboxesApi api, ApiExecutor executor) {
        this.api = api;
        this.executor = executor;
    }

    /**
     * 列出全部沙箱，不按元数据过滤（{@code GET /sandboxes}）。
     *
     * @return 所有状态的沙箱摘要列表
     * @throws CubeSandboxException 当服务端返回错误或网络异常时抛出
     */
    public List<ListedSandbox> list() {
        return list(null);
    }

    /**
     * 按可选元数据过滤条件列出沙箱（{@code GET /sandboxes}）。
     *
     * @param metadata 可选元数据过滤表达式（例如 {@code key=value}，多条件用 {@code &} 拼接）；为 {@code null} 时返回全部
     * @return 匹配的沙箱摘要列表
     * @throws CubeSandboxException 当服务端返回错误或网络异常时抛出
     */
    public List<ListedSandbox> list(String metadata) {
        return executor.execute(() -> SandboxAdapter.fromGeneratedListed(api.listSandboxes(metadata)));
    }

    /**
     * 使用默认参数通过 V2 分页接口查询沙箱列表（{@code GET /v2/sandboxes}）。
     *
     * @return 沙箱分页结果 {@link SandboxPage}
     * @throws CubeSandboxException 当服务端返回错误或网络异常时抛出
     */
    public SandboxPage listV2() {
        return listV2(null);
    }

    /**
     * 通过 V2 分页接口按条件查询沙箱列表（{@code GET /v2/sandboxes}）。
     *
     * @param request 可选查询过滤条件与分页游标（为 {@code null} 时使用服务端默认分页参数）
     * @return 沙箱分页结果，其中 {@code nextToken} 提取自响应头 {@code x-next-token}
     * @throws CubeSandboxException 当服务端返回错误或网络异常时抛出
     */
    public SandboxPage listV2(ListSandboxesV2Request request) {
        String metadata = request != null ? request.getMetadata() : null;
        String state = request != null ? request.getState() : null;
        String nextToken = request != null ? request.getNextToken() : null;
        Integer limit = request != null ? request.getLimit() : null;
        return executor.execute(() -> {
            // 使用 WithHttpInfo 保留响应头，以便提取 x-next-token 分页游标
            ApiResponse<List<io.github.yiqunfan.cubesandbox.internal.generated.model.ListedSandbox>> response =
                    api.listSandboxesV2WithHttpInfo(metadata, state, nextToken, limit);
            return SandboxPage.builder()
                    .sandboxes(SandboxAdapter.fromGeneratedListed(response.getData()))
                    .nextToken(SandboxAdapter.extractHeader(response.getHeaders(), "x-next-token"))
                    .build();
        });
    }

    /**
     * 创建新沙箱（{@code POST /sandboxes}）。
     *
     * @param request 创建沙箱请求参数（不可为 {@code null}）
     * @return 新建沙箱的连接信息
     * @throws IllegalArgumentException 当 {@code request} 为 {@code null} 时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public Sandbox create(CreateSandboxRequest request) {
        return executor.execute(() -> SandboxAdapter.fromGenerated(api.createSandbox(SandboxAdapter.toGenerated(request))));
    }

    /**
     * 通过 V2 接口创建新沙箱（{@code POST /v2/sandboxes}）。
     *
     * @param request V2 创建沙箱请求参数（不可为 {@code null}，支持 {@code autoPauseMemory}）
     * @return 新建沙箱的连接信息
     * @throws IllegalArgumentException 当 {@code request} 为 {@code null} 时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public Sandbox createV2(CreateSandboxV2Request request) {
        return executor.execute(() -> SandboxAdapter.fromGenerated(api.createSandboxV2(SandboxAdapter.toGenerated(request))));
    }

    /**
     * 获取指定沙箱的详细信息（{@code GET /sandboxes/{sandboxId}}）。
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @return 沙箱完整详情
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当沙箱不存在或请求失败时抛出
     */
    public SandboxDetail get(String sandboxId) {
        requireSandboxId(sandboxId);
        return executor.execute(() -> SandboxAdapter.fromGenerated(api.getSandbox(sandboxId)));
    }

    /**
     * 强制销毁并删除指定沙箱（{@code DELETE /sandboxes/{sandboxId}}）。
     *
     * <p>若沙箱正处于状态转换期，服务端可能返回 {@code 503 Service Unavailable} 并携带
     * {@code Retry-After} 响应头，客户端将按照 {@link RetryPolicy} 自动退避重试。</p>
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当重试耗尽或服务端返回其他错误时抛出
     */
    public void kill(String sandboxId) {
        requireSandboxId(sandboxId);
        executor.executeVoid(() -> api.killSandbox(sandboxId));
    }

    /**
     * 使用默认参数连接（或唤醒已暂停的）沙箱（{@code POST /sandboxes/{sandboxId}/connect}）。
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @return 沙箱连接信息
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当重试耗尽或请求失败时抛出
     */
    public Sandbox connect(String sandboxId) {
        return connect(sandboxId, ConnectSandboxRequest.builder().build());
    }

    /**
     * 连接（或唤醒已暂停的）沙箱（{@code POST /sandboxes/{sandboxId}/connect}）。
     *
     * <p>当服务端返回 {@code 503 Service Unavailable} 且携带 {@code Retry-After} 响应头时，
     * 客户端将自动按策略重试。</p>
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @param request   连接参数（如空闲超时时间 {@code timeout}）
     * @return 沙箱连接信息
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当重试耗尽或请求失败时抛出
     */
    public Sandbox connect(String sandboxId, ConnectSandboxRequest request) {
        requireSandboxId(sandboxId);
        return executor.execute(() -> SandboxAdapter.fromGenerated(
                api.connectSandbox(sandboxId, SandboxAdapter.toGenerated(request))));
    }

    /**
     * 使用默认参数通过 V2 接口连接（或唤醒）沙箱（{@code POST /v2/sandboxes/{sandboxId}/connect}）。
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @return 沙箱连接信息
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当重试耗尽或请求失败时抛出
     */
    public Sandbox connectV2(String sandboxId) {
        return connectV2(sandboxId, ConnectSandboxV2Request.builder().build());
    }

    /**
     * 通过 V2 接口连接（或唤醒）沙箱（{@code POST /v2/sandboxes/{sandboxId}/connect}）。
     *
     * <p>当服务端返回 {@code 503 Service Unavailable} 且携带 {@code Retry-After} 响应头时，
     * 客户端将自动按策略重试。</p>
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @param request   V2 连接参数（支持 {@code timeout} 与 {@code memory}）
     * @return 沙箱连接信息
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当重试耗尽或请求失败时抛出
     */
    public Sandbox connectV2(String sandboxId, ConnectSandboxV2Request request) {
        requireSandboxId(sandboxId);
        return executor.execute(() -> SandboxAdapter.fromGenerated(
                api.connectSandboxV2(sandboxId, SandboxAdapter.toGenerated(request))));
    }

    /**
     * 使用默认参数从现有沙箱分叉出新沙箱（{@code POST /sandboxes/{sandboxId}/fork}）。
     *
     * @param sandboxId 源沙箱 ID（不可为 null 或空白）
     * @return 每个分叉实例的结果列表（单个元素可能成功或包含独立错误信息）
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当整体请求失败时抛出
     */
    public List<ForkResult> fork(String sandboxId) {
        return fork(sandboxId, ForkSandboxRequest.builder().build());
    }

    /**
     * 从运行中或已暂停的源沙箱批量分叉出一个或多个新沙箱（{@code POST /sandboxes/{sandboxId}/fork}）。
     *
     * @param sandboxId 源沙箱 ID（不可为 null 或空白）
     * @param request   分叉参数（分叉数量 {@code count}、快照模式 {@code mode}、超时 {@code timeout}）
     * @return 每个分叉实例的结果列表
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当整体请求失败时抛出
     */
    public List<ForkResult> fork(String sandboxId, ForkSandboxRequest request) {
        requireSandboxId(sandboxId);
        return executor.execute(() -> SandboxAdapter.fromGeneratedForkResults(
                api.forkSandbox(sandboxId, SandboxAdapter.toGenerated(request))));
    }

    /**
     * 使用默认参数获取旧版沙箱日志（{@code GET /sandboxes/{sandboxId}/logs}）。
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @return 沙箱日志响应
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当请求失败时抛出
     */
    public SandboxLogs getLogs(String sandboxId) {
        return getLogs(sandboxId, null);
    }

    /**
     * 获取旧版沙箱日志（{@code GET /sandboxes/{sandboxId}/logs}）。
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @param request   可选起始偏移与行数限制参数
     * @return 沙箱日志响应（含原始日志行与结构化条目）
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当请求失败时抛出
     */
    public SandboxLogs getLogs(String sandboxId, GetSandboxLogsRequest request) {
        requireSandboxId(sandboxId);
        Long start = request != null ? request.getStart() : null;
        Integer limit = request != null ? request.getLimit() : null;
        return executor.execute(() -> SandboxAdapter.fromGenerated(api.getSandboxLogs(sandboxId, start, limit)));
    }

    /**
     * 使用默认参数获取 V2 结构化沙箱日志（{@code GET /v2/sandboxes/{sandboxId}/logs}）。
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @return V2 结构化日志响应
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当请求失败时抛出
     */
    public SandboxLogsV2Response getLogsV2(String sandboxId) {
        return getLogsV2(sandboxId, null);
    }

    /**
     * 获取 V2 结构化沙箱日志（{@code GET /v2/sandboxes/{sandboxId}/logs}）。
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @param request   可选游标、条数限制与遍历方向参数
     * @return V2 结构化日志响应
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当请求失败时抛出
     */
    public SandboxLogsV2Response getLogsV2(String sandboxId, GetSandboxLogsV2Request request) {
        requireSandboxId(sandboxId);
        Long cursor = request != null ? request.getCursor() : null;
        Integer limit = request != null ? request.getLimit() : null;
        String direction = request != null ? request.getDirection() : null;
        return executor.execute(() -> SandboxAdapter.fromGenerated(
                api.getSandboxLogsV2(sandboxId, cursor, limit, direction)));
    }

    /**
     * 全量替换运行中沙箱的出/入口网络策略（{@code PUT /sandboxes/{sandboxId}/network}）。
     *
     * <p>注意：该接口采用全量替换语义，请求体中未传入的策略维度将被服务端清空。</p>
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @param request   完整目标网络策略
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当请求失败时抛出
     */
    public void updateNetwork(String sandboxId, UpdateSandboxNetworkRequest request) {
        requireSandboxId(sandboxId);
        executor.executeVoid(() -> api.updateSandboxNetwork(sandboxId, SandboxAdapter.toGenerated(request)));
    }

    /**
     * 暂停正在运行的沙箱并保留其状态（{@code POST /sandboxes/{sandboxId}/pause}）。
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当请求失败时抛出
     */
    public void pause(String sandboxId) {
        requireSandboxId(sandboxId);
        executor.executeVoid(() -> api.pauseSandbox(sandboxId));
    }

    /**
     * 使用默认时长刷新/延长沙箱存活时间（{@code POST /sandboxes/{sandboxId}/refreshes}）。
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当请求失败时抛出
     */
    public void refresh(String sandboxId) {
        refresh(sandboxId, RefreshSandboxRequest.builder().build());
    }

    /**
     * 刷新/延长沙箱存活时间（{@code POST /sandboxes/{sandboxId}/refreshes}）。
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @param request   续期参数（如延长秒数 {@code duration}）
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当请求失败时抛出
     */
    public void refresh(String sandboxId, RefreshSandboxRequest request) {
        requireSandboxId(sandboxId);
        executor.executeVoid(() -> api.refreshSandbox(sandboxId, SandboxAdapter.toGenerated(request)));
    }

    /**
     * 恢复已暂停的沙箱（{@code POST /sandboxes/{sandboxId}/resume}）。
     *
     * <p>当服务端返回 {@code 503 Service Unavailable} 且携带 {@code Retry-After} 响应头时，
     * 客户端将自动按策略重试。</p>
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @param request   恢复参数
     * @return 恢复后的沙箱连接信息
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当重试耗尽或请求失败时抛出
     * @deprecated 服务端已不推荐直接调用 {@code /resume}，请改用 {@link #connect(String, ConnectSandboxRequest)}
     * 或 {@link #connectV2(String, ConnectSandboxV2Request)}。
     */
    @Deprecated
    public Sandbox resume(String sandboxId, ResumeSandboxRequest request) {
        requireSandboxId(sandboxId);
        return executor.execute(() -> SandboxAdapter.fromGenerated(
                api.resumeSandbox(sandboxId, SandboxAdapter.toGenerated(request))));
    }

    /**
     * 更新沙箱的空闲超时时间（{@code POST /sandboxes/{sandboxId}/timeout}）。
     *
     * @param sandboxId      沙箱 ID（不可为 null 或空白）
     * @param timeoutSeconds 新的空闲超时时间（单位：秒）
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当请求失败时抛出
     */
    public void setTimeout(String sandboxId, int timeoutSeconds) {
        setTimeout(sandboxId, SetSandboxTimeoutRequest.builder().timeout(timeoutSeconds).build());
    }

    /**
     * 更新沙箱的空闲超时时间（{@code POST /sandboxes/{sandboxId}/timeout}）。
     *
     * @param sandboxId 沙箱 ID（不可为 null 或空白）
     * @param request   超时更新请求（包含必填字段 {@code timeout}）
     * @throws IllegalArgumentException 当 {@code sandboxId} 为 null 或空白或 {@code request} 为 {@code null} 时抛出
     * @throws CubeSandboxException     当请求失败时抛出
     */
    public void setTimeout(String sandboxId, SetSandboxTimeoutRequest request) {
        requireSandboxId(sandboxId);
        executor.executeVoid(() -> api.setSandboxTimeout(sandboxId, SandboxAdapter.toGenerated(request)));
    }

    /**
     * 校验路径参数 {@code sandboxId}，避免传入空值导致拼接出无效请求路径。
     */
    private static void requireSandboxId(String sandboxId) {
        if (sandboxId == null || sandboxId.isBlank()) {
            throw new IllegalArgumentException("sandboxId must not be null or blank");
        }
    }
}
