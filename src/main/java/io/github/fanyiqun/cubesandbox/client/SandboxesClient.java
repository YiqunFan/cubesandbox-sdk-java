package io.github.fanyiqun.cubesandbox.client;

import io.github.fanyiqun.cubesandbox.internal.adapter.ApiExecutor;
import io.github.fanyiqun.cubesandbox.internal.adapter.SandboxAdapter;
import io.github.fanyiqun.cubesandbox.internal.generated.api.HandlersSandboxesApi;
import io.github.fanyiqun.cubesandbox.internal.generated.invoker.ApiResponse;
import io.github.fanyiqun.cubesandbox.model.ConnectSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.ConnectSandboxV2Request;
import io.github.fanyiqun.cubesandbox.model.CreateSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.CreateSandboxV2Request;
import io.github.fanyiqun.cubesandbox.model.ForkResult;
import io.github.fanyiqun.cubesandbox.model.ForkSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.GetSandboxLogsRequest;
import io.github.fanyiqun.cubesandbox.model.GetSandboxLogsV2Request;
import io.github.fanyiqun.cubesandbox.model.ListSandboxesV2Request;
import io.github.fanyiqun.cubesandbox.model.ListedSandbox;
import io.github.fanyiqun.cubesandbox.model.RefreshSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.ResumeSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.Sandbox;
import io.github.fanyiqun.cubesandbox.model.SandboxDetail;
import io.github.fanyiqun.cubesandbox.model.SandboxLogs;
import io.github.fanyiqun.cubesandbox.model.SandboxLogsV2Response;
import io.github.fanyiqun.cubesandbox.model.SandboxPage;
import io.github.fanyiqun.cubesandbox.model.SetSandboxTimeoutRequest;
import io.github.fanyiqun.cubesandbox.model.UpdateSandboxNetworkRequest;

import java.util.List;

/**
 * Sub-client for sandbox lifecycle, connection, forking, networking, and logs endpoints.
 */
public final class SandboxesClient {
    private final HandlersSandboxesApi api;
    private final ApiExecutor executor;

    SandboxesClient(HandlersSandboxesApi api, ApiExecutor executor) {
        this.api = api;
        this.executor = executor;
    }

    /**
     * Lists all sandboxes without metadata filtering ({@code GET /sandboxes}).
     *
     * @return list of sandboxes across all states
     */
    public List<ListedSandbox> list() {
        return list(null);
    }

    /**
     * Lists sandboxes optionally filtered by metadata ({@code GET /sandboxes}).
     *
     * @param metadata optional metadata filter ({@code key=value} pairs joined by {@code &})
     * @return list of matching sandboxes
     */
    public List<ListedSandbox> list(String metadata) {
        return executor.execute(() -> SandboxAdapter.fromGeneratedListed(api.listSandboxes(metadata)));
    }

    /**
     * Lists sandboxes using the paginated v2 endpoint with default parameters ({@code GET /v2/sandboxes}).
     *
     * @return paginated sandbox response
     */
    public SandboxPage listV2() {
        return listV2(null);
    }

    /**
     * Lists sandboxes using the paginated v2 endpoint ({@code GET /v2/sandboxes}).
     *
     * @param request optional query filters and pagination cursor
     * @return paginated sandbox response including {@code nextToken} from {@code x-next-token}
     */
    public SandboxPage listV2(ListSandboxesV2Request request) {
        String metadata = request != null ? request.getMetadata() : null;
        String state = request != null ? request.getState() : null;
        String nextToken = request != null ? request.getNextToken() : null;
        Integer limit = request != null ? request.getLimit() : null;
        return executor.execute(() -> {
            ApiResponse<List<io.github.fanyiqun.cubesandbox.internal.generated.model.ListedSandbox>> response =
                    api.listSandboxesV2WithHttpInfo(metadata, state, nextToken, limit);
            return SandboxPage.builder()
                    .sandboxes(SandboxAdapter.fromGeneratedListed(response.getData()))
                    .nextToken(SandboxAdapter.extractHeader(response.getHeaders(), "x-next-token"))
                    .build();
        });
    }

    /**
     * Creates a new sandbox ({@code POST /sandboxes}).
     *
     * @param request sandbox creation parameters
     * @return created sandbox connection details
     */
    public Sandbox create(CreateSandboxRequest request) {
        return executor.execute(() -> SandboxAdapter.fromGenerated(api.createSandbox(SandboxAdapter.toGenerated(request))));
    }

