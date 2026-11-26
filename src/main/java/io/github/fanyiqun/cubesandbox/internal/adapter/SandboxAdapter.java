package io.github.fanyiqun.cubesandbox.internal.adapter;

import io.github.fanyiqun.cubesandbox.internal.generated.model.ConnectSandbox;
import io.github.fanyiqun.cubesandbox.internal.generated.model.ConnectSandboxV2;
import io.github.fanyiqun.cubesandbox.internal.generated.model.E2BNetworkRule;
import io.github.fanyiqun.cubesandbox.internal.generated.model.E2BNetworkTransform;
import io.github.fanyiqun.cubesandbox.internal.generated.model.EgressRule;
import io.github.fanyiqun.cubesandbox.internal.generated.model.EgressRuleAction;
import io.github.fanyiqun.cubesandbox.internal.generated.model.EgressRuleInject;
import io.github.fanyiqun.cubesandbox.internal.generated.model.EgressRuleMatch;
import io.github.fanyiqun.cubesandbox.internal.generated.model.ForkError;
import io.github.fanyiqun.cubesandbox.internal.generated.model.ForkRequest;
import io.github.fanyiqun.cubesandbox.internal.generated.model.ForkResult;
import io.github.fanyiqun.cubesandbox.internal.generated.model.ListedSandbox;
import io.github.fanyiqun.cubesandbox.internal.generated.model.LivenessHTTPGet;
import io.github.fanyiqun.cubesandbox.internal.generated.model.LivenessProbe;
import io.github.fanyiqun.cubesandbox.internal.generated.model.LivenessTCP;
import io.github.fanyiqun.cubesandbox.internal.generated.model.NewSandbox;
import io.github.fanyiqun.cubesandbox.internal.generated.model.NewSandboxV2;
import io.github.fanyiqun.cubesandbox.internal.generated.model.RefreshRequest;
import io.github.fanyiqun.cubesandbox.internal.generated.model.RestartBackoff;
import io.github.fanyiqun.cubesandbox.internal.generated.model.RestartStatus;
import io.github.fanyiqun.cubesandbox.internal.generated.model.ResumedSandbox;
import io.github.fanyiqun.cubesandbox.internal.generated.model.Sandbox;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SandboxAutoResume;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SandboxAutoResumeOneOf;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SandboxDetail;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SandboxLifecycleConfig;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SandboxLog;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SandboxLogEntry;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SandboxLogs;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SandboxLogsV2Response;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SandboxNetworkConfig;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SandboxOnTimeout;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SandboxVolumeMount;
import io.github.fanyiqun.cubesandbox.internal.generated.model.SetTimeoutRequest;
import io.github.fanyiqun.cubesandbox.internal.generated.model.UpdateSandboxNetworkRequest;
import io.github.fanyiqun.cubesandbox.model.ConnectSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.ConnectSandboxV2Request;
import io.github.fanyiqun.cubesandbox.model.CreateSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.CreateSandboxV2Request;
import io.github.fanyiqun.cubesandbox.model.ForkSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.LogLevel;
import io.github.fanyiqun.cubesandbox.model.NetworkHostRule;
import io.github.fanyiqun.cubesandbox.model.NetworkTransform;
import io.github.fanyiqun.cubesandbox.model.RefreshSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.ResumeSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.SandboxState;
import io.github.fanyiqun.cubesandbox.model.SetSandboxTimeoutRequest;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Converts between public sandbox DTOs and generated OpenAPI models.
 */
public final class SandboxAdapter {
    private SandboxAdapter() {
    }

