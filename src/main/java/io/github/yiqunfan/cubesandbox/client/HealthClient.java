package io.github.yiqunfan.cubesandbox.client;

import io.github.yiqunfan.cubesandbox.exception.CubeSandboxException;
import io.github.yiqunfan.cubesandbox.internal.adapter.ApiExecutor;
import io.github.yiqunfan.cubesandbox.internal.adapter.HealthAdapter;
import io.github.yiqunfan.cubesandbox.internal.generated.api.HandlersHealthApi;
import io.github.yiqunfan.cubesandbox.model.HealthResponse;

/**
 * 健康检查领域子客户端，对应 CubeSandbox 健康与存活检查接口。
 */
public final class HealthClient {
    private final HandlersHealthApi api;
    private final ApiExecutor executor;

    HealthClient(HandlersHealthApi api, ApiExecutor executor) {
        this.api = api;
        this.executor = executor;
    }

    /**
     * 查询服务端健康状态（{@code GET /health}）。
     *
     * @return 健康检查响应 {@link HealthResponse}
     * @throws CubeSandboxException 当服务端返回错误状态码或发生网络传输异常时抛出
     */
    public HealthResponse check() {
        return executor.execute(() -> HealthAdapter.fromGenerated(api.health()));
    }
}
