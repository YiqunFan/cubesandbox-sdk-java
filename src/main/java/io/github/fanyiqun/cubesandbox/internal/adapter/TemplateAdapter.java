package io.github.fanyiqun.cubesandbox.internal.adapter;

import io.github.fanyiqun.cubesandbox.internal.generated.model.CreateTemplateRequest;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SetTemplateAliasRequest;
import io.github.fanyiqun.cubesandbox.internal.generated.model.TemplateAliasLookupResponse;
import io.github.fanyiqun.cubesandbox.internal.generated.model.TemplateBuildJob;
import io.github.fanyiqun.cubesandbox.internal.generated.model.TemplateBuildStatus;
import io.github.fanyiqun.cubesandbox.internal.generated.model.TemplateCompatAdoptResponseView;
import io.github.fanyiqun.cubesandbox.internal.generated.model.TemplateCompatMatrixView;
import io.github.fanyiqun.cubesandbox.internal.generated.model.TemplateCompatRowView;
import io.github.fanyiqun.cubesandbox.internal.generated.model.TemplateCompatSummaryView;
import io.github.fanyiqun.cubesandbox.internal.generated.model.TemplateDetail;
import io.github.fanyiqun.cubesandbox.internal.generated.model.TemplateNodeCompatView;
import io.github.fanyiqun.cubesandbox.internal.generated.model.TemplateSummary;
import io.github.fanyiqun.cubesandbox.model.TemplateCompatAdoptResponse;
import io.github.fanyiqun.cubesandbox.model.TemplateCompatMatrix;
import io.github.fanyiqun.cubesandbox.model.TemplateCompatRow;
import io.github.fanyiqun.cubesandbox.model.TemplateCompatSummary;
import io.github.fanyiqun.cubesandbox.model.TemplateNodeCompat;

import java.util.Collections;
import java.util.List;

/**
 * 模板领域模型适配器，负责模板构建、别名、详情及兼容性矩阵在门面层与生成层之间的双向转换。
 */
public final class TemplateAdapter {
    private TemplateAdapter() {
    }

    /**
     * 将门面层创建模板请求转换为生成层 {@link CreateTemplateRequest}。
     *
     * <p>可选字段仅在非 {@code null} 时写入，以维持生成层 {@code JsonNullable.undefined()} 状态，
     * 防止未配置字段被误序列化为 {@code null}。</p>
     *
     * @param src 门面层创建模板请求（不可为 {@code null}）
     * @return 生成层创建模板请求
     * @throws IllegalArgumentException 当 {@code src} 为 {@code null} 时抛出
     */
    public static CreateTemplateRequest toGenerated(io.github.fanyiqun.cubesandbox.model.CreateTemplateRequest src) {
        if (src == null) {
            throw new IllegalArgumentException("CreateTemplateRequest must not be null");
        }
        CreateTemplateRequest target = new CreateTemplateRequest();
        target.setImage(src.getImage());
        if (src.getAlias() != null) {
            target.setAlias(src.getAlias());
        }
        if (src.getAllowInternetAccess() != null) {
            target.setAllowInternetAccess(src.getAllowInternetAccess());
        }
        if (src.getAllowOut() != null) {
            target.setAllowOut(src.getAllowOut());
        }
        if (src.getArgs() != null) {
            target.setArgs(src.getArgs());
        }
        if (src.getBackend() != null) {
            target.setBackend(src.getBackend());
        }
        if (src.getCommand() != null) {
            target.setCommand(src.getCommand());
        }
        if (src.getCpu() != null) {
            target.setCpu(src.getCpu());
        }
        if (src.getDenyOut() != null) {
            target.setDenyOut(src.getDenyOut());
        }
        if (src.getDns() != null) {
            target.setDns(src.getDns());
        }
        if (src.getEnableIvshmem() != null) {
            target.setEnableIvshmem(src.getEnableIvshmem());
        }
        if (src.getEnv() != null) {
            target.setEnv(src.getEnv());
        }
        if (src.getExposedPorts() != null) {
            target.setExposedPorts(src.getExposedPorts());
        }
        if (src.getInstanceType() != null) {
            target.setInstanceType(src.getInstanceType());
        }
        if (src.getMemory() != null) {
            target.setMemory(src.getMemory());
        }
        if (src.getName() != null) {
            target.setName(src.getName());
        }
        if (src.getNetworkType() != null) {
            target.setNetworkType(src.getNetworkType());
        }
        if (src.getNodes() != null) {
            target.setNodes(src.getNodes());
        }
        if (src.getProbePath() != null) {
            target.setProbePath(src.getProbePath());
        }
        if (src.getProbePort() != null) {
            target.setProbePort(src.getProbePort());
        }
        if (src.getRegistryPassword() != null) {
            target.setRegistryPassword(src.getRegistryPassword());
        }
        if (src.getRegistryUsername() != null) {
            target.setRegistryUsername(src.getRegistryUsername());
        }
        if (src.getTemplateId() != null) {
            target.setTemplateID(src.getTemplateId());
        }
        if (src.getUser() != null) {
            target.setUser(src.getUser());
        }
        if (src.getWithCubeCa() != null) {
            target.setWithCubeCa(src.getWithCubeCa());
        }
        if (src.getWritableLayerSize() != null) {
            target.setWritableLayerSize(src.getWritableLayerSize());
        }
        return target;
    }

