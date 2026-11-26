package io.github.yiqunfan.cubesandbox.internal.adapter;

import io.github.yiqunfan.cubesandbox.internal.generated.model.CreateSnapshotRequest;
import io.github.yiqunfan.cubesandbox.internal.generated.model.RollbackRequest;
import io.github.yiqunfan.cubesandbox.internal.generated.model.RollbackResponse;
import io.github.yiqunfan.cubesandbox.internal.generated.model.SnapshotInfo;
import io.github.yiqunfan.cubesandbox.internal.generated.model.SnapshotListItem;
import io.github.yiqunfan.cubesandbox.model.RollbackSandboxRequest;
import io.github.yiqunfan.cubesandbox.model.SnapshotMode;

import java.util.Collections;
import java.util.List;

/**
 * 快照领域模型适配器，负责快照创建、列表与回滚 DTO 在门面层与生成层之间的双向转换。
 */
public final class SnapshotAdapter {
    private SnapshotAdapter() {
    }

    /**
     * 将门面层创建快照请求转换为生成层 {@link CreateSnapshotRequest}。
     *
     * <p>仅对非 {@code null} 字段调用 setter，使未设置字段在生成层保持 {@code JsonNullable.undefined()}
     * 而不被序列化为显式 {@code null}。</p>
     *
     * @param src 门面层创建快照请求（可为 {@code null}）
     * @return 生成层请求对象
     */
    public static CreateSnapshotRequest toGenerated(io.github.yiqunfan.cubesandbox.model.CreateSnapshotRequest src) {
        CreateSnapshotRequest target = new CreateSnapshotRequest();
        if (src == null) {
            return target;
        }
        if (src.getBackend() != null) {
            target.setBackend(src.getBackend());
        }
        if (src.getKeepMemory() != null) {
            target.setKeepMemory(src.getKeepMemory());
        }
        if (src.getMemory() != null) {
            target.setMemory(src.getMemory());
        }
        if (src.getMode() != null) {
            target.setMode(src.getMode());
        }
        if (src.getName() != null) {
            target.setName(src.getName());
        }
        return target;
    }

    /**
     * 将门面层回滚请求转换为生成层 {@link RollbackRequest}。
     *
     * @param src 门面层回滚请求（不可为 {@code null}）
     * @return 生成层回滚请求
     * @throws IllegalArgumentException 当 {@code src} 为 {@code null} 时抛出
     */
    public static RollbackRequest toGenerated(RollbackSandboxRequest src) {
        if (src == null) {
            throw new IllegalArgumentException("RollbackSandboxRequest must not be null");
        }
        RollbackRequest target = new RollbackRequest();
        target.setSnapshotID(src.getSnapshotId());
        if (src.getBackend() != null) {
            target.setBackend(src.getBackend());
        }
        return target;
    }

    /**
     * 将生成层 {@link SnapshotInfo} 转换为门面层 {@link io.github.yiqunfan.cubesandbox.model.SnapshotInfo}。
     *
     * @param src 生成层快照信息（可为 {@code null}）
     * @return 门面层快照信息；输入为 {@code null} 时返回 {@code null}
     */
    public static io.github.yiqunfan.cubesandbox.model.SnapshotInfo fromGenerated(SnapshotInfo src) {
        if (src == null) {
            return null;
        }
        return io.github.yiqunfan.cubesandbox.model.SnapshotInfo.builder()
                .snapshotId(src.getSnapshotID())
                .names(src.getNames())
                .mode(src.getMode() == null ? null : SnapshotMode.fromValue(src.getMode().getValue()))
                .backend(src.getBackend())
                .remoteStatus(src.getRemoteStatus())
                .build();
    }

    /**
     * 将生成层 {@link SnapshotListItem} 转换为门面层 {@link io.github.yiqunfan.cubesandbox.model.SnapshotListItem}。
     *
     * @param src 生成层快照列表项（可为 {@code null}）
     * @return 门面层快照列表项；输入为 {@code null} 时返回 {@code null}
     */
    public static io.github.yiqunfan.cubesandbox.model.SnapshotListItem fromGenerated(SnapshotListItem src) {
        if (src == null) {
            return null;
        }
        return io.github.yiqunfan.cubesandbox.model.SnapshotListItem.builder()
                .snapshotId(src.getSnapshotID())
                .names(src.getNames())
                .status(src.getStatus())
                .mode(src.getMode() == null ? null : SnapshotMode.fromValue(src.getMode().getValue()))
                .backend(src.getBackend())
                .originSandboxId(src.getOriginSandboxID())
                .remoteStatus(src.getRemoteStatus())
                .createdAt(src.getCreatedAt())
                .updatedAt(src.getUpdatedAt())
                .build();
    }

    /**
     * 批量将生成层快照列表转换为门面层列表。
     *
     * @param src 生成层快照列表（为 {@code null} 时返回空不可变列表）
     * @return 门面层快照列表
     */
    public static List<io.github.yiqunfan.cubesandbox.model.SnapshotListItem> fromGeneratedList(List<SnapshotListItem> src) {
        if (src == null) {
            return Collections.emptyList();
        }
        return src.stream().map(SnapshotAdapter::fromGenerated).toList();
    }

    /**
     * 将生成层 {@link RollbackResponse} 转换为门面层 {@link io.github.yiqunfan.cubesandbox.model.RollbackResponse}。
     *
     * @param src 生成层回滚响应（可为 {@code null}）
     * @return 门面层回滚响应；输入为 {@code null} 时返回 {@code null}
     */
    public static io.github.yiqunfan.cubesandbox.model.RollbackResponse fromGenerated(RollbackResponse src) {
        if (src == null) {
            return null;
        }
        return io.github.yiqunfan.cubesandbox.model.RollbackResponse.builder()
                .operationId(src.getOperationID())
                .sandboxId(src.getSandboxID())
                .snapshotId(src.getSnapshotID())
                .status(src.getStatus())
                .build();
    }
}
