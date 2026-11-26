package io.github.fanyiqun.cubesandbox;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import io.github.fanyiqun.cubesandbox.client.CubeSandboxClient;
import io.github.fanyiqun.cubesandbox.model.CreateSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.CreateSandboxV2Request;
import io.github.fanyiqun.cubesandbox.model.CreateSnapshotRequest;
import io.github.fanyiqun.cubesandbox.model.CreateTemplateRequest;
import io.github.fanyiqun.cubesandbox.model.CreateVolumeRequest;
import io.github.fanyiqun.cubesandbox.model.CreateVolumeV2Request;
import io.github.fanyiqun.cubesandbox.model.DeleteTemplateRequest;
import io.github.fanyiqun.cubesandbox.model.EgressRule;
import io.github.fanyiqun.cubesandbox.model.EgressRuleAction;
import io.github.fanyiqun.cubesandbox.model.EgressRuleInject;
import io.github.fanyiqun.cubesandbox.model.EgressRuleMatch;
import io.github.fanyiqun.cubesandbox.model.ForkResult;
import io.github.fanyiqun.cubesandbox.model.ForkSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.GetSandboxLogsRequest;
import io.github.fanyiqun.cubesandbox.model.GetSandboxLogsV2Request;
import io.github.fanyiqun.cubesandbox.model.HealthResponse;
import io.github.fanyiqun.cubesandbox.model.ListSandboxesV2Request;
import io.github.fanyiqun.cubesandbox.model.ListSnapshotsRequest;
import io.github.fanyiqun.cubesandbox.model.ListedSandbox;
import io.github.fanyiqun.cubesandbox.model.LivenessHttpGet;
import io.github.fanyiqun.cubesandbox.model.LivenessProbe;
import io.github.fanyiqun.cubesandbox.model.LogLevel;
import io.github.fanyiqun.cubesandbox.model.NetworkHostRule;
import io.github.fanyiqun.cubesandbox.model.NetworkTransform;
import io.github.fanyiqun.cubesandbox.model.RefreshSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.RestartBackoff;
import io.github.fanyiqun.cubesandbox.model.RollbackResponse;
import io.github.fanyiqun.cubesandbox.model.RollbackSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.Sandbox;
import io.github.fanyiqun.cubesandbox.model.SandboxAutoResume;
import io.github.fanyiqun.cubesandbox.model.SandboxDetail;
import io.github.fanyiqun.cubesandbox.model.SandboxLifecycleConfig;
import io.github.fanyiqun.cubesandbox.model.SandboxLogs;
import io.github.fanyiqun.cubesandbox.model.SandboxLogsV2Response;
import io.github.fanyiqun.cubesandbox.model.SandboxNetworkConfig;
import io.github.fanyiqun.cubesandbox.model.SandboxOnTimeout;
import io.github.fanyiqun.cubesandbox.model.SandboxPage;
import io.github.fanyiqun.cubesandbox.model.SandboxState;
import io.github.fanyiqun.cubesandbox.model.SandboxVolumeMount;
import io.github.fanyiqun.cubesandbox.model.SnapshotInfo;
import io.github.fanyiqun.cubesandbox.model.SnapshotMode;
import io.github.fanyiqun.cubesandbox.model.SnapshotPage;
import io.github.fanyiqun.cubesandbox.model.TemplateAliasLookupResponse;
import io.github.fanyiqun.cubesandbox.model.TemplateBuildJob;
import io.github.fanyiqun.cubesandbox.model.TemplateBuildStatus;
import io.github.fanyiqun.cubesandbox.model.TemplateCompatAdoptResponse;
import io.github.fanyiqun.cubesandbox.model.TemplateCompatMatrix;
import io.github.fanyiqun.cubesandbox.model.TemplateDetail;
import io.github.fanyiqun.cubesandbox.model.TemplateSummary;
import io.github.fanyiqun.cubesandbox.model.UpdateSandboxNetworkRequest;
import io.github.fanyiqun.cubesandbox.model.Volume;
import io.github.fanyiqun.cubesandbox.model.VolumeAndToken;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.containing;
import static com.github.tomakehurst.wiremock.client.WireMock.delete;
import static com.github.tomakehurst.wiremock.client.WireMock.deleteRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.equalTo;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.matchingJsonPath;
import static com.github.tomakehurst.wiremock.client.WireMock.patch;
import static com.github.tomakehurst.wiremock.client.WireMock.post;
import static com.github.tomakehurst.wiremock.client.WireMock.postRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.put;
import static com.github.tomakehurst.wiremock.client.WireMock.putRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 基于 WireMock 的细粒度契约集成测试，按 5 个业务域 {@link Nested} 分组覆盖全部子客户端、
 * 门面 DTO 往返序列化、分页响应头（{@code x-next-token}）提取及未知 JSON 字段容错。
 */