    /**
     * 将门面层设置别名请求转换为生成层 {@link SetTemplateAliasRequest}。
     *
     * <p>此处刻意无条件调用 {@code target.setAlias(...)}（即便值为 {@code null}），
     * 使其在生成层被包装为 {@code JsonNullable.of(null)} 并序列化为 {@code {"alias": null}}，
     * 从而触发服务端清空当前别名的语义。</p>
     *
     * @param src 门面层别名设置请求（可为 {@code null}）
     * @return 生成层请求对象
     */
    public static SetTemplateAliasRequest toGenerated(io.github.fanyiqun.cubesandbox.model.SetTemplateAliasRequest src) {
        SetTemplateAliasRequest target = new SetTemplateAliasRequest();
        if (src != null) {
            target.setAlias(src.getAlias());
        } else {
            target.setAlias(null);
        }
        return target;
    }

    /**
     * 将生成层 {@link TemplateSummary} 转换为门面层 {@link io.github.fanyiqun.cubesandbox.model.TemplateSummary}。
     *
     * @param src 生成层模板摘要（可为 {@code null}）
     * @return 门面层模板摘要；输入为 {@code null} 时返回 {@code null}
     */
    public static io.github.fanyiqun.cubesandbox.model.TemplateSummary fromGenerated(TemplateSummary src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.TemplateSummary.builder()
                .templateId(src.getTemplateID())
                .isPublic(src.getPublic())
                .status(src.getStatus())
                .aliases(src.getAliases())
                .createdAt(src.getCreatedAt())
                .imageInfo(src.getImageInfo())
                .instanceType(src.getInstanceType())
                .jobId(src.getJobID())
                .lastError(src.getLastError())
                .version(src.getVersion())
                .build();
    }

    /**
     * 批量将生成层模板摘要列表转换为门面层列表。
     *
     * @param src 生成层模板摘要列表（为 {@code null} 时返回空不可变列表）
     * @return 门面层模板摘要列表
     */
    public static List<io.github.fanyiqun.cubesandbox.model.TemplateSummary> fromGeneratedList(List<TemplateSummary> src) {
        if (src == null) {
            return Collections.emptyList();
        }
        return src.stream().map(TemplateAdapter::fromGenerated).toList();
    }

    /**
     * 将生成层 {@link TemplateDetail} 转换为门面层 {@link io.github.fanyiqun.cubesandbox.model.TemplateDetail}。
     *
     * @param src 生成层模板详情（可为 {@code null}）
     * @return 门面层模板详情；输入为 {@code null} 时返回 {@code null}
     */
    public static io.github.fanyiqun.cubesandbox.model.TemplateDetail fromGenerated(TemplateDetail src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.TemplateDetail.builder()
                .templateId(src.getTemplateID())
                .isPublic(src.getPublic())
                .status(src.getStatus())
                .aliases(src.getAliases())
                .allowInternetAccess(src.getAllowInternetAccess())
                .createRequest(src.getCreateRequest())
                .createdAt(src.getCreatedAt())
                .instanceType(src.getInstanceType())
                .jobId(src.getJobID())
                .lastError(src.getLastError())
                .networkType(src.getNetworkType())
                .replicas(src.getReplicas())
                .version(src.getVersion())
                .build();
    }

    /**
     * 将生成层 {@link TemplateBuildJob} 转换为门面层 {@link io.github.fanyiqun.cubesandbox.model.TemplateBuildJob}。
     *
     * @param src 生成层构建任务信封（可为 {@code null}）
     * @return 门面层构建任务信封；输入为 {@code null} 时返回 {@code null}
     */
    public static io.github.fanyiqun.cubesandbox.model.TemplateBuildJob fromGenerated(TemplateBuildJob src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.TemplateBuildJob.builder()
                .jobId(src.getJobID())
                .templateId(src.getTemplateID())
                .status(src.getStatus())
                .phase(src.getPhase())
                .progress(src.getProgress())
                .errorMessage(src.getErrorMessage())
                .build();
    }

