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
 * 持久化卷领域模型适配器，负责在门面层卷 DTO 与内部生成模型之间进行双向转换。
 */
public final class VolumeAdapter {
    private VolumeAdapter() {
    }

    /**
     * 将门面层 V1 创建卷请求转换为生成层 {@link NewVolume}。
     *
     * <p>仅在字段非 {@code null} 时写入，使未赋值字段在生成层保持 {@code JsonNullable.undefined()}。</p>
     *
     * @param src 门面层 V1 创建卷请求（可为 {@code null}）
     * @return 生成层请求对象
     */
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

    /**
     * 将门面层 V2 创建卷请求转换为生成层 {@link NewVolumeV2}。
     *
     * @param src 门面层 V2 创建卷请求（可为 {@code null}）
     * @return 生成层请求对象
     */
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

    /**
     * 将生成层 {@link Volume} 转换为门面层 {@link io.github.fanyiqun.cubesandbox.model.Volume}。
     *
     * @param src 生成层卷信息（可为 {@code null}）
     * @return 门面层卷信息；输入为 {@code null} 时返回 {@code null}
     */
    public static io.github.fanyiqun.cubesandbox.model.Volume fromGenerated(Volume src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.Volume.builder()
                .volumeId(src.getVolumeID())
                .name(src.getName())
                .build();
    }

    /**
     * 批量将生成层卷列表转换为门面层卷列表。
     *
     * @param src 生成层卷列表（为 {@code null} 时返回空不可变列表）
     * @return 门面层卷列表
     */
    public static List<io.github.fanyiqun.cubesandbox.model.Volume> fromGeneratedList(List<Volume> src) {
        if (src == null) {
            return Collections.emptyList();
        }
        return src.stream().map(VolumeAdapter::fromGenerated).toList();
    }

    /**
     * 将生成层 {@link VolumeAndToken} 转换为门面层 {@link io.github.fanyiqun.cubesandbox.model.VolumeAndToken}。
     *
     * @param src 生成层卷与令牌响应（可为 {@code null}）
     * @return 门面层卷与令牌响应；输入为 {@code null} 时返回 {@code null}
     */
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