    public static NewSandbox toGenerated(CreateSandboxRequest src) {
        if (src == null) {
            throw new IllegalArgumentException("CreateSandboxRequest must not be null");
        }
        NewSandbox target = new NewSandbox();
        target.setTemplateID(src.getTemplateId());
        if (src.getTimeout() != null) {
            target.setTimeout(src.getTimeout());
        }
        if (src.getAllowInternetAccess() != null) {
            target.setAllowInternetAccess(src.getAllowInternetAccess());
        }
        if (src.getAutoPause() != null) {
            target.setAutoPause(src.getAutoPause());
        }
        if (src.getAutoResume() != null) {
            target.setAutoResume(toGenerated(src.getAutoResume()));
        }
        if (src.getBackend() != null) {
            target.setBackend(src.getBackend());
        }
        if (src.getDistributionScope() != null) {
            target.setDistributionScope(src.getDistributionScope());
        }
        if (src.getEnvVars() != null) {
            target.setEnvVars(new LinkedHashMap<>(src.getEnvVars()));
        }
        if (src.getLivenessProbe() != null) {
            target.setLivenessProbe(toGenerated(src.getLivenessProbe()));
        }
        if (src.getLifecycle() != null) {
            target.setLifecycle(toGenerated(src.getLifecycle()));
        }
        if (src.getMcp() != null) {
            target.setMcp(new LinkedHashMap<>(src.getMcp()));
        }
        if (src.getMetadata() != null) {
            target.setMetadata(new LinkedHashMap<>(src.getMetadata()));
        }
        if (src.getNetwork() != null) {
            target.setNetwork(toGenerated(src.getNetwork()));
        }
        if (src.getRestartBackoff() != null) {
            target.setRestartBackoff(toGenerated(src.getRestartBackoff()));
        }
        if (src.getRestartPolicy() != null) {
            target.setRestartPolicy(src.getRestartPolicy());
        }
        if (src.getSecure() != null) {
            target.setSecure(src.getSecure());
        }
        if (src.getVolumeMounts() != null) {
            target.setVolumeMounts(src.getVolumeMounts().stream().map(SandboxAdapter::toGenerated).toList());
        }
        return target;
    }

    public static NewSandboxV2 toGenerated(CreateSandboxV2Request src) {
        if (src == null) {
            throw new IllegalArgumentException("CreateSandboxV2Request must not be null");
        }
        NewSandboxV2 target = new NewSandboxV2();
        target.setTemplateID(src.getTemplateId());
        if (src.getTimeout() != null) {
            target.setTimeout(src.getTimeout());
        }
        if (src.getAllowInternetAccess() != null) {
            target.setAllowInternetAccess(src.getAllowInternetAccess());
        }
        if (src.getAutoPause() != null) {
            target.setAutoPause(src.getAutoPause());
        }
        if (src.getAutoPauseMemory() != null) {
            target.setAutoPauseMemory(src.getAutoPauseMemory());
        }
        if (src.getAutoResume() != null) {
            target.setAutoResume(toGenerated(src.getAutoResume()));
        }
        if (src.getBackend() != null) {
            target.setBackend(src.getBackend());
        }
        if (src.getDistributionScope() != null) {
            target.setDistributionScope(src.getDistributionScope());
        }
        if (src.getEnvVars() != null) {
            target.setEnvVars(new LinkedHashMap<>(src.getEnvVars()));
        }
        if (src.getLivenessProbe() != null) {
            target.setLivenessProbe(toGenerated(src.getLivenessProbe()));
        }
        if (src.getLifecycle() != null) {
            target.setLifecycle(toGenerated(src.getLifecycle()));
        }
        if (src.getMcp() != null) {
            target.setMcp(new LinkedHashMap<>(src.getMcp()));
        }
        if (src.getMetadata() != null) {
            target.setMetadata(new LinkedHashMap<>(src.getMetadata()));
        }
        if (src.getNetwork() != null) {
            target.setNetwork(toGenerated(src.getNetwork()));
        }
        if (src.getRestartBackoff() != null) {
            target.setRestartBackoff(toGenerated(src.getRestartBackoff()));
        }
        if (src.getRestartPolicy() != null) {
            target.setRestartPolicy(src.getRestartPolicy());
        }
        if (src.getSecure() != null) {
            target.setSecure(src.getSecure());
        }
        if (src.getVolumeMounts() != null) {
            target.setVolumeMounts(src.getVolumeMounts().stream().map(SandboxAdapter::toGenerated).toList());
        }
        return target;
    }

    public static ConnectSandbox toGenerated(ConnectSandboxRequest src) {
        ConnectSandbox target = new ConnectSandbox();
        if (src != null && src.getTimeout() != null) {
            target.setTimeout(src.getTimeout());
        }
        return target;
    }

    public static ConnectSandboxV2 toGenerated(ConnectSandboxV2Request src) {
        ConnectSandboxV2 target = new ConnectSandboxV2();
        if (src == null) {
            return target;
        }
        if (src.getTimeout() != null) {
            target.setTimeout(src.getTimeout());
        }
        if (src.getMemory() != null) {
            target.setMemory(src.getMemory());
        }
        return target;
    }

