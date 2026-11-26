package io.github.fanyiqun.cubesandbox.client;

import io.github.fanyiqun.cubesandbox.internal.adapter.ApiExecutor;
import io.github.fanyiqun.cubesandbox.internal.adapter.VolumeAdapter;
import io.github.fanyiqun.cubesandbox.internal.generated.api.HandlersVolumesApi;
import io.github.fanyiqun.cubesandbox.model.CreateVolumeRequest;
import io.github.fanyiqun.cubesandbox.model.CreateVolumeV2Request;
import io.github.fanyiqun.cubesandbox.model.Volume;
import io.github.fanyiqun.cubesandbox.model.VolumeAndToken;

import java.util.List;

/**
 * Sub-client for persistent volume creation, lookup, listing, and deletion endpoints.
 */
public final class VolumesClient {
    private final HandlersVolumesApi api;
    private final ApiExecutor executor;

    VolumesClient(HandlersVolumesApi api, ApiExecutor executor) {
        this.api = api;
        this.executor = executor;
    }

    /**
     * Creates a new persistent volume with default parameters ({@code POST /volumes}).
     *
     * @return volume descriptor and auth token
     */
    public VolumeAndToken create() {
        return create(CreateVolumeRequest.builder().build());
    }

    /**
     * Creates a new persistent volume ({@code POST /volumes}).
     *
     * @param request volume creation parameters
     * @return volume descriptor and auth token
     */
    public VolumeAndToken create(CreateVolumeRequest request) {
        return executor.execute(() -> VolumeAdapter.fromGenerated(api.createVolume(VolumeAdapter.toGenerated(request))));
    }

    /**
     * Creates a new persistent volume via the v2 endpoint with default parameters ({@code POST /v2/volumes}).
     *
     * @return volume descriptor and auth token
     */
    public VolumeAndToken createV2() {
        return createV2(CreateVolumeV2Request.builder().build());
    }

    /**
     * Creates a new persistent volume with opaque plugin input ({@code POST /v2/volumes}).
     *
     * @param request v2 volume creation parameters
     * @return volume descriptor and auth token
     */
    public VolumeAndToken createV2(CreateVolumeV2Request request) {
        return executor.execute(() -> VolumeAdapter.fromGenerated(api.createVolumeV2(VolumeAdapter.toGenerated(request))));
    }

    /**
     * Lists all persistent volumes ({@code GET /volumes}).
     *
     * @return list of volume descriptors
     */
    public List<Volume> list() {
        return executor.execute(() -> VolumeAdapter.fromGeneratedList(api.listVolumes()));
    }

    /**
     * Retrieves a single persistent volume including its auth token ({@code GET /volumes/{volumeId}}).
     *
     * @param volumeId volume identifier
     * @return volume descriptor and auth token
     */
    public VolumeAndToken get(String volumeId) {
        requireVolumeId(volumeId);
        return executor.execute(() -> VolumeAdapter.fromGenerated(api.getVolume(volumeId)));
    }

    /**
     * Deletes a persistent volume ({@code DELETE /volumes/{volumeId}}).
     *
     * @param volumeId volume identifier
     */
    public void delete(String volumeId) {
        requireVolumeId(volumeId);
        executor.executeVoid(() -> api.deleteVolume(volumeId));
    }

    private static void requireVolumeId(String volumeId) {
        if (volumeId == null || volumeId.isBlank()) {
            throw new IllegalArgumentException("volumeId must not be null or blank");
        }
    }
}
