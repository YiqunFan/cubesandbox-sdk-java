package io.github.fanyiqun.cubesandbox.client;

import io.github.fanyiqun.cubesandbox.internal.adapter.ApiExecutor;
import io.github.fanyiqun.cubesandbox.internal.adapter.TemplateAdapter;
import io.github.fanyiqun.cubesandbox.internal.generated.api.HandlersTemplatesApi;
import io.github.fanyiqun.cubesandbox.internal.generated.invoker.ApiClient;
import io.github.fanyiqun.cubesandbox.model.CreateTemplateRequest;
import io.github.fanyiqun.cubesandbox.model.DeleteTemplateRequest;
import io.github.fanyiqun.cubesandbox.model.SetTemplateAliasRequest;
import io.github.fanyiqun.cubesandbox.model.TemplateAliasLookupResponse;
import io.github.fanyiqun.cubesandbox.model.TemplateBuildJob;
import io.github.fanyiqun.cubesandbox.model.TemplateBuildStatus;
import io.github.fanyiqun.cubesandbox.model.TemplateCompatAdoptResponse;
import io.github.fanyiqun.cubesandbox.model.TemplateCompatMatrix;
import io.github.fanyiqun.cubesandbox.model.TemplateDetail;
import io.github.fanyiqun.cubesandbox.model.TemplateSummary;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Sub-client for template lifecycle, aliases, builds, build logs, and compatibility matrix endpoints.
 */
public final class TemplatesClient {
    private final HandlersTemplatesApi api;
    private final ApiExecutor executor;

    TemplatesClient(HandlersTemplatesApi api, ApiExecutor executor) {
        this.api = api;
        this.executor = executor;
    }

    /**
     * Lists all templates ({@code GET /templates}).
     *
     * @return list of template summaries
     */
    public List<TemplateSummary> list() {
        return list(null);
    }

    /**
     * Lists templates optionally filtered by instance type ({@code GET /templates}).
     *
     * @param instanceType optional CubeMaster {@code instance_type} filter
     * @return list of template summaries
     */
    public List<TemplateSummary> list(String instanceType) {
        return executor.execute(() -> TemplateAdapter.fromGeneratedList(api.listTemplates(instanceType)));
    }

    /**
     * Creates and starts building a new template from a container image ({@code POST /templates}).
     *
     * @param request template creation request
     * @return template build job envelope
     */
    public TemplateBuildJob create(CreateTemplateRequest request) {
        return executor.execute(() -> TemplateAdapter.fromGenerated(
                api.createTemplate(TemplateAdapter.toGenerated(request))));
    }

    /**
     * Looks up a template by its alias ({@code GET /templates/aliases/{alias}}).
     *
     * @param alias template alias
     * @return template alias lookup result
     */
    public TemplateAliasLookupResponse getByAlias(String alias) {
        requireNonBlank(alias, "alias");
        return executor.execute(() -> TemplateAdapter.fromGenerated(api.getTemplateByAlias(alias)));
    }

    /**
     * Retrieves the template compatibility matrix across nodes ({@code GET /templates/compat}).
     *
     * @return template compatibility matrix
     */
    public TemplateCompatMatrix getCompatMatrix() {
        return executor.execute(() -> TemplateAdapter.fromGenerated(api.templateCompat()));
    }

    /**
     * Adopts UNKNOWN replicas of a template to the current baseline ({@code POST /templates/compat/{templateId}/adopt-baseline}).
     *
     * @param templateId template identifier
     * @return adoption response containing updated count
     */
    public TemplateCompatAdoptResponse adoptCompatBaseline(String templateId) {
        requireNonBlank(templateId, "templateId");
        return executor.execute(() -> TemplateAdapter.fromGenerated(api.adoptTemplateCompatBaseline(templateId)));
    }

    /**
     * Retrieves detailed information for a template ({@code GET /templates/{templateId}}).
     *
     * @param templateId template identifier or alias
     * @return detailed template metadata
     */
    public TemplateDetail get(String templateId) {
        requireNonBlank(templateId, "templateId");
        return executor.execute(() -> TemplateAdapter.fromGenerated(api.getTemplate(templateId)));
    }

    /**
     * Triggers a template rebuild with an empty JSON body ({@code POST /templates/{templateId}}).
     *
     * @param templateId template identifier
     * @return rebuild job envelope
     */
    public TemplateBuildJob rebuild(String templateId) {
        return rebuild(templateId, Collections.emptyMap());
    }

