package io.github.fanyiqun.cubesandbox.internal.adapter;

import io.github.fanyiqun.cubesandbox.internal.generated.model.HealthResponse;

/**
 * Converts between public health DTOs and generated OpenAPI models.
 */
public final class HealthAdapter {
    private HealthAdapter() {
    }

    public static io.github.fanyiqun.cubesandbox.model.HealthResponse fromGenerated(HealthResponse src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.HealthResponse.builder()
                .status(src.getStatus())
                .build();
    }
}