    /**
     * Creates a new sandbox using the v2 endpoint ({@code POST /v2/sandboxes}).
     *
     * @param request v2 sandbox creation parameters
     * @return created sandbox connection details
     */
    public Sandbox createV2(CreateSandboxV2Request request) {
        return executor.execute(() -> SandboxAdapter.fromGenerated(api.createSandboxV2(SandboxAdapter.toGenerated(request))));
    }

    /**
     * Retrieves detailed information for a sandbox ({@code GET /sandboxes/{sandboxId}}).
     *
     * @param sandboxId sandbox identifier
     * @return detailed sandbox information
     */
    public SandboxDetail get(String sandboxId) {
        requireSandboxId(sandboxId);
        return executor.execute(() -> SandboxAdapter.fromGenerated(api.getSandbox(sandboxId)));
    }

    /**
     * Kills and deletes a sandbox ({@code DELETE /sandboxes/{sandboxId}}).
     *
     * <p>Automatically retries when the server responds with {@code 503 Service Unavailable} and a {@code Retry-After} header
     * according to the client's {@link RetryPolicy}.</p>
     *
     * @param sandboxId sandbox identifier
     */
    public void kill(String sandboxId) {
        requireSandboxId(sandboxId);
        executor.executeVoid(() -> api.killSandbox(sandboxId));
    }

    /**
     * Connects to (or resumes) a sandbox with default request parameters ({@code POST /sandboxes/{sandboxId}/connect}).
     *
     * @param sandboxId sandbox identifier
     * @return sandbox connection details
     */
    public Sandbox connect(String sandboxId) {
        return connect(sandboxId, ConnectSandboxRequest.builder().build());
    }

    /**
     * Connects to (or resumes) a sandbox ({@code POST /sandboxes/{sandboxId}/connect}).
     *
     * <p>Automatically retries when the server responds with {@code 503 Service Unavailable} and a {@code Retry-After} header.</p>
     *
     * @param sandboxId sandbox identifier
     * @param request connect parameters
     * @return sandbox connection details
     */
    public Sandbox connect(String sandboxId, ConnectSandboxRequest request) {
        requireSandboxId(sandboxId);
        return executor.execute(() -> SandboxAdapter.fromGenerated(
                api.connectSandbox(sandboxId, SandboxAdapter.toGenerated(request))));
    }

    /**
     * Connects to (or resumes) a sandbox via the v2 endpoint with default parameters ({@code POST /v2/sandboxes/{sandboxId}/connect}).
     *
     * @param sandboxId sandbox identifier
     * @return sandbox connection details
     */
    public Sandbox connectV2(String sandboxId) {
        return connectV2(sandboxId, ConnectSandboxV2Request.builder().build());
    }

    /**
     * Connects to (or resumes) a sandbox via the v2 endpoint ({@code POST /v2/sandboxes/{sandboxId}/connect}).
     *
     * <p>Automatically retries when the server responds with {@code 503 Service Unavailable} and a {@code Retry-After} header.</p>
     *
     * @param sandboxId sandbox identifier
     * @param request v2 connect parameters
     * @return sandbox connection details
     */
    public Sandbox connectV2(String sandboxId, ConnectSandboxV2Request request) {
        requireSandboxId(sandboxId);
        return executor.execute(() -> SandboxAdapter.fromGenerated(
                api.connectSandboxV2(sandboxId, SandboxAdapter.toGenerated(request))));
    }

    /**
     * Forks a sandbox with default parameters ({@code POST /sandboxes/{sandboxId}/fork}).
     *
     * @param sandboxId source sandbox identifier
     * @return list of per-fork results
     */
    public List<ForkResult> fork(String sandboxId) {
        return fork(sandboxId, ForkSandboxRequest.builder().build());
    }

    /**
     * Forks one or more sandboxes from a running or paused sandbox ({@code POST /sandboxes/{sandboxId}/fork}).
     *
     * @param sandboxId source sandbox identifier
     * @param request fork parameters
     * @return list of per-fork results
     */
    public List<ForkResult> fork(String sandboxId, ForkSandboxRequest request) {
        requireSandboxId(sandboxId);
        return executor.execute(() -> SandboxAdapter.fromGeneratedForkResults(
                api.forkSandbox(sandboxId, SandboxAdapter.toGenerated(request))));
    }

    /**
     * Retrieves legacy sandbox logs with default parameters ({@code GET /sandboxes/{sandboxId}/logs}).
     *
     * @param sandboxId sandbox identifier
     * @return sandbox logs
     */
    public SandboxLogs getLogs(String sandboxId) {
        return getLogs(sandboxId, null);
    }

