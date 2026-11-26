package io.github.fanyiqun.cubesandbox;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import io.github.fanyiqun.cubesandbox.client.CubeSandboxClient;
import io.github.fanyiqun.cubesandbox.exception.CubeSandboxException;
import io.github.fanyiqun.cubesandbox.model.ConnectSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.ConnectSandboxV2Request;
import io.github.fanyiqun.cubesandbox.model.CreateSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.CreateSnapshotRequest;
import io.github.fanyiqun.cubesandbox.model.ResumeSandboxRequest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.delete;
import static com.github.tomakehurst.wiremock.client.WireMock.deleteRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.getRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.post;
import static com.github.tomakehurst.wiremock.client.WireMock.postRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
import static com.github.tomakehurst.wiremock.stubbing.Scenario.STARTED;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests verifying {@code ApiError} exception mapping and {@code 503 + Retry-After} automatic retries.
 */
class RetryAndErrorHandlingTest {

    private WireMockServer wireMock;
    private CubeSandboxClient client;

    @BeforeEach
    void setUp() {
        wireMock = new WireMockServer(WireMockConfiguration.options().dynamicPort());
        wireMock.start();
        client = CubeSandboxClient.builder()
                .baseUrl("http://localhost:" + wireMock.port() + "/cubeapi/v1")
                .apiKey("secret-key")
                .timeout(Duration.ofSeconds(5))
                .maxRetries(2)
                .build();
    }

    @AfterEach
    void tearDown() {
        if (wireMock != null) {
            wireMock.stop();
        }
    }