class CubeSandboxClientMockTest {

    private WireMockServer wireMock;
    private CubeSandboxClient client;

    /** 启动本地 WireMock 服务并初始化带鉴权头与尾部斜杠的测试客户端。 */
    @BeforeEach
    void setUp() {
        wireMock = new WireMockServer(WireMockConfiguration.options().dynamicPort());
        wireMock.start();
        // 刻意在 baseUrl 末尾保留 "/" 以验证 CubeSandboxClient 的规范化裁剪逻辑
        client = CubeSandboxClient.builder()
                .baseUrl("http://localhost:" + wireMock.port() + "/cubeapi/v1/")
                .apiKey("my-api-key")
                .bearerToken("my-jwt-token")
                .timeout(Duration.ofSeconds(10))
                .maxRetries(2)
                .build();
    }

    /** 关闭本地 WireMock 服务释放动态端口。 */
    @AfterEach
    void tearDown() {
        if (wireMock != null) {
            wireMock.stop();
        }
    }

    /** 健康检查与基础请求头/BaseURL 规范化测试组。 */
    @Nested
    class HealthTests {
        /** 验证 {@code GET /health} 鉴权头注入、未知字段忽略及 {@code baseUrl} 末尾斜杠裁剪。 */
        @Test
        void healthCheckAndAuthHeaders() {
            wireMock.stubFor(get(urlEqualTo("/cubeapi/v1/health"))
                    .withHeader("X-API-Key", equalTo("my-api-key"))
                    .withHeader("Authorization", equalTo("Bearer my-jwt-token"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"status\":\"ok\",\"futureServerField\":\"ignored\"}")));

            HealthResponse response = client.health().check();
            assertEquals("ok", response.getStatus());
            assertEquals("http://localhost:" + wireMock.port() + "/cubeapi/v1", client.getBaseUrl());
        }
    }

    /** 沙箱创建、V1/V2 查询、分叉、日志与生命周期/网络变更测试组。 */
    @Nested
    class SandboxesTests {
        /** 验证全量创建选项（含 {@code SandboxAutoResume} 对象形式、L7 网络规则、探针、卷挂载）与未知字段忽略。 */
        @Test
        void createSandboxWithFullOptionsAndIgnoreUnknownFields() {
            wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/sandboxes"))
                    .withHeader("X-API-Key", equalTo("my-api-key"))
                    .withRequestBody(matchingJsonPath("$.templateID", equalTo("base")))
                    .withRequestBody(matchingJsonPath("$.autoResume.enabled", equalTo("true")))
                    .withRequestBody(matchingJsonPath("$.network.rules[0].name", equalTo("allow-openai")))
                    .willReturn(aResponse()
                            .withStatus(201)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{"
                                    + "\"templateID\":\"base\","
                                    + "\"sandboxID\":\"sbx-123\","
                                    + "\"clientID\":\"cli-1\","
                                    + "\"envdVersion\":\"0.8.0\","
                                    + "\"alias\":\"base-alias\","
                                    + "\"domain\":\"sbx-123.example.com\","
                                    + "\"envdAccessToken\":\"tok-envd\","
                                    + "\"trafficAccessToken\":\"tok-traffic\","
                                    + "\"unknownNewField\":\"future-value\""
                                    + "}")));