    /**
     * Retrieves legacy sandbox logs ({@code GET /sandboxes/{sandboxId}/logs}).
     *
     * @param sandboxId sandbox identifier
     * @param request optional pagination/range parameters
     * @return sandbox logs
     */
    public SandboxLogs getLogs(String sandboxId, GetSandboxLogsRequest request) {
        requireSandboxId(sandboxId);
        Long start = request != null ? request.getStart() : null;
        Integer limit = request != null ? request.getLimit() : null;
        return executor.execute(() -> SandboxAdapter.fromGenerated(api.getSandboxLogs(sandboxId, start, limit)));
    }

    /**
     * Retrieves structured v2 sandbox logs with default parameters ({@code GET /v2/sandboxes/{sandboxId}/logs}).
     *
     * @param sandboxId sandbox identifier
     * @return structured v2 sandbox logs
     */
    public SandboxLogsV2Response getLogsV2(String sandboxId) {
        return getLogsV2(sandboxId, null);
    }

    /**
     * Retrieves structured v2 sandbox logs ({@code GET /v2/sandboxes/{sandboxId}/logs}).
     *
     * @param sandboxId sandbox identifier
     * @param request optional cursor/limit/direction parameters
     * @return structured v2 sandbox logs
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
     * Replaces the egress/ingress network policy of a running sandbox ({@code PUT /sandboxes/{sandboxId}/network}).
     *
     * @param sandboxId sandbox identifier
     * @param request full desired network policy
     */
    public void updateNetwork(String sandboxId, UpdateSandboxNetworkRequest request) {
        requireSandboxId(sandboxId);
        executor.executeVoid(() -> api.updateSandboxNetwork(sandboxId, SandboxAdapter.toGenerated(request)));
    }

    /**
     * Pauses a running sandbox ({@code POST /sandboxes/{sandboxId}/pause}).
     *
     * @param sandboxId sandbox identifier
     */
    public void pause(String sandboxId) {
        requireSandboxId(sandboxId);
        executor.executeVoid(() -> api.pauseSandbox(sandboxId));
    }

    /**
     * Refreshes a sandbox TTL with default duration ({@code POST /sandboxes/{sandboxId}/refreshes}).
     *
     * @param sandboxId sandbox identifier
     */
    public void refresh(String sandboxId) {
        refresh(sandboxId, RefreshSandboxRequest.builder().build());
    }

    /**
     * Refreshes/extends a sandbox TTL ({@code POST /sandboxes/{sandboxId}/refreshes}).
     *
     * @param sandboxId sandbox identifier
     * @param request refresh parameters
     */
    public void refresh(String sandboxId, RefreshSandboxRequest request) {
        requireSandboxId(sandboxId);
        executor.executeVoid(() -> api.refreshSandbox(sandboxId, SandboxAdapter.toGenerated(request)));
    }

    /**
     * Resumes a paused sandbox ({@code POST /sandboxes/{sandboxId}/resume}).
     *
     * <p>Automatically retries when the server responds with {@code 503 Service Unavailable} and a {@code Retry-After} header.</p>
     *
     * @param sandboxId sandbox identifier
     * @param request resume parameters
     * @return resumed sandbox connection details
     * @deprecated Use {@link #connect(String, ConnectSandboxRequest)} or {@link #connectV2(String, ConnectSandboxV2Request)} instead.
     */
    @Deprecated
    public Sandbox resume(String sandboxId, ResumeSandboxRequest request) {
        requireSandboxId(sandboxId);
        return executor.execute(() -> SandboxAdapter.fromGenerated(
                api.resumeSandbox(sandboxId, SandboxAdapter.toGenerated(request))));
    }

    /**
     * Updates the idle timeout of a sandbox ({@code POST /sandboxes/{sandboxId}/timeout}).
     *
     * @param sandboxId sandbox identifier
     * @param timeoutSeconds new timeout in seconds
     */
    public void setTimeout(String sandboxId, int timeoutSeconds) {
        setTimeout(sandboxId, SetSandboxTimeoutRequest.builder().timeout(timeoutSeconds).build());
    }

    /**
     * Updates the idle timeout of a sandbox ({@code POST /sandboxes/{sandboxId}/timeout}).
     *
     * @param sandboxId sandbox identifier
     * @param request timeout update request
     */
    public void setTimeout(String sandboxId, SetSandboxTimeoutRequest request) {
        requireSandboxId(sandboxId);
        executor.executeVoid(() -> api.setSandboxTimeout(sandboxId, SandboxAdapter.toGenerated(request)));
    }

    private static void requireSandboxId(String sandboxId) {
        if (sandboxId == null || sandboxId.isBlank()) {
            throw new IllegalArgumentException("sandboxId must not be null or blank");
        }
    }
}