    /**
     * 将生成层 {@link TemplateBuildStatus} 转换为门面层 {@link io.github.fanyiqun.cubesandbox.model.TemplateBuildStatus}。
     *
     * @param src 生成层构建状态（可为 {@code null}）
     * @return 门面层构建状态；输入为 {@code null} 时返回 {@code null}
     */
    public static io.github.fanyiqun.cubesandbox.model.TemplateBuildStatus fromGenerated(TemplateBuildStatus src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.TemplateBuildStatus.builder()
                .buildId(src.getBuildID())
                .templateId(src.getTemplateID())
                .status(src.getStatus())
                .progress(src.getProgress())
                .message(src.getMessage())
                .build();
    }

    /**
     * 将生成层 {@link TemplateAliasLookupResponse} 转换为门面层 {@link io.github.fanyiqun.cubesandbox.model.TemplateAliasLookupResponse}。
     *
     * @param src 生成层别名查询响应（可为 {@code null}）
     * @return 门面层别名查询响应；输入为 {@code null} 时返回 {@code null}
     */
    public static io.github.fanyiqun.cubesandbox.model.TemplateAliasLookupResponse fromGenerated(TemplateAliasLookupResponse src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.TemplateAliasLookupResponse.builder()
                .templateId(src.getTemplateID())
                .isPublic(src.getPublic())
                .build();
    }

    /**
     * 将生成层 {@link TemplateCompatMatrixView} 转换为门面层 {@link TemplateCompatMatrix}。
     *
     * @param src 生成层兼容性矩阵视图（可为 {@code null}）
     * @return 门面层兼容性矩阵；输入为 {@code null} 时返回 {@code null}
     */
    public static TemplateCompatMatrix fromGenerated(TemplateCompatMatrixView src) {
        if (src == null) {
            return null;
        }
        List<TemplateCompatRow> rows = src.getTemplates() == null
                ? Collections.emptyList()
                : src.getTemplates().stream().map(TemplateAdapter::fromGenerated).toList();
        return TemplateCompatMatrix.builder()
                .summary(fromGenerated(src.getSummary()))
                .templates(rows)
                .build();
    }

    /**
     * 将生成层 {@link TemplateCompatAdoptResponseView} 转换为门面层 {@link TemplateCompatAdoptResponse}。
     *
     * @param src 生成层采纳基线响应视图（可为 {@code null}）
     * @return 门面层采纳基线响应；输入为 {@code null} 时返回 {@code null}
     */
    public static TemplateCompatAdoptResponse fromGenerated(TemplateCompatAdoptResponseView src) {
        if (src == null) {
            return null;
        }
        return TemplateCompatAdoptResponse.builder()
                .updated(src.getUpdated())
                .build();
    }

    private static TemplateCompatSummary fromGenerated(TemplateCompatSummaryView src) {
        if (src == null) {
            return null;
        }
        return TemplateCompatSummary.builder()
                .affectedNodes(src.getAffectedNodes())
                .missingReplicas(src.getMissingReplicas())
                .staleReplicas(src.getStaleReplicas())
                .staleTemplates(src.getStaleTemplates())
                .unknownReplicas(src.getUnknownReplicas())
                .build();
    }

    private static TemplateCompatRow fromGenerated(TemplateCompatRowView src) {
        if (src == null) {
            return null;
        }
        List<TemplateNodeCompat> nodes = src.getNodes() == null
                ? Collections.emptyList()
                : src.getNodes().stream().map(TemplateAdapter::fromGenerated).toList();
        return TemplateCompatRow.builder()
                .templateId(src.getTemplateID())
                .instanceType(src.getInstanceType())
                .overall(src.getOverall())
                .nodes(nodes)
                .build();
    }

    private static TemplateNodeCompat fromGenerated(TemplateNodeCompatView src) {
        if (src == null) {
            return null;
        }
        return TemplateNodeCompat.builder()
                .nodeId(src.getNodeID())
                .nodeIp(src.getNodeIP())
                .compatStatus(src.getCompatStatus())
                .boundAgentVersion(src.getBoundAgentVersion())
                .boundGuestImageVersion(src.getBoundGuestImageVersion())
                .boundKernelVersion(src.getBoundKernelVersion())
                .currentAgentVersion(src.getCurrentAgentVersion())
                .currentGuestImageVersion(src.getCurrentGuestImageVersion())
                .currentKernelVersion(src.getCurrentKernelVersion())
                .build();
    }
}
