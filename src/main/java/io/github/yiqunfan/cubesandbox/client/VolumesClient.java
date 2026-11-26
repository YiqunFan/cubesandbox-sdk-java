package io.github.yiqunfan.cubesandbox.client;

import io.github.yiqunfan.cubesandbox.exception.CubeSandboxException;
import io.github.yiqunfan.cubesandbox.internal.adapter.ApiExecutor;
import io.github.yiqunfan.cubesandbox.internal.adapter.VolumeAdapter;
import io.github.yiqunfan.cubesandbox.internal.generated.api.HandlersVolumesApi;
import io.github.yiqunfan.cubesandbox.model.CreateVolumeRequest;
import io.github.yiqunfan.cubesandbox.model.CreateVolumeV2Request;
import io.github.yiqunfan.cubesandbox.model.Volume;
import io.github.yiqunfan.cubesandbox.model.VolumeAndToken;

import java.util.List;

/**
 * 持久化卷领域子客户端，负责卷的创建（V1/V2）、列举、详情查询与删除。
 */
public final class VolumesClient {
    private final HandlersVolumesApi api;
    private final ApiExecutor executor;

    VolumesClient(HandlersVolumesApi api, ApiExecutor executor) {
        this.api = api;
        this.executor = executor;
    }

    /**
     * 使用默认参数创建持久化卷（{@code POST /volumes}）。
     *
     * @return 卷描述符与访问令牌 {@link VolumeAndToken}
     * @throws CubeSandboxException 当服务端返回错误或网络异常时抛出
     */
    public VolumeAndToken create() {
        return create(CreateVolumeRequest.builder().build());
    }

    /**
     * 创建持久化卷（{@code POST /volumes}）。
     *
     * @param request 创建卷参数（如驱动 {@code driver} 与卷名称 {@code name}）
     * @return 卷描述符与访问令牌 {@link VolumeAndToken}
     * @throws CubeSandboxException 当服务端返回错误或网络异常时抛出
     */
    public VolumeAndToken create(CreateVolumeRequest request) {
        return executor.execute(() -> VolumeAdapter.fromGenerated(api.createVolume(VolumeAdapter.toGenerated(request))));
    }

    /**
     * 使用默认参数通过 V2 接口创建持久化卷（{@code POST /v2/volumes}）。
     *
     * @return 卷描述符与访问令牌 {@link VolumeAndToken}
     * @throws CubeSandboxException 当服务端返回错误或网络异常时抛出
     */
    public VolumeAndToken createV2() {
        return createV2(CreateVolumeV2Request.builder().build());
    }

    /**
     * 通过 V2 接口创建支持透传插件私有参数的持久化卷（{@code POST /v2/volumes}）。
     *
     * @param request V2 创建卷参数（支持 {@code privateData}）
     * @return 卷描述符与访问令牌 {@link VolumeAndToken}
     * @throws CubeSandboxException 当服务端返回错误或网络异常时抛出
     */
    public VolumeAndToken createV2(CreateVolumeV2Request request) {
        return executor.execute(() -> VolumeAdapter.fromGenerated(api.createVolumeV2(VolumeAdapter.toGenerated(request))));
    }

    /**
     * 列出当前所有持久化卷（{@code GET /volumes}）。
     *
     * @return 持久化卷基础信息列表
     * @throws CubeSandboxException 当服务端返回错误或网络异常时抛出
     */
    public List<Volume> list() {
        return executor.execute(() -> VolumeAdapter.fromGeneratedList(api.listVolumes()));
    }

    /**
     * 查询单个持久化卷详情及其访问令牌（{@code GET /volumes/{volumeId}}）。
     *
     * @param volumeId 卷 ID（不可为 null 或空白）
     * @return 卷描述符与访问令牌 {@link VolumeAndToken}
     * @throws IllegalArgumentException 当 {@code volumeId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当卷不存在或请求失败时抛出
     */
    public VolumeAndToken get(String volumeId) {
        requireVolumeId(volumeId);
        return executor.execute(() -> VolumeAdapter.fromGenerated(api.getVolume(volumeId)));
    }

    /**
     * 删除指定的持久化卷（{@code DELETE /volumes/{volumeId}}）。
     *
     * @param volumeId 卷 ID（不可为 null 或空白）
     * @throws IllegalArgumentException 当 {@code volumeId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public void delete(String volumeId) {
        requireVolumeId(volumeId);
        executor.executeVoid(() -> api.deleteVolume(volumeId));
    }

    /**
     * 校验路径参数 {@code volumeId} 非空且非空白。
     */
    private static void requireVolumeId(String volumeId) {
        if (volumeId == null || volumeId.isBlank()) {
            throw new IllegalArgumentException("volumeId must not be null or blank");
        }
    }
}
