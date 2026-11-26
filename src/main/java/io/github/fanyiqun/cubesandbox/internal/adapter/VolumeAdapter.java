package io.github.fanyiqun.cubesandbox.internal.adapter;

import io.github.fanyiqun.cubesandbox.internal.generated.model.NewVolume;
import io.github.fanyiqun.cubesandbox.internal.generated.model.NewVolumeV2;
import io.github.fanyiqun.cubesandbox.internal.generated.model.Volume;
import io.github.fanyiqun.cubesandbox.internal.generated.model.VolumeAndToken;
import io.github.fanyiqun.cubesandbox.model.CreateVolumeRequest;
import io.github.fanyiqun.cubesandbox.model.CreateVolumeV2Request;

import java.util.Collections;
import java.util.List;

/**
 * Converts between public volume DTOs and generated OpenAPI models.
 */
public final class VolumeAdapter {
    private VolumeAdapter() {
    }

    public static NewVolume toGenerated(CreateVolumeRequest src) {
        NewVolume target = new NewVolume();
        if (src == null) {
            return target;
        }
        if (src.getDriver() != null) {
            target.setDriver(src.getDriver());
        }
        if (src.getName() != null) {
            target.setName(src.getName());
        }
        return target;
    }

    public static NewVolumeV2 toGenerated(CreateVolumeV2Request src) {
        NewVolumeV2 target = new NewVolumeV2();
        if (src == null) {
            return target;
        }
        if (src.getDriver() != null) {
            target.setDriver(src.getDriver());
        }
        if (src.getName() != null) {
            target.setName(src.getName());
        }
        if (src.getPrivateData() != null) {
            target.setPrivateData(src.getPrivateData());
        }
        return target;
    }

    public static io.github.fanyiqun.cubesandbox.model.Volume fromGenerated(Volume src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.Volume.builder()
                .volumeId(src.getVolumeID())
                .name(src.getName())
                .build();
    }

    public static List<io.github.fanyiqun.cubesandbox.model.Volume> fromGeneratedList(List<Volume> src) {
        if (src == null) {
            return Collections.emptyList();
        }
        return src.stream().map(VolumeAdapter::fromGenerated).toList();
    }

    public static io.github.fanyiqun.cubesandbox.model.VolumeAndToken fromGenerated(VolumeAndToken src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.VolumeAndToken.builder()
                .volumeId(src.getVolumeID())
                .name(src.getName())
                .token(src.getToken())
                .build();
    }
}
