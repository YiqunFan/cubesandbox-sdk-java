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
 * Converts between public template DTOs and generated OpenAPI models.
 */
public final class TemplateAdapter {
    private TemplateAdapter() {
    }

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

    public static SetTemplateAliasRequest toGenerated(io.github.fanyiqun.cubesandbox.model.SetTemplateAliasRequest src) {
        SetTemplateAliasRequest target = new SetTemplateAliasRequest();
        if (src != null) {
            target.setAlias(src.getAlias());
        } else {
            target.setAlias(null);
        }
        return target;
    }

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

    public static List<io.github.fanyiqun.cubesandbox.model.TemplateSummary> fromGeneratedList(List<TemplateSummary> src) {
        if (src == null) {
            return Collections.emptyList();
        }
        return src.stream().map(TemplateAdapter::fromGenerated).toList();
    }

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

    public static io.github.fanyiqun.cubesandbox.model.TemplateAliasLookupResponse fromGenerated(TemplateAliasLookupResponse src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.TemplateAliasLookupResponse.builder()
                .templateId(src.getTemplateID())
                .isPublic(src.getPublic())
                .build();
    }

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
