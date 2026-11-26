package io.github.yiqunfan.cubesandbox.internal.adapter;

import io.github.yiqunfan.cubesandbox.internal.generated.model.HealthResponse;

/**
 * 健康检查领域模型适配器，负责在对外门面 DTO 与内部生成模型之间进行转换。
 */
public final class HealthAdapter {
    private HealthAdapter() {
    }

    /**
     * 将生成层 {@link HealthResponse} 转换为门面层 {@link io.github.yiqunfan.cubesandbox.model.HealthResponse}。
     *
     * @param src 生成层健康检查响应（可为 {@code null}）
     * @return 门面层健康检查响应；当输入为 {@code null} 时返回 {@code null}
     */
    public static io.github.yiqunfan.cubesandbox.model.HealthResponse fromGenerated(HealthResponse src) {
        if (src == null) {
            return null;
        }
        return io.github.yiqunfan.cubesandbox.model.HealthResponse.builder()
                .status(src.getStatus())
                .build();
    }
}
