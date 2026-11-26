package io.github.fanyiqun.cubesandbox.client;

import io.github.fanyiqun.cubesandbox.internal.adapter.ApiExecutor;
import io.github.fanyiqun.cubesandbox.internal.adapter.HealthAdapter;
import io.github.fanyiqun.cubesandbox.internal.generated.api.HandlersHealthApi;
import io.github.fanyiqun.cubesandbox.model.HealthResponse;

/**
 * Sub-client for CubeSandbox health and liveness endpoints.
 */
public final class HealthClient {
    private final HandlersHealthApi api;
    private final ApiExecutor executor;

    HealthClient(HandlersHealthApi api, ApiExecutor executor) {
        this.api = api;
        this.executor = executor;
    }

    /**
     * Checks server health status ({@code GET /health}).
     *
     * @return health response
     */
    public HealthResponse check() {
        return executor.execute(() -> HealthAdapter.fromGenerated(api.health()));
    }
}
