# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [0.8.0] - 2026-11-26

### Added
- Initial release of `io.github.fanyiqun:cubesandbox-sdk-java` aligned with CubeSandbox OpenAPI v0.8.0 (5 modules, 38 operations).
- Strict two-layer architecture isolating OpenAPI-generated classes under `internal.generated` from public `client`, `model`, and `exception` packages.
- Unified `CubeSandboxClient` with fluent `Builder` supporting `baseUrl`, `apiKey` (`X-API-Key`), `bearerToken` (`Authorization: Bearer`), timeouts, custom headers, and `RetryPolicy`.
- Sub-clients: `HealthClient`, `SandboxesClient`, `SnapshotsClient`, `TemplatesClient` (including raw build log retrieval), and `VolumesClient`.
- Public request/response DTOs using Builder pattern and Jackson tolerance for unknown server properties (`FAIL_ON_UNKNOWN_PROPERTIES = false`).
- Unified `CubeSandboxException` parsing `ApiError` payloads and automatic retry handling for HTTP `503` responses with `Retry-After` headers.
- WireMock unit test suite covering core endpoints, unknown-field tolerance, error mapping, `503 + Retry-After` retries, and public API isolation checks.
