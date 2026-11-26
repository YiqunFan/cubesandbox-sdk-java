package io.github.yiqunfan.cubesandbox.client;

import io.github.yiqunfan.cubesandbox.exception.CubeSandboxException;
import io.github.yiqunfan.cubesandbox.internal.adapter.ApiExecutor;
import io.github.yiqunfan.cubesandbox.internal.adapter.TemplateAdapter;
import io.github.yiqunfan.cubesandbox.internal.generated.api.HandlersTemplatesApi;
import io.github.yiqunfan.cubesandbox.internal.generated.invoker.ApiClient;
import io.github.yiqunfan.cubesandbox.model.CreateTemplateRequest;
import io.github.yiqunfan.cubesandbox.model.DeleteTemplateRequest;
import io.github.yiqunfan.cubesandbox.model.SetTemplateAliasRequest;
import io.github.yiqunfan.cubesandbox.model.TemplateAliasLookupResponse;
import io.github.yiqunfan.cubesandbox.model.TemplateBuildJob;
import io.github.yiqunfan.cubesandbox.model.TemplateBuildStatus;
import io.github.yiqunfan.cubesandbox.model.TemplateCompatAdoptResponse;
import io.github.yiqunfan.cubesandbox.model.TemplateCompatMatrix;
import io.github.yiqunfan.cubesandbox.model.TemplateDetail;
import io.github.yiqunfan.cubesandbox.model.TemplateSummary;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * 模板管理领域子客户端，涵盖模板 CRUD、别名管理、镜像构建、构建日志获取及节点兼容性矩阵等接口。
 */
public final class TemplatesClient {
    private final HandlersTemplatesApi api;
    private final ApiExecutor executor;

    TemplatesClient(HandlersTemplatesApi api, ApiExecutor executor) {
        this.api = api;
        this.executor = executor;
    }

    /**
     * 列出全部模板（{@code GET /templates}）。
     *
     * @return 模板摘要列表
     * @throws CubeSandboxException 当服务端返回错误或网络异常时抛出
     */
    public List<TemplateSummary> list() {
        return list(null);
    }

    /**
     * 按可选实例类型过滤并列出模板（{@code GET /templates}）。
     *
     * @param instanceType 可选 CubeMaster {@code instance_type} 过滤条件；为 {@code null} 时返回全部
     * @return 模板摘要列表
     * @throws CubeSandboxException 当服务端返回错误或网络异常时抛出
     */
    public List<TemplateSummary> list(String instanceType) {
        return executor.execute(() -> TemplateAdapter.fromGeneratedList(api.listTemplates(instanceType)));
    }

    /**
     * 基于容器镜像创建并触发模板构建任务（{@code POST /templates}）。
     *
     * @param request 创建模板请求参数（不可为 {@code null}，必须指定 {@code image}）
     * @return 异步构建任务信封 {@link TemplateBuildJob}
     * @throws IllegalArgumentException 当 {@code request} 为 {@code null} 时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public TemplateBuildJob create(CreateTemplateRequest request) {
        return executor.execute(() -> TemplateAdapter.fromGenerated(
                api.createTemplate(TemplateAdapter.toGenerated(request))));
    }

    /**
     * 根据模板别名反查模板 ID 与公开状态（{@code GET /templates/aliases/{alias}}）。
     *
     * @param alias 模板别名（不可为 null 或空白）
     * @return 别名查询结果 {@link TemplateAliasLookupResponse}
     * @throws IllegalArgumentException 当 {@code alias} 为 null 或空白时抛出
     * @throws CubeSandboxException     当别名不存在或请求失败时抛出
     */
    public TemplateAliasLookupResponse getByAlias(String alias) {
        requireNonBlank(alias, "alias");
        return executor.execute(() -> TemplateAdapter.fromGenerated(api.getTemplateByAlias(alias)));
    }

    /**
     * 获取全集群节点的模板兼容性矩阵（{@code GET /templates/compat}）。
     *
     * @return 模板兼容性矩阵 {@link TemplateCompatMatrix}
     * @throws CubeSandboxException 当服务端返回错误或网络异常时抛出
     */
    public TemplateCompatMatrix getCompatMatrix() {
        return executor.execute(() -> TemplateAdapter.fromGenerated(api.templateCompat()));
    }