            Sandbox created = client.sandboxes().create(
                    CreateSandboxRequest.builder()
                            .templateId("base")
                            .timeout(300)
                            .allowInternetAccess(true)
                            .autoPause(true)
                            .autoResume(SandboxAutoResume.ofObject(true))
                            .lifecycle(SandboxLifecycleConfig.builder()
                                    .onTimeout(SandboxOnTimeout.PAUSE)
                                    .autoResume(true)
                                    .build())
                            .livenessProbe(LivenessProbe.builder()
                                    .httpGet(LivenessHttpGet.builder().path("/ready").port(8080).build())
                                    .failureThreshold(3)
                                    .build())
                            .restartBackoff(RestartBackoff.builder().maxRestarts(2).build())
                            .volumeMounts(List.of(SandboxVolumeMount.builder()
                                    .name("vol-data")
                                    .path("/mnt/data")
                                    .readOnly(true)
                                    .build()))
                            .network(SandboxNetworkConfig.builder()
                                    .allowOut(List.of("1.1.1.1/32"))
                                    .rules(List.of(EgressRule.builder()
                                            .name("allow-openai")
                                            .match(EgressRuleMatch.builder().host("api.openai.com").port(443).scheme("https").build())
                                            .action(EgressRuleAction.builder()
                                                    .allow(true)
                                                    .audit("metadata")
                                                    .inject(List.of(EgressRuleInject.builder()
                                                            .header("Authorization")
                                                            .secret("OPENAI_KEY")
                                                            .format("Bearer ${SECRET}")
                                                            .build()))
                                                    .build())
                                            .build()))
                                    .build())
                            .metadata(Map.of("team", "ai"))
                            .envVars(Map.of("ENV", "prod"))
                            .build()
            );
            assertEquals("sbx-123", created.getSandboxId());
            assertEquals("tok-envd", created.getEnvdAccessToken());
            assertEquals("sbx-123.example.com", created.getDomain());
        }