    @Test
    void builderValidationRejectsInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> CubeSandboxClient.builder().build());
        assertThrows(IllegalArgumentException.class, () -> CubeSandboxClient.builder().baseUrl(" ").build());
        assertThrows(IllegalArgumentException.class, () -> CubeSandboxClient.builder().baseUrl("/cubeapi/v1").build());
        assertThrows(IllegalArgumentException.class, () -> CubeSandboxClient.builder().maxRetries(-1));
        assertThrows(IllegalArgumentException.class, () -> CubeSandboxClient.builder().timeout(Duration.ZERO));
    }

    @Test
    void translates400404409500ApiErrorsAnd408EmptyBody() {
        stubApiError("GET", "/cubeapi/v1/sandboxes/bad", 400, 4001, "invalid metadata filter");
        CubeSandboxException ex400 = assertThrows(CubeSandboxException.class,
                () -> client.sandboxes().get("bad"));
        assertEquals(400, ex400.getStatusCode());
        assertEquals(4001, ex400.getErrorCode());
        assertEquals("invalid metadata filter", ex400.getMessage());

        stubApiError("GET", "/cubeapi/v1/sandboxes/missing", 404, 4040, "sandbox not found");
        CubeSandboxException ex404 = assertThrows(CubeSandboxException.class,
                () -> client.sandboxes().get("missing"));
        assertEquals(404, ex404.getStatusCode());
        assertEquals(4040, ex404.getErrorCode());
        assertEquals("sandbox not found", ex404.getMessage());

        stubApiError("POST", "/cubeapi/v1/sandboxes", 409, 4091, "template state conflict");
        CubeSandboxException ex409 = assertThrows(CubeSandboxException.class,
                () -> client.sandboxes().create(CreateSandboxRequest.builder().templateId("tpl-1").build()));
        assertEquals(409, ex409.getStatusCode());
        assertEquals(4091, ex409.getErrorCode());
        assertEquals("template state conflict", ex409.getMessage());

        stubApiError("GET", "/cubeapi/v1/volumes/vol-1", 500, 5000, "internal backend failure");
        CubeSandboxException ex500 = assertThrows(CubeSandboxException.class,
                () -> client.volumes().get("vol-1"));
        assertEquals(500, ex500.getStatusCode());
        assertEquals(5000, ex500.getErrorCode());
        assertEquals("internal backend failure", ex500.getMessage());

        wireMock.stubFor(delete(urlEqualTo("/cubeapi/v1/sandboxes/timeout-sbx"))
                .willReturn(aResponse().withStatus(408)));
        CubeSandboxException ex408 = assertThrows(CubeSandboxException.class,
                () -> client.sandboxes().kill("timeout-sbx"));
        assertEquals(408, ex408.getStatusCode());
        assertNull(ex408.getErrorCode());
        assertNotNull(ex408.getMessage());
    }

    @Test
    void retriesKillOn503WithRetryAfterAndSucceeds() {
        wireMock.stubFor(delete(urlEqualTo("/cubeapi/v1/sandboxes/sbx-retry"))
                .inScenario("kill-retry")
                .whenScenarioStateIs(STARTED)
                .willReturn(aResponse()
                        .withStatus(503)
                        .withHeader("Content-Type", "application/json")
                        .withHeader("Retry-After", "0")
                        .withBody("{\"code\":503,\"message\":\"sandbox is pausing\"}"))
                .willSetStateTo("attempt-2"));

        wireMock.stubFor(delete(urlEqualTo("/cubeapi/v1/sandboxes/sbx-retry"))
                .inScenario("kill-retry")
                .whenScenarioStateIs("attempt-2")
                .willReturn(aResponse()
                        .withStatus(503)
                        .withHeader("Content-Type", "application/json")
                        .withHeader("Retry-After", "0")
                        .withBody("{\"code\":503,\"message\":\"still pausing\"}"))
                .willSetStateTo("attempt-3"));

        wireMock.stubFor(delete(urlEqualTo("/cubeapi/v1/sandboxes/sbx-retry"))
                .inScenario("kill-retry")
                .whenScenarioStateIs("attempt-3")
                .willReturn(aResponse().withStatus(204)));

        client.sandboxes().kill("sbx-retry");
        wireMock.verify(3, deleteRequestedFor(urlEqualTo("/cubeapi/v1/sandboxes/sbx-retry")));
    }

    @Test
    @SuppressWarnings("deprecation")
    void retriesConnectConnectV2ResumeAndBuildLogsOn503WithRetryAfter() {
        wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/sandboxes/sbx-conn/connect"))
                .inScenario("connect-retry")
                .whenScenarioStateIs(STARTED)
                .willReturn(aResponse()
                        .withStatus(503)
                        .withHeader("Content-Type", "application/json")
                        .withHeader("Retry-After", "0")
                        .withBody("{\"code\":503,\"message\":\"settling\"}"))
                .willSetStateTo("ok"));
        wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/sandboxes/sbx-conn/connect"))
                .inScenario("connect-retry")
                .whenScenarioStateIs("ok")
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"templateID\":\"base\",\"sandboxID\":\"sbx-conn\",\"clientID\":\"cli-1\",\"envdVersion\":\"0.1.0\"}")));

        assertEquals("sbx-conn", client.sandboxes().connect("sbx-conn",
                ConnectSandboxRequest.builder().timeout(300).build()).getSandboxId());
        wireMock.verify(2, postRequestedFor(urlEqualTo("/cubeapi/v1/sandboxes/sbx-conn/connect")));

        wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/v2/sandboxes/sbx-v2/connect"))
                .inScenario("connect-v2-retry")
                .whenScenarioStateIs(STARTED)
                .willReturn(aResponse()
                        .withStatus(503)
                        .withHeader("Content-Type", "application/json")
                        .withHeader("Retry-After", "0")
                        .withBody("{\"code\":503,\"message\":\"settling\"}"))
                .willSetStateTo("ok"));
        wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/v2/sandboxes/sbx-v2/connect"))
                .inScenario("connect-v2-retry")
                .whenScenarioStateIs("ok")
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"templateID\":\"base\",\"sandboxID\":\"sbx-v2\",\"clientID\":\"cli-1\",\"envdVersion\":\"0.1.0\"}")));

        assertEquals("sbx-v2", client.sandboxes().connectV2("sbx-v2",
                ConnectSandboxV2Request.builder().timeout(300).memory(true).build()).getSandboxId());
        wireMock.verify(2, postRequestedFor(urlEqualTo("/cubeapi/v1/v2/sandboxes/sbx-v2/connect")));

        wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/sandboxes/sbx-res/resume"))
                .inScenario("resume-retry")
                .whenScenarioStateIs(STARTED)
                .willReturn(aResponse()
                        .withStatus(503)
                        .withHeader("Content-Type", "application/json")
                        .withHeader("Retry-After", "0")
                        .withBody("{\"code\":503,\"message\":\"settling\"}"))
                .willSetStateTo("ok"));
        wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/sandboxes/sbx-res/resume"))
                .inScenario("resume-retry")
                .whenScenarioStateIs("ok")
                .willReturn(aResponse()
                        .withStatus(201)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"templateID\":\"base\",\"sandboxID\":\"sbx-res\",\"clientID\":\"cli-1\",\"envdVersion\":\"0.1.0\"}")));

        assertEquals("sbx-res", client.sandboxes().resume("sbx-res",
                ResumeSandboxRequest.builder().autoPause(true).timeout(120).build()).getSandboxId());
        wireMock.verify(2, postRequestedFor(urlEqualTo("/cubeapi/v1/sandboxes/sbx-res/resume")));

        wireMock.stubFor(get(urlEqualTo("/cubeapi/v1/templates/tpl-1/builds/bld-1/logs"))
                .inScenario("logs-retry")
                .whenScenarioStateIs(STARTED)
                .willReturn(aResponse()
                        .withStatus(503)
                        .withHeader("Content-Type", "application/json")
                        .withHeader("Retry-After", "0")
                        .withBody("{\"code\":503,\"message\":\"log stream warming\"}"))
                .willSetStateTo("ok"));
        wireMock.stubFor(get(urlEqualTo("/cubeapi/v1/templates/tpl-1/builds/bld-1/logs"))
                .inScenario("logs-retry")
                .whenScenarioStateIs("ok")
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"logs\":[\"step 1 ok\"]}")));

        String buildLogs = client.templates().getBuildLogs("tpl-1", "bld-1");
        assertTrue(buildLogs.contains("step 1 ok"));
        wireMock.verify(2, getRequestedFor(urlEqualTo("/cubeapi/v1/templates/tpl-1/builds/bld-1/logs")));
    }

    @Test
    void throwsCubeSandboxExceptionWhen503RetriesExhausted() {
        wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/sandboxes/sbx-exhaust/connect"))
                .willReturn(aResponse()
                        .withStatus(503)
                        .withHeader("Content-Type", "application/json")
                        .withHeader("Retry-After", "0")
                        .withBody("{\"code\":5030,\"message\":\"sandbox busy\",\"extra\":\"ignored\"}")));

        CubeSandboxException ex = assertThrows(CubeSandboxException.class,
                () -> client.sandboxes().connect("sbx-exhaust"));

        assertEquals(503, ex.getStatusCode());
        assertEquals(5030, ex.getErrorCode());
        assertEquals("sandbox busy", ex.getMessage());
        assertEquals(0L, ex.getRetryAfterSeconds());
        // 1 initial attempt + 2 retries = 3 calls
        wireMock.verify(3, postRequestedFor(urlEqualTo("/cubeapi/v1/sandboxes/sbx-exhaust/connect")));
    }

    @Test
    void doesNotRetry503WithoutRetryAfterHeader() {
        wireMock.stubFor(post(urlEqualTo("/cubeapi/v1/sandboxes/sbx-snap/snapshots"))
                .willReturn(aResponse()
                        .withStatus(503)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"code\":5031,\"message\":\"fs-only support unverified\"}")));

        CubeSandboxException ex = assertThrows(CubeSandboxException.class,
                () -> client.snapshots().create("sbx-snap", CreateSnapshotRequest.builder().mode("fs-only").build()));

        assertEquals(503, ex.getStatusCode());
        assertEquals(5031, ex.getErrorCode());
        assertNull(ex.getRetryAfterSeconds());
        wireMock.verify(1, postRequestedFor(urlEqualTo("/cubeapi/v1/sandboxes/sbx-snap/snapshots")));
    }

    private void stubApiError(String method, String path, int status, int code, String message) {
        String body = "{\"code\":" + code + ",\"message\":\"" + message + "\",\"unknownField\":\"ignored\"}";
        if ("GET".equals(method)) {
            wireMock.stubFor(get(urlEqualTo(path)).willReturn(aResponse()
                    .withStatus(status)
                    .withHeader("Content-Type", "application/json")
                    .withBody(body)));
        } else if ("POST".equals(method)) {
            wireMock.stubFor(post(urlEqualTo(path)).willReturn(aResponse()
                    .withStatus(status)
                    .withHeader("Content-Type", "application/json")
                    .withBody(body)));
        }
    }
}