    /**
     * 将指定模板处于 {@code UNKNOWN} 状态的副本采纳为当前基线（{@code POST /templates/compat/{templateId}/adopt-baseline}）。
     *
     * @param templateId 模板 ID（不可为 null 或空白）
     * @return 包含更新副本数量的响应 {@link TemplateCompatAdoptResponse}
     * @throws IllegalArgumentException 当 {@code templateId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public TemplateCompatAdoptResponse adoptCompatBaseline(String templateId) {
        requireNonBlank(templateId, "templateId");
        return executor.execute(() -> TemplateAdapter.fromGenerated(api.adoptTemplateCompatBaseline(templateId)));
    }

    /**
     * 查询单个模板的详细信息（{@code GET /templates/{templateId}}）。
     *
     * @param templateId 模板 ID 或别名（不可为 null 或空白）
     * @return 模板详细信息 {@link TemplateDetail}
     * @throws IllegalArgumentException 当 {@code templateId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当模板不存在或请求失败时抛出
     */
    public TemplateDetail get(String templateId) {
        requireNonBlank(templateId, "templateId");
        return executor.execute(() -> TemplateAdapter.fromGenerated(api.getTemplate(templateId)));
    }

    /**
     * 使用空请求体触发模板重建（{@code POST /templates/{templateId}}）。
     *
     * @param templateId 模板 ID（不可为 null 或空白）
     * @return 重建任务信封 {@link TemplateBuildJob}
     * @throws IllegalArgumentException 当 {@code templateId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public TemplateBuildJob rebuild(String templateId) {
        return rebuild(templateId, Collections.emptyMap());
    }

    /**
     * 触发模板重建（{@code POST /templates/{templateId}}）。
     *
     * @param templateId 模板 ID（不可为 null 或空白）
     * @param body       可选自由格式重建参数（为 {@code null} 时发送空对象）
     * @return 重建任务信封 {@link TemplateBuildJob}
     * @throws IllegalArgumentException 当 {@code templateId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public TemplateBuildJob rebuild(String templateId, Map<String, Object> body) {
        requireNonBlank(templateId, "templateId");
        Map<String, Object> payload = body != null ? body : Collections.emptyMap();
        return executor.execute(() -> TemplateAdapter.fromGenerated(api.rebuildTemplate(templateId, payload)));
    }

    /**
     * 删除指定模板或快照（{@code DELETE /templates/{templateId}}）。
     *
     * @param templateId 模板或快照的 ID、别名或名称（不可为 null 或空白）
     * @throws IllegalArgumentException 当 {@code templateId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public void delete(String templateId) {
        delete(templateId, null);
    }

    /**
     * 按可选查询标志删除指定模板或快照（{@code DELETE /templates/{templateId}}）。
     *
     * @param templateId 模板或快照的 ID、别名或名称（不可为 null 或空白）
     * @param request    可选删除选项（如 {@code snapshotOnly} 仅匹配快照、{@code sync} 同步等待完成）
     * @throws IllegalArgumentException 当 {@code templateId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public void delete(String templateId, DeleteTemplateRequest request) {
        requireNonBlank(templateId, "templateId");
        String instanceType = request != null ? request.getInstanceType() : null;
        Boolean sync = request != null ? request.getSync() : null;
        Boolean snapshotOnly = request != null ? request.getSnapshotOnly() : null;
        executor.executeVoid(() -> api.deleteTemplate(templateId, instanceType, sync, snapshotOnly));
    }

    /**
     * 调用模板部分更新接口（{@code PATCH /templates/{templateId}}）。
     *
     * <p>注意：CubeAPI 当前对该端点返回 {@code 501 Not Implemented}，实际重建模板请优先使用 {@link #rebuild(String)}。</p>
     *
     * @param templateId 模板 ID（不可为 null 或空白）
     * @throws IllegalArgumentException 当 {@code templateId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当服务端返回 {@code 501} 或其他错误时抛出
     */
    public void update(String templateId) {
        requireNonBlank(templateId, "templateId");
        executor.executeVoid(() -> api.updateTemplate(templateId));
    }