        /** 验证 V2 创建沙箱接口及其独有参数 {@code autoPauseMemory}。 */
        @Test
        void createSandboxV2() {
            wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/v2/sandboxes"))
                    .withRequestBody(matchingJsonPath("$.autoPauseMemory", equalTo("true")))
                    .willReturn(aResponse()
                            .withStatus(201)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"templateID\":\"base\",\"sandboxID\":\"sbx-v2\",\"clientID\":\"cli-1\",\"envdVersion\":\"0.8.0\"}")));

            Sandbox createdV2 = client.sandboxes().createV2(
                    CreateSandboxV2Request.builder().templateId("base").autoPauseMemory(true).build());
            assertEquals("sbx-v2", createdV2.getSandboxId());
        }

        /** 验证沙箱详情查询、V1 列表查询与 V2 分页查询（含 {@code x-next-token} 响应头提取）。 */
        @Test
        void getAndListSandboxesV1AndV2Pagination() {
            wireMock.stubFor(get(urlEqualTo("/cubeapi/v1/sandboxes/sbx-123"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{"
                                    + "\"templateID\":\"base\","
                                    + "\"sandboxID\":\"sbx-123\","
                                    + "\"clientID\":\"cli-1\","
                                    + "\"startedAt\":\"2026-11-26T08:00:00Z\","
                                    + "\"envdVersion\":\"0.8.0\","
                                    + "\"cpuCount\":2,"
                                    + "\"cpuMilli\":2000,"
                                    + "\"memoryMB\":1024,"
                                    + "\"state\":\"running\","
                                    + "\"restartStatus\":{\"restartCount\":1,\"restartPolicy\":\"OnFailure\",\"restartState\":\"healthy\"},"
                                    + "\"extraDetail\":\"ignored\""
                                    + "}")));
            SandboxDetail detail = client.sandboxes().get("sbx-123");
            assertEquals(SandboxState.RUNNING, detail.getState());
            assertEquals(2000, detail.getCpuMilli());
            assertEquals(1, detail.getRestartStatus().getRestartCount());

            wireMock.stubFor(get(urlPathEqualTo("/cubeapi/v1/sandboxes"))
                    .withQueryParam("metadata", equalTo("team=ai"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("[{\"templateID\":\"base\",\"sandboxID\":\"sbx-123\",\"clientID\":\"cli-1\","
                                    + "\"startedAt\":\"2026-11-26T08:00:00Z\",\"cpuCount\":2,\"memoryMB\":1024,"
                                    + "\"state\":\"pausing\",\"envdVersion\":\"0.8.0\"}]")));
            List<ListedSandbox> listed = client.sandboxes().list("team=ai");
            assertEquals(1, listed.size());
            assertEquals(SandboxState.PAUSING, listed.get(0).getState());

            wireMock.stubFor(get(urlPathEqualTo("/cubeapi/v1/v2/sandboxes"))
                    .withQueryParam("state", equalTo("running,paused"))
                    .withQueryParam("limit", equalTo("10"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withHeader("x-next-token", "cursor-abc")
                            .withBody("[{\"templateID\":\"base\",\"sandboxID\":\"sbx-123\",\"clientID\":\"cli-1\","
                                    + "\"startedAt\":\"2026-11-26T08:00:00Z\",\"cpuCount\":2,\"memoryMB\":1024,"
                                    + "\"state\":\"running\",\"envdVersion\":\"0.8.0\"}]")));
            SandboxPage page = client.sandboxes().listV2(
                    ListSandboxesV2Request.builder().state("running,paused").limit(10).build());
            assertEquals(1, page.getSandboxes().size());
            assertEquals("cursor-abc", page.getNextToken());
        }

        /** 验证沙箱批量分叉部分成功、部分失败时的结果解析。 */
        @Test
        void forkSandboxMixedSuccessAndError() {
            wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/sandboxes/sbx-123/fork"))
                    .willReturn(aResponse()
                            .withStatus(201)
                            .withHeader("Content-Type", "application/json")
                            .withBody("["
                                    + "{\"sandbox\":{\"templateID\":\"base\",\"sandboxID\":\"sbx-fork-1\",\"clientID\":\"cli-1\",\"envdVersion\":\"0.8.0\"}},"
                                    + "{\"error\":{\"code\":5001,\"message\":\"node out of memory\"}}"
                                    + "]")));

            List<ForkResult> forks = client.sandboxes().fork("sbx-123",
                    ForkSandboxRequest.builder().count(2).mode("full").timeout(600).build());
            assertEquals(2, forks.size());
            assertTrue(forks.get(0).isSuccess());
            assertEquals("sbx-fork-1", forks.get(0).getSandbox().getSandboxId());
            assertFalse(forks.get(1).isSuccess());
            assertEquals(5001, forks.get(1).getError().getCode());
        }

        /** 验证 V1 与 V2 沙箱日志接口及 {@link LogLevel} 枚举反序列化。 */
        @Test
        void getSandboxLogsV1AndV2() {
            wireMock.stubFor(get(urlPathEqualTo("/cubeapi/v1/sandboxes/sbx-123/logs"))
                    .withQueryParam("limit", equalTo("50"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{"
                                    + "\"logs\":[{\"timestamp\":\"2026-11-26T08:01:00Z\",\"line\":\"started\"}],"
                                    + "\"logEntries\":[{\"timestamp\":\"2026-11-26T08:01:00Z\",\"message\":\"started\",\"level\":\"info\",\"fields\":{\"k\":\"v\"}}]"
                                    + "}")));
            SandboxLogs logs = client.sandboxes().getLogs("sbx-123", GetSandboxLogsRequest.builder().limit(50).build());
            assertEquals(1, logs.getLogs().size());
            assertEquals(LogLevel.INFO, logs.getLogEntries().get(0).getLevel());

            wireMock.stubFor(get(urlPathEqualTo("/cubeapi/v1/v2/sandboxes/sbx-123/logs"))
                    .withQueryParam("direction", equalTo("forward"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"logs\":[{\"timestamp\":\"2026-11-26T08:02:00Z\",\"message\":\"ready\",\"level\":\"warn\",\"fields\":{}}]}")));
            SandboxLogsV2Response logsV2 = client.sandboxes().getLogsV2("sbx-123",
                    GetSandboxLogsV2Request.builder().direction("forward").build());
            assertEquals(LogLevel.WARN, logsV2.getLogs().get(0).getLevel());
        }

        /** 验证 E2B {@code hostRules} 网络策略更新、暂停、续期、超时修改与销毁。 */
        @Test
        void updateNetworkPauseRefreshTimeoutAndKill() {
            wireMock.stubFor(put(urlEqualTo("/cubeapi/v1/sandboxes/sbx-123/network"))
                    .withRequestBody(matchingJsonPath("$.rules['api.example.com'][0].transform.headers['X-Env']", equalTo("dev")))
                    .willReturn(aResponse().withStatus(204)));
            client.sandboxes().updateNetwork("sbx-123", UpdateSandboxNetworkRequest.builder()
                    .allowInternetAccess(true)
                    .hostRules(Map.of("api.example.com", List.of(
                            NetworkHostRule.builder()
                                    .transform(NetworkTransform.builder().headers(Map.of("X-Env", "dev")).build())
                                    .build())))
                    .build());
            wireMock.verify(putRequestedFor(urlEqualTo("/cubeapi/v1/sandboxes/sbx-123/network")));

            wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/sandboxes/sbx-123/pause")).willReturn(aResponse().withStatus(204)));
            wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/sandboxes/sbx-123/refreshes")).willReturn(aResponse().withStatus(204)));
            wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/sandboxes/sbx-123/timeout")).willReturn(aResponse().withStatus(204)));
            wireMock.stubFor(delete(urlEqualTo("/cubeapi/v1/sandboxes/sbx-123")).willReturn(aResponse().withStatus(204)));

            client.sandboxes().pause("sbx-123");
            client.sandboxes().refresh("sbx-123", RefreshSandboxRequest.builder().duration(120).build());
            client.sandboxes().setTimeout("sbx-123", 900);
            client.sandboxes().kill("sbx-123");
            wireMock.verify(deleteRequestedFor(urlEqualTo("/cubeapi/v1/sandboxes/sbx-123")));
        }
    }

    /** 快照创建、分页查询与回滚测试组。 */
    @Nested
    class SnapshotsTests {
        /** 验证快照创建、分页列表（含 {@code x-next-token} 提取与 {@link SnapshotMode}）及沙箱回滚接口。 */
        @Test
        void createListAndRollbackSnapshots() {
            wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/sandboxes/sbx-1/snapshots"))
                    .willReturn(aResponse()
                            .withStatus(201)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"snapshotID\":\"snap-1\",\"names\":[\"ckpt-1\"],\"mode\":\"full\",\"backend\":\"xfs\",\"extra\":\"ok\"}")));
            SnapshotInfo snap = client.snapshots().create("sbx-1",
                    CreateSnapshotRequest.builder().name("ckpt-1").mode(SnapshotMode.FULL).build());
            assertEquals("snap-1", snap.getSnapshotId());
            assertEquals(SnapshotMode.FULL, snap.getMode());

            wireMock.stubFor(get(urlPathEqualTo("/cubeapi/v1/snapshots"))
                    .withQueryParam("sandboxID", equalTo("sbx-1"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withHeader("x-next-token", "snap-next")
                            .withBody("[{\"snapshotID\":\"snap-1\",\"names\":[\"ckpt-1\"],\"status\":\"ready\",\"mode\":\"fs-only\"}]")));
            SnapshotPage snapPage = client.snapshots().list(ListSnapshotsRequest.builder().sandboxId("sbx-1").build());
            assertEquals(1, snapPage.getSnapshots().size());
            assertEquals("snap-next", snapPage.getNextToken());
            assertEquals(SnapshotMode.FS_ONLY, snapPage.getSnapshots().get(0).getMode());

            wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/sandboxes/sbx-1/rollback"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"operationID\":\"op-1\",\"sandboxID\":\"sbx-1\",\"snapshotID\":\"snap-1\",\"status\":\"done\"}")));
            RollbackResponse rollback = client.snapshots().rollback("sbx-1",
                    RollbackSandboxRequest.builder().snapshotId("snap-1").build());
            assertEquals("done", rollback.getStatus());
        }
    }

    /** 模板 CRUD、别名管理、构建任务、日志拉取与兼容性矩阵测试组。 */
    @Nested
    class TemplatesTests {
        /** 验证模板创建、列表、详情、别名查找/清空、重建、更新及按 {@code snapshotOnly} 删除。 */
        @Test
        void templateCrudAliasAndRebuild() {
            wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/templates"))
                    .willReturn(aResponse()
                            .withStatus(202)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"jobID\":\"job-1\",\"templateID\":\"tpl-1\",\"status\":\"running\",\"phase\":\"build\",\"progress\":10}")));
            TemplateBuildJob job = client.templates().create(
                    CreateTemplateRequest.builder().image("ubuntu:22.04").name("my-tpl").cpu(2000).memory(1024).build());
            assertEquals("tpl-1", job.getTemplateId());

            wireMock.stubFor(get(urlEqualTo("/cubeapi/v1/templates"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("[{\"templateID\":\"tpl-1\",\"public\":true,\"status\":\"ready\",\"aliases\":[\"my-tpl\"]}]")));
            List<TemplateSummary> templates = client.templates().list();
            assertEquals(1, templates.size());
            assertTrue(templates.get(0).getPublic());

            wireMock.stubFor(get(urlEqualTo("/cubeapi/v1/templates/tpl-1"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"templateID\":\"tpl-1\",\"public\":false,\"status\":\"ready\",\"aliases\":[\"my-tpl\"],\"replicas\":[{\"node\":\"n1\"}],\"extraField\":123}")));
            TemplateDetail tplDetail = client.templates().get("tpl-1");
            assertEquals(1, tplDetail.getReplicas().size());

            wireMock.stubFor(get(urlEqualTo("/cubeapi/v1/templates/aliases/my-tpl"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"templateID\":\"tpl-1\",\"public\":true}")));
            TemplateAliasLookupResponse aliasResp = client.templates().getByAlias("my-tpl");
            assertEquals("tpl-1", aliasResp.getTemplateId());

            wireMock.stubFor(put(urlEqualTo("/cubeapi/v1/templates/tpl-1/alias"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"templateID\":\"tpl-1\",\"public\":false,\"status\":\"ready\",\"aliases\":[]}")));
            assertEquals(0, client.templates().setAlias("tpl-1", (String) null).getAliases().size());

            wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/templates/tpl-1"))
                    .willReturn(aResponse()
                            .withStatus(202)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"jobID\":\"job-2\",\"templateID\":\"tpl-1\",\"status\":\"queued\",\"phase\":\"init\",\"progress\":0}")));
            assertEquals("job-2", client.templates().rebuild("tpl-1").getJobId());

            wireMock.stubFor(patch(urlEqualTo("/cubeapi/v1/templates/tpl-1")).willReturn(aResponse().withStatus(204)));
            client.templates().update("tpl-1");

            wireMock.stubFor(delete(urlPathEqualTo("/cubeapi/v1/templates/snap-1"))
                    .withQueryParam("snapshot_only", equalTo("true"))
                    .withQueryParam("sync", equalTo("true"))
                    .willReturn(aResponse().withStatus(204)));
            client.templates().delete("snap-1", DeleteTemplateRequest.builder().snapshotOnly(true).sync(true).build());
        }

        /** 验证模板启动构建、构建状态查询、原始构建日志获取与节点兼容性矩阵接口。 */
        @Test
        void templateBuildsLogsAndCompatMatrix() {
            wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/templates/tpl-1/builds/bld-1"))
                    .willReturn(aResponse()
                            .withStatus(202)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"jobID\":\"bld-1\",\"templateID\":\"tpl-1\",\"status\":\"running\",\"phase\":\"push\",\"progress\":50}")));
            assertEquals("bld-1", client.templates().startBuild("tpl-1", "bld-1").getJobId());

            wireMock.stubFor(get(urlEqualTo("/cubeapi/v1/templates/tpl-1/builds/bld-1/status"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"buildID\":\"bld-1\",\"templateID\":\"tpl-1\",\"status\":\"succeeded\",\"progress\":100,\"message\":\"done\"}")));
            TemplateBuildStatus buildStatus = client.templates().getBuildStatus("tpl-1", "bld-1");
            assertEquals(100, buildStatus.getProgress());

            wireMock.stubFor(get(urlEqualTo("/cubeapi/v1/templates/tpl-1/builds/bld-1/logs"))
                    .withHeader("X-API-Key", equalTo("my-api-key"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"entries\":[{\"line\":\"Building rootfs...\"}]}")));
            String rawLogs = client.templates().getBuildLogs("tpl-1", "bld-1");
            assertNotNull(rawLogs);
            assertTrue(rawLogs.contains("Building rootfs..."));

            wireMock.stubFor(get(urlEqualTo("/cubeapi/v1/templates/compat"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"summary\":{\"staleTemplates\":1,\"staleReplicas\":1,\"affectedNodes\":1,\"missingReplicas\":0,\"unknownReplicas\":0},"
                                    + "\"templates\":[{\"templateID\":\"tpl-1\",\"overall\":\"stale\",\"nodes\":[{\"nodeID\":\"node-1\",\"compatStatus\":\"stale\"}]}]}")));
            TemplateCompatMatrix matrix = client.templates().getCompatMatrix();
            assertEquals(1, matrix.getSummary().getStaleTemplates());
            assertEquals("node-1", matrix.getTemplates().get(0).getNodes().get(0).getNodeId());

            wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/templates/compat/tpl-1/adopt-baseline"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"updated\":2}")));
            TemplateCompatAdoptResponse adopted = client.templates().adoptCompatBaseline("tpl-1");
            assertEquals(2, adopted.getUpdated());
        }
    }

    /** 持久化卷创建（V1/V2）、列举、查询与删除测试组。 */
    @Nested
    class VolumesTests {
        /** 验证持久化卷 V1/V2 创建（含 {@code private_data} 映射）、列举、单卷查询与删除。 */
        @Test
        void volumeCreateV1V2ListGetAndDelete() {
            wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/volumes"))
                    .willReturn(aResponse()
                            .withStatus(201)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"volumeID\":\"vol-1\",\"name\":\"data\",\"token\":\"vtok-1\"}")));
            VolumeAndToken vol1 = client.volumes().create(CreateVolumeRequest.builder().name("data").driver("nfs").build());
            assertEquals("vtok-1", vol1.getToken());

            wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/v2/volumes"))
                    .withRequestBody(containing("\"private_data\":\"ref://secret\""))
                    .willReturn(aResponse()
                            .withStatus(201)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"volumeID\":\"vol-2\",\"name\":\"data-v2\",\"token\":\"vtok-2\"}")));
            VolumeAndToken vol2 = client.volumes().createV2(
                    CreateVolumeV2Request.builder().name("data-v2").driver("cos").privateData("ref://secret").build());
            assertEquals("vol-2", vol2.getVolumeId());
            wireMock.verify(postRequestedFor(urlEqualTo("/cubeapi/v1/v2/volumes")));

            wireMock.stubFor(get(urlEqualTo("/cubeapi/v1/volumes"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("[{\"volumeID\":\"vol-1\",\"name\":\"data\"}]")));
            List<Volume> volumes = client.volumes().list();
            assertEquals(1, volumes.size());

            wireMock.stubFor(get(urlEqualTo("/cubeapi/v1/volumes/vol-1"))
                    .willReturn(aResponse()
                            .withStatus(200)
                            .withHeader("Content-Type", "application/json")
                            .withBody("{\"volumeID\":\"vol-1\",\"name\":\"data\",\"token\":\"vtok-1\"}")));
            assertEquals("data", client.volumes().get("vol-1").getName());

            wireMock.stubFor(delete(urlEqualTo("/cubeapi/v1/volumes/vol-1")).willReturn(aResponse().withStatus(204)));
            client.volumes().delete("vol-1");
        }
    }
}