    /**
     * Triggers a template rebuild ({@code POST /templates/{templateId}}).
     *
     * @param templateId template identifier
     * @param body optional free-form rebuild parameters
     * @return rebuild job envelope
     */
    public TemplateBuildJob rebuild(String templateId, Map<String, Object> body) {
        requireNonBlank(templateId, "templateId");
        Map<String, Object> payload = body != null ? body : Collections.emptyMap();
        return executor.execute(() -> TemplateAdapter.fromGenerated(api.rebuildTemplate(templateId, payload)));
    }

    /**
     * Deletes a template or snapshot ({@code DELETE /templates/{templateId}}).
     *
     * @param templateId template or snapshot identifier, alias, or name
     */
    public void delete(String templateId) {
        delete(templateId, null);
    }

    /**
     * Deletes a template or snapshot with optional query flags ({@code DELETE /templates/{templateId}}).
     *
     * @param templateId template or snapshot identifier, alias, or name
     * @param request optional deletion flags (such as {@code snapshotOnly} and {@code sync})
     */
    public void delete(String templateId, DeleteTemplateRequest request) {
        requireNonBlank(templateId, "templateId");
        String instanceType = request != null ? request.getInstanceType() : null;
        Boolean sync = request != null ? request.getSync() : null;
        Boolean snapshotOnly = request != null ? request.getSnapshotOnly() : null;
        executor.executeVoid(() -> api.deleteTemplate(templateId, instanceType, sync, snapshotOnly));
    }

    /**
     * Calls {@code PATCH /templates/{templateId}}.
     *
     * <p>Note: CubeAPI currently returns {@code 501 Not Implemented} on this endpoint; use {@link #rebuild(String)} instead.</p>
     *
     * @param templateId template identifier
     */
    public void update(String templateId) {
        requireNonBlank(templateId, "templateId");
        executor.executeVoid(() -> api.updateTemplate(templateId));
    }

    /**
     * Sets, updates, or clears a template alias ({@code PUT /templates/{templateId}/alias}).
     *
     * @param templateId template identifier or current alias
     * @param alias new alias, or {@code null}/empty to clear
     * @return updated template details
     */
    public TemplateDetail setAlias(String templateId, String alias) {
        return setAlias(templateId, SetTemplateAliasRequest.builder().alias(alias).build());
    }

    /**
     * Sets, updates, or clears a template alias ({@code PUT /templates/{templateId}/alias}).
     *
     * @param templateId template identifier or current alias
     * @param request alias update request
     * @return updated template details
     */
    public TemplateDetail setAlias(String templateId, SetTemplateAliasRequest request) {
        requireNonBlank(templateId, "templateId");
        return executor.execute(() -> TemplateAdapter.fromGenerated(
                api.setTemplateAlias(templateId, TemplateAdapter.toGenerated(request))));
    }

    /**
     * Starts an existing template build job ({@code POST /templates/{templateId}/builds/{buildId}}).
     *
     * @param templateId template identifier
     * @param buildId build identifier
     * @return build job envelope
     */
    public TemplateBuildJob startBuild(String templateId, String buildId) {
        requireNonBlank(templateId, "templateId");
        requireNonBlank(buildId, "buildId");
        return executor.execute(() -> TemplateAdapter.fromGenerated(api.startTemplateBuild(templateId, buildId)));
    }

    /**
     * Fetches the raw build logs payload for a template build ({@code GET /templates/{templateId}/builds/{buildId}/logs}).
     *
     * <p>Bypasses the generated {@code void} method so the response body is preserved intact while still applying
     * client authentication, timeouts, exception translation, and retry policy.</p>
     *
     * @param templateId template identifier
     * @param buildId build identifier
     * @return raw response body string (typically JSON)
     */
    public String getBuildLogs(String templateId, String buildId) {
        requireNonBlank(templateId, "templateId");
        requireNonBlank(buildId, "buildId");
        String path = "/templates/" + ApiClient.urlEncode(templateId)
                + "/builds/" + ApiClient.urlEncode(buildId) + "/logs";
        return executor.executeRawGet(path);
    }

    /**
     * Retrieves the status of a template build ({@code GET /templates/{templateId}/builds/{buildId}/status}).
     *
     * @param templateId template identifier
     * @param buildId build identifier
     * @return build status
     */
    public TemplateBuildStatus getBuildStatus(String templateId, String buildId) {
        requireNonBlank(templateId, "templateId");
        requireNonBlank(buildId, "buildId");
        return executor.execute(() -> TemplateAdapter.fromGenerated(api.getTemplateBuildStatus(templateId, buildId)));
    }

    private static void requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be null or blank");
        }
    }
}