    /**
     * 设置、更新或清空模板别名（{@code PUT /templates/{templateId}/alias}）。
     *
     * @param templateId 模板 ID 或当前别名（不可为 null 或空白）
     * @param alias      新别名；传入 {@code null} 或空字符串表示清空当前别名
     * @return 更新后的模板详情 {@link TemplateDetail}
     * @throws IllegalArgumentException 当 {@code templateId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public TemplateDetail setAlias(String templateId, String alias) {
        return setAlias(templateId, SetTemplateAliasRequest.builder().alias(alias).build());
    }

    /**
     * 设置、更新或清空模板别名（{@code PUT /templates/{templateId}/alias}）。
     *
     * @param templateId 模板 ID 或当前别名（不可为 null 或空白）
     * @param request    别名更新请求（为 {@code null} 时等同于清空别名）
     * @return 更新后的模板详情 {@link TemplateDetail}
     * @throws IllegalArgumentException 当 {@code templateId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public TemplateDetail setAlias(String templateId, SetTemplateAliasRequest request) {
        requireNonBlank(templateId, "templateId");
        return executor.execute(() -> TemplateAdapter.fromGenerated(
                api.setTemplateAlias(templateId, TemplateAdapter.toGenerated(request))));
    }

    /**
     * 启动一个已存在的模板构建任务（{@code POST /templates/{templateId}/builds/{buildId}}）。
     *
     * @param templateId 模板 ID（不可为 null 或空白）
     * @param buildId    构建任务 ID（不可为 null 或空白）
     * @return 构建任务信封 {@link TemplateBuildJob}
     * @throws IllegalArgumentException 当 {@code templateId} 或 {@code buildId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public TemplateBuildJob startBuild(String templateId, String buildId) {
        requireNonBlank(templateId, "templateId");
        requireNonBlank(buildId, "buildId");
        return executor.execute(() -> TemplateAdapter.fromGenerated(api.startTemplateBuild(templateId, buildId)));
    }

    /**
     * 获取模板构建任务的原始日志正文（{@code GET /templates/{templateId}/builds/{buildId}/logs}）。
     *
     * <p>由于 OpenAPI 0.8.0 规范中该接口 200 响应未声明 schema，生成层 {@code HandlersTemplatesApi.getTemplateBuildLogs}
     * 方法签名为 {@code void} 并会排空丢弃响应流。因此本方法绕过生成层方法，改走 {@link ApiExecutor#executeRawGet(String)}
     * 直连底层 {@code HttpClient} 以完整保留响应正文，同时复用鉴权拦截器、超时、异常翻译与 {@code 503} 重试逻辑。</p>
     *
     * @param templateId 模板 ID（不可为 null 或空白）
     * @param buildId    构建任务 ID（不可为 null 或空白）
     * @return 原始响应正文字符串（通常为 JSON 文本）
     * @throws IllegalArgumentException 当 {@code templateId} 或 {@code buildId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public String getBuildLogs(String templateId, String buildId) {
        requireNonBlank(templateId, "templateId");
        requireNonBlank(buildId, "buildId");
        // 对路径变量进行 URL 编码，防止 templateId/buildId 中包含特殊字符（如空格、斜杠、# 等）破坏 URI 结构
        String path = "/templates/" + ApiClient.urlEncode(templateId)
                + "/builds/" + ApiClient.urlEncode(buildId) + "/logs";
        return executor.executeRawGet(path);
    }

    /**
     * 查询模板构建任务的当前进度与状态（{@code GET /templates/{templateId}/builds/{buildId}/status}）。
     *
     * @param templateId 模板 ID（不可为 null 或空白）
     * @param buildId    构建任务 ID（不可为 null 或空白）
     * @return 构建状态 {@link TemplateBuildStatus}
     * @throws IllegalArgumentException 当 {@code templateId} 或 {@code buildId} 为 null 或空白时抛出
     * @throws CubeSandboxException     当服务端返回错误或网络异常时抛出
     */
    public TemplateBuildStatus getBuildStatus(String templateId, String buildId) {
        requireNonBlank(templateId, "templateId");
        requireNonBlank(buildId, "buildId");
        return executor.execute(() -> TemplateAdapter.fromGenerated(api.getTemplateBuildStatus(templateId, buildId)));
    }

    /**
     * 防御性非空/非空白字符串校验。
     */
    private static void requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be null or blank");
        }
    }
}
