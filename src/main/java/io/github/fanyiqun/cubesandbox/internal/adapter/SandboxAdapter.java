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
 * 沙箱领域模型适配器。
 *
 * <p>负责沙箱创建（V1/V2）、连接、分叉、网络策略、日志、探针、重启状态及分叉结果等所有 DTO 的双向映射，
 * 并在内部屏蔽 {@code JsonNullable}、{@code SandboxAutoResume} 多态 {@code oneOf} 包装、
 * {@code EgressRulesInput / SandboxNetworkRulesInput} 双形态规则结构以及响应头分页游标提取细节。</p>
 */
public final class SandboxAdapter {
    private SandboxAdapter() {
    }

    /**
     * 将门面层 V1 创建沙箱请求转换为生成层 {@link NewSandbox}。
     *
     * <p>注：生成层可选字段多为 {@code JsonNullable}，此处仅在源字段非 {@code null} 时调用 setter，
     * 避免将未赋值字段错误标记为 {@code JsonNullable.of(null)} 而向服务端发送显式 {@code null}。</p>
     *
     * @param src 门面层创建沙箱请求（不可为 {@code null}）
     * @return 生成层请求对象
     * @throws IllegalArgumentException 当 {@code src} 为 {@code null} 时抛出
     */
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

    /**
     * 将门面层 V2 创建沙箱请求转换为生成层 {@link NewSandboxV2}。
     *
     * @param src 门面层 V2 创建沙箱请求（不可为 {@code null}）
     * @return 生成层请求对象
     * @throws IllegalArgumentException 当 {@code src} 为 {@code null} 时抛出
     */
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

    /**
     * 将门面层连接沙箱请求转换为生成层 {@link ConnectSandbox}。
     *
     * @param src 连接沙箱请求（可为 {@code null}）
     * @return 生成层请求对象
     */
    public static ConnectSandbox toGenerated(ConnectSandboxRequest src) {
        ConnectSandbox target = new ConnectSandbox();
        if (src != null && src.getTimeout() != null) {
            target.setTimeout(src.getTimeout());
        }
        return target;
    }

    /**
     * 将门面层 V2 连接沙箱请求转换为生成层 {@link ConnectSandboxV2}。
     *
     * @param src V2 连接沙箱请求（可为 {@code null}）
     * @return 生成层请求对象
     */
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

    /**
     * 将门面层分叉沙箱请求转换为生成层 {@link ForkRequest}。
     *
     * @param src 分叉请求（可为 {@code null}）
     * @return 生成层请求对象
     */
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