    public static ForkRequest toGenerated(ForkSandboxRequest src) {
        ForkRequest target = new ForkRequest();
        if (src == null) {
            return target;
        }
        if (src.getCount() != null) {
            target.setCount(src.getCount());
        }
        if (src.getMode() != null) {
            target.setMode(src.getMode());
        }
        if (src.getTimeout() != null) {
            target.setTimeout(src.getTimeout());
        }
        return target;
    }

    public static UpdateSandboxNetworkRequest toGenerated(
            io.github.fanyiqun.cubesandbox.model.UpdateSandboxNetworkRequest src) {
        UpdateSandboxNetworkRequest target = new UpdateSandboxNetworkRequest();
        if (src == null) {
            return target;
        }
        if (src.getAllowInternetAccess() != null) {
            target.setAllowInternetAccess(src.getAllowInternetAccess());
        }
        if (src.getAllowOut() != null) {
            target.setAllowOut(src.getAllowOut());
        }
        if (src.getAllowPublicTraffic() != null) {
            target.setAllowPublicTraffic(src.getAllowPublicTraffic());
        }
        if (src.getDenyOut() != null) {
            target.setDenyOut(src.getDenyOut());
        }
        if (src.getMaskRequestHost() != null) {
            target.setMaskRequestHost(src.getMaskRequestHost());
        }
        Object rulesPayload = toGeneratedRules(src.getRules(), src.getHostRules());
        if (rulesPayload != null) {
            target.setRules(rulesPayload);
        }
        return target;
    }

    public static RefreshRequest toGenerated(RefreshSandboxRequest src) {
        RefreshRequest target = new RefreshRequest();
        if (src != null && src.getDuration() != null) {
            target.setDuration(src.getDuration());
        }
        return target;
    }

    @SuppressWarnings("deprecation")
    public static ResumedSandbox toGenerated(ResumeSandboxRequest src) {
        ResumedSandbox target = new ResumedSandbox();
        if (src == null) {
            return target;
        }
        if (src.getAutoPause() != null) {
            target.setAutoPause(src.getAutoPause());
        }
        if (src.getTimeout() != null) {
            target.setTimeout(src.getTimeout());
        }
        return target;
    }

    public static SetTimeoutRequest toGenerated(SetSandboxTimeoutRequest src) {
        if (src == null) {
            throw new IllegalArgumentException("SetSandboxTimeoutRequest must not be null");
        }
        SetTimeoutRequest target = new SetTimeoutRequest();
        target.setTimeout(src.getTimeout());
        return target;
    }

    public static io.github.fanyiqun.cubesandbox.model.Sandbox fromGenerated(Sandbox src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.Sandbox.builder()
                .templateId(src.getTemplateID())
                .sandboxId(src.getSandboxID())
                .clientId(src.getClientID())
                .envdVersion(src.getEnvdVersion())
                .alias(src.getAlias())
                .domain(src.getDomain())
                .envdAccessToken(src.getEnvdAccessToken())
                .trafficAccessToken(src.getTrafficAccessToken())
                .build();
    }

    public static io.github.fanyiqun.cubesandbox.model.ListedSandbox fromGenerated(ListedSandbox src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.ListedSandbox.builder()
                .templateId(src.getTemplateID())
                .sandboxId(src.getSandboxID())
                .clientId(src.getClientID())
                .alias(src.getAlias())
                .startedAt(src.getStartedAt())
                .endAt(src.getEndAt())
                .cpuCount(src.getCpuCount())
                .cpuMilli(src.getCpuMilli())
                .memoryMb(src.getMemoryMB())
                .diskSizeMb(src.getDiskSizeMB())
                .state(src.getState() == null ? null : SandboxState.fromValue(src.getState().getValue()))
                .envdVersion(src.getEnvdVersion())
                .metadata(src.getMetadata())
                .restartStatus(fromGenerated(src.getRestartStatus()))
                .volumeMounts(fromGeneratedVolumeMounts(src.getVolumeMounts()))
                .build();
    }