    /**
     * 将门面层更新网络策略请求转换为生成层 {@link UpdateSandboxNetworkRequest}。
     *
     * @param src 更新网络策略请求（可为 {@code null}）
     * @return 生成层请求对象
     */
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
        // 根据调用方提供的是规范 L7 规则列表还是 E2B host 映射，路由生成对应形态的 rules 载荷
        Object rulesPayload = toGeneratedRules(src.getRules(), src.getHostRules());
        if (rulesPayload != null) {
            target.setRules(rulesPayload);
        }
        return target;
    }

    /**
     * 将门面层续期请求转换为生成层 {@link RefreshRequest}。
     *
     * @param src 续期请求（可为 {@code null}）
     * @return 生成层请求对象
     */
    public static RefreshRequest toGenerated(RefreshSandboxRequest src) {
        RefreshRequest target = new RefreshRequest();
        if (src != null && src.getDuration() != null) {
            target.setDuration(src.getDuration());
        }
        return target;
    }

    /**
     * 将已弃用的门面层恢复沙箱请求转换为生成层 {@link ResumedSandbox}。
     *
     * @param src 恢复请求（可为 {@code null}）
     * @return 生成层请求对象
     */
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

    /**
     * 将门面层超时设置请求转换为生成层 {@link SetTimeoutRequest}。
     *
     * @param src 超时设置请求（不可为 {@code null}）
     * @return 生成层请求对象
     * @throws IllegalArgumentException 当 {@code src} 为 {@code null} 时抛出
     */
    public static SetTimeoutRequest toGenerated(SetSandboxTimeoutRequest src) {
        if (src == null) {
            throw new IllegalArgumentException("SetSandboxTimeoutRequest must not be null");
        }
        SetTimeoutRequest target = new SetTimeoutRequest();
        target.setTimeout(src.getTimeout());
        return target;
    }

    /**
     * 将生成层 {@link Sandbox} 转换为门面层 {@link io.github.fanyiqun.cubesandbox.model.Sandbox}。
     *
     * @param src 生成层沙箱连接信息（可为 {@code null}）
     * @return 门面层沙箱连接信息；输入为 {@code null} 时返回 {@code null}
     */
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

    /**
     * 将生成层 {@link ListedSandbox} 转换为门面层 {@link io.github.fanyiqun.cubesandbox.model.ListedSandbox}。
     *
     * @param src 生成层沙箱列表摘要项（可为 {@code null}）
     * @return 门面层沙箱列表摘要项；输入为 {@code null} 时返回 {@code null}
     */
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

    /**
     * 批量将生成层沙箱摘要列表转换为门面层列表。
     *
     * @param src 生成层沙箱摘要列表（为 {@code null} 时返回空不可变列表）
     * @return 门面层沙箱摘要列表
     */
    public static List<io.github.fanyiqun.cubesandbox.model.ListedSandbox> fromGeneratedListed(List<ListedSandbox> src) {
        if (src == null) {
            return Collections.emptyList();
        }
        return src.stream().map(SandboxAdapter::fromGenerated).toList();
    }

    /**
     * 将生成层 {@link SandboxDetail} 转换为门面层 {@link io.github.fanyiqun.cubesandbox.model.SandboxDetail}。
     *
     * @param src 生成层沙箱详情（可为 {@code null}）
     * @return 门面层沙箱详情；输入为 {@code null} 时返回 {@code null}
     */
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

    /**
     * 批量将生成层分叉结果列表转换为门面层列表。
     *
     * @param src 生成层分叉结果列表（为 {@code null} 时返回空不可变列表）
     * @return 门面层分叉结果列表
     */
    public static List<io.github.fanyiqun.cubesandbox.model.ForkResult> fromGeneratedForkResults(List<ForkResult> src) {
        if (src == null) {
            return Collections.emptyList();
        }
        return src.stream().map(SandboxAdapter::fromGenerated).toList();
    }

    /**
     * 将生成层 {@link ForkResult} 转换为门面层 {@link io.github.fanyiqun.cubesandbox.model.ForkResult}。
     *
     * @param src 生成层单项分叉结果（可为 {@code null}）
     * @return 门面层单项分叉结果；输入为 {@code null} 时返回 {@code null}
     */
    public static io.github.fanyiqun.cubesandbox.model.ForkResult fromGenerated(ForkResult src) {
        if (src == null) {
            return null;
        }
        return io.github.fanyiqun.cubesandbox.model.ForkResult.builder()
                .sandbox(fromGenerated(src.getSandbox()))
                .error(fromGenerated(src.getError()))
                .build();
    }

    /**
     * 将生成层旧版 {@link SandboxLogs} 转换为门面层 {@link io.github.fanyiqun.cubesandbox.model.SandboxLogs}。
     *
     * @param src 生成层旧版日志响应（可为 {@code null}）
     * @return 门面层日志响应；输入为 {@code null} 时返回 {@code null}
     */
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

    /**
     * 将生成层 {@link SandboxLogsV2Response} 转换为门面层 {@link io.github.fanyiqun.cubesandbox.model.SandboxLogsV2Response}。
     *
     * @param src 生成层 V2 日志响应（可为 {@code null}）
     * @return 门面层 V2 日志响应；输入为 {@code null} 时返回 {@code null}
     */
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

    /**
     * 大小写不敏感地从 HTTP 响应头 Map 中提取指定头部的首个非空白值。
     *
     * <p>主要用于 {@code listV2} 与 {@code SnapshotsClient.list} 提取分页游标 {@code x-next-token}，
     * 避免代理或网关修改响应头大小写导致漏取。</p>
     *
     * @param headers      HTTP 响应头映射
     * @param targetHeader 目标响应头名称
     * @return 首个非空白响应头值；未命中或值全为空白时返回 {@code null}
     */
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

    /**
     * 将门面层 {@link io.github.fanyiqun.cubesandbox.model.SandboxAutoResume} 适配为生成层多态 {@code oneOf} 模型。
     * 根据 {@code objectForm} 决定序列化为 {@code {"enabled": ...}} 对象还是裸布尔值。
     */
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

    /**
     * 处理网络规则的双形态结构（{@code EgressRulesInput / SandboxNetworkRulesInput}）：
     * <ul>
     *   <li>当 {@code rules} 非空时，转换为 CubeSandbox 规范的有序 L7 {@code List<EgressRule>}；</li>
     *   <li>否则当 {@code hostRules} 非空时，转换为 E2B 兼容的按 Host 分组的 {@code Map<String, List<E2BNetworkRule>>}。</li>
     * </ul>
     * 由于 OpenAPI 生成时通过 {@code schemaMapping} 将联合类型映射为 {@code Object}，此处返回匹配的对象交由 Jackson 序列化。
     */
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