    public static List<io.github.fanyiqun.cubesandbox.model.ListedSandbox> fromGeneratedListed(List<ListedSandbox> src) {
        if (src == null) {
            return Collections.emptyList();
        }
        return src.stream().map(SandboxAdapter::fromGenerated).toList();
    }

    public static io.github.fanyiqun.cubesandbox.model.SandboxDetail fromGenerated(SandboxDetail src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.SandboxDetail.builder()
                .templateId(src.getTemplateID())
                .sandboxId(src.getSandboxID())
                .clientId(src.getClientID())
                .alias(src.getAlias())
                .domain(src.getDomain())
                .envdAccessToken(src.getEnvdAccessToken())
                .envdVersion(src.getEnvdVersion())
                .startedAt(src.getStartedAt())
                .endAt(src.getEndAt())
                .cpuCount(src.getCpuCount())
                .cpuMilli(src.getCpuMilli())
                .memoryMb(src.getMemoryMB())
                .diskSizeMb(src.getDiskSizeMB())
                .state(src.getState() == null ? null : SandboxState.fromValue(src.getState().getValue()))
                .metadata(src.getMetadata())
                .restartStatus(fromGenerated(src.getRestartStatus()))
                .volumeMounts(fromGeneratedVolumeMounts(src.getVolumeMounts()))
                .build();
    }

    public static List<io.github.fanyiqun.cubesandbox.model.ForkResult> fromGeneratedForkResults(List<ForkResult> src) {
        if (src == null) {
            return Collections.emptyList();
        }
        return src.stream().map(SandboxAdapter::fromGenerated).toList();
    }

    public static io.github.fanyiqun.cubesandbox.model.ForkResult fromGenerated(ForkResult src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.ForkResult.builder()
                .sandbox(fromGenerated(src.getSandbox()))
                .error(fromGenerated(src.getError()))
                .build();
    }

    public static io.github.fanyiqun.cubesandbox.model.SandboxLogs fromGenerated(SandboxLogs src) {
        if (src == null) {
            return null;
        }
        List<io.github.fanyiqun.cubesandbox.model.SandboxLog> logs = src.getLogs() == null
                ? Collections.emptyList()
                : src.getLogs().stream().map(SandboxAdapter::fromGenerated).toList();
        List<io.github.fanyiqun.cubesandbox.model.SandboxLogEntry> entries = src.getLogEntries() == null
                ? Collections.emptyList()
                : src.getLogEntries().stream().map(SandboxAdapter::fromGenerated).toList();
        return io.github.fanyiqun.cubesandbox.model.SandboxLogs.builder()
                .logs(logs)
                .logEntries(entries)
                .build();
    }

    public static io.github.fanyiqun.cubesandbox.model.SandboxLogsV2Response fromGenerated(SandboxLogsV2Response src) {
        if (src == null) {
            return null;
        }
        List<io.github.fanyiqun.cubesandbox.model.SandboxLogEntry> entries = src.getLogs() == null
                ? Collections.emptyList()
                : src.getLogs().stream().map(SandboxAdapter::fromGenerated).toList();
        return io.github.fanyiqun.cubesandbox.model.SandboxLogsV2Response.builder()
                .logs(entries)
                .build();
    }

    public static String extractHeader(Map<String, List<String>> headers, String targetHeader) {
        if (headers == null || targetHeader == null) {
            return null;
        }
        for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
            if (entry.getKey() != null && entry.getKey().equalsIgnoreCase(targetHeader)) {
                List<String> values = entry.getValue();
                if (values != null && !values.isEmpty()) {
                    String first = values.get(0);
                    return (first == null || first.isBlank()) ? null : first;
                }
            }
        }
        return null;
    }

    private static SandboxAutoResume toGenerated(io.github.fanyiqun.cubesandbox.model.SandboxAutoResume src) {
        if (src.isObjectForm()) {
            return new SandboxAutoResume(new SandboxAutoResumeOneOf().enabled(src.isEnabled()));
        }
        return new SandboxAutoResume(src.isEnabled());
    }

    private static LivenessProbe toGenerated(io.github.fanyiqun.cubesandbox.model.LivenessProbe src) {
        LivenessProbe target = new LivenessProbe();
        if (src.getFailureThreshold() != null) {
            target.setFailureThreshold(src.getFailureThreshold());
        }
        if (src.getInitialDelaySecond() != null) {
            target.setInitialDelaySecond(src.getInitialDelaySecond());
        }
        if (src.getPeriodSecond() != null) {
            target.setPeriodSecond(src.getPeriodSecond());
        }
        if (src.getProbeTimeoutSecond() != null) {
            target.setProbeTimeoutSecond(src.getProbeTimeoutSecond());
        }
        if (src.getHttpGet() != null) {
            LivenessHTTPGet httpGet = new LivenessHTTPGet();
            httpGet.setPort(src.getHttpGet().getPort());
            if (src.getHttpGet().getPath() != null) {
                httpGet.setPath(src.getHttpGet().getPath());
            }
            target.setHttpGet(httpGet);
        }
        if (src.getTcpSocket() != null) {
            LivenessTCP tcp = new LivenessTCP();
            tcp.setPort(src.getTcpSocket().getPort());
            target.setTcpSocket(tcp);
        }
        return target;
    }

    private static SandboxLifecycleConfig toGenerated(io.github.fanyiqun.cubesandbox.model.SandboxLifecycleConfig src) {
        SandboxLifecycleConfig target = new SandboxLifecycleConfig();
        if (src.getAutoResume() != null) {
            target.setAutoResume(src.getAutoResume());
        }
        if (src.getOnTimeout() != null) {
            target.setOnTimeout(SandboxOnTimeout.fromValue(src.getOnTimeout().getValue()));
        }
        return target;
    }

    private static SandboxNetworkConfig toGenerated(io.github.fanyiqun.cubesandbox.model.SandboxNetworkConfig src) {
        SandboxNetworkConfig target = new SandboxNetworkConfig();
        if (src.getAllowOut() != null) {
            target.setAllowOut(src.getAllowOut());
        }
        if (src.getAllowPublicTraffic() != null) {
            target.setAllowPublicTraffic(src.getAllowPublicTraffic());
        }
        if (src.getDenyOut() != null) {
            target.setDenyOut(src.getDenyOut());
        }
        if (src.getMaskRequestHost() != null) {
            target.setMaskRequestHost(src.getMaskRequestHost());
        }
        Object rulesPayload = toGeneratedRules(src.getRules(), src.getHostRules());
        if (rulesPayload != null) {
            target.setRules(rulesPayload);
        }
        return target;
    }

    private static Object toGeneratedRules(
            List<io.github.fanyiqun.cubesandbox.model.EgressRule> rules,
            Map<String, List<NetworkHostRule>> hostRules) {
        if (rules != null) {
            return rules.stream().map(SandboxAdapter::toGenerated).toList();
        }
        if (hostRules != null) {
            Map<String, List<E2BNetworkRule>> mapped = new LinkedHashMap<>();
            hostRules.forEach((host, list) -> mapped.put(
                    host,
                    list == null ? null : list.stream().map(SandboxAdapter::toGenerated).toList()
            ));
            return mapped;
        }
        return null;
    }

    private static EgressRule toGenerated(io.github.fanyiqun.cubesandbox.model.EgressRule src) {
        EgressRule target = new EgressRule();
        target.setName(src.getName());
        if (src.getMatch() != null) {
            EgressRuleMatch match = new EgressRuleMatch();
            if (src.getMatch().getHost() != null) {
                match.setHost(src.getMatch().getHost());
            }
            if (src.getMatch().getMethod() != null) {
                match.setMethod(src.getMatch().getMethod());
            }
            if (src.getMatch().getPath() != null) {
                match.setPath(src.getMatch().getPath());
            }
            if (src.getMatch().getPort() != null) {
                match.setPort(src.getMatch().getPort());
            }
            if (src.getMatch().getScheme() != null) {
                match.setScheme(src.getMatch().getScheme());
            }
            if (src.getMatch().getSni() != null) {
                match.setSni(src.getMatch().getSni());
            }
            target.setMatch(match);
        }
        if (src.getAction() != null) {
            EgressRuleAction action = new EgressRuleAction();
            action.setAllow(src.getAction().getAllow());
            if (src.getAction().getAudit() != null) {
                action.setAudit(src.getAction().getAudit());
            }
            if (src.getAction().getInject() != null) {
                action.setInject(src.getAction().getInject().stream().map(SandboxAdapter::toGenerated).toList());
            }
            target.setAction(action);
        }
        return target;
    }

    private static EgressRuleInject toGenerated(io.github.fanyiqun.cubesandbox.model.EgressRuleInject src) {
        EgressRuleInject target = new EgressRuleInject();
        target.setHeader(src.getHeader());
        target.setSecret(src.getSecret());
        if (src.getFormat() != null) {
            target.setFormat(src.getFormat());
        }
        return target;
    }

    private static E2BNetworkRule toGenerated(NetworkHostRule src) {
        E2BNetworkRule target = new E2BNetworkRule();
        if (src != null && src.getTransform() != null) {
            E2BNetworkTransform transform = new E2BNetworkTransform();
            NetworkTransform srcTransform = src.getTransform();
            if (srcTransform.getHeaders() != null) {
                transform.setHeaders(new LinkedHashMap<>(srcTransform.getHeaders()));
            }
            target.setTransform(transform);
        }
        return target;
    }

    private static RestartBackoff toGenerated(io.github.fanyiqun.cubesandbox.model.RestartBackoff src) {
        RestartBackoff target = new RestartBackoff();
        if (src.getInitialIntervalSecond() != null) {
            target.setInitialIntervalSecond(src.getInitialIntervalSecond());
        }
        if (src.getJitter() != null) {
            target.setJitter(src.getJitter());
        }
        if (src.getMaxIntervalSecond() != null) {
            target.setMaxIntervalSecond(src.getMaxIntervalSecond());
        }
        if (src.getMaxRestarts() != null) {
            target.setMaxRestarts(src.getMaxRestarts());
        }
        if (src.getMultiplier() != null) {
            target.setMultiplier(src.getMultiplier());
        }
        if (src.getStableDurationSecond() != null) {
            target.setStableDurationSecond(src.getStableDurationSecond());
        }
        return target;
    }

    private static SandboxVolumeMount toGenerated(io.github.fanyiqun.cubesandbox.model.SandboxVolumeMount src) {
        SandboxVolumeMount target = new SandboxVolumeMount();
        target.setName(src.getName());
        target.setPath(src.getPath());
        if (src.getReadOnly() != null) {
            target.setReadOnly(src.getReadOnly());
        }
        return target;
    }

    private static io.github.fanyiqun.cubesandbox.model.RestartStatus fromGenerated(RestartStatus src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.RestartStatus.builder()
                .lastExitCode(src.getLastExitCode())
                .lastExitReason(src.getLastExitReason())
                .lastFailedRestartAt(src.getLastFailedRestartAt())
                .lastRestartAt(src.getLastRestartAt())
                .lastSuccessfulRestartAt(src.getLastSuccessfulRestartAt())
                .nextRestartAt(src.getNextRestartAt())
                .restartCount(src.getRestartCount())
                .restartPolicy(src.getRestartPolicy())
                .restartState(src.getRestartState())
                .build();
    }

    private static List<io.github.fanyiqun.cubesandbox.model.SandboxVolumeMount> fromGeneratedVolumeMounts(
            List<SandboxVolumeMount> src) {
        if (src == null) {
            return null;
        }
        return src.stream().map(m -> io.github.fanyiqun.cubesandbox.model.SandboxVolumeMount.builder()
                .name(m.getName())
                .path(m.getPath())
                .readOnly(m.getReadOnly())
                .build()).toList();
    }

    private static io.github.fanyiqun.cubesandbox.model.ForkError fromGenerated(ForkError src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.ForkError.builder()
                .code(src.getCode())
                .message(src.getMessage())
                .build();
    }

    private static io.github.fanyiqun.cubesandbox.model.SandboxLog fromGenerated(SandboxLog src) {
        return io.github.fanyiqun.cubesandbox.model.SandboxLog.builder()
                .timestamp(src.getTimestamp())
                .line(src.getLine())
                .build();
    }

    private static io.github.fanyiqun.cubesandbox.model.SandboxLogEntry fromGenerated(SandboxLogEntry src) {
        return io.github.fanyiqun.cubesandbox.model.SandboxLogEntry.builder()
                .timestamp(src.getTimestamp())
                .message(src.getMessage())
                .level(src.getLevel() == null ? null : LogLevel.fromValue(src.getLevel().getValue()))
                .fields(src.getFields())
                .build();
    }
}
