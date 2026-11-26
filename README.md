<p align="center">
  <strong>English</strong> | <a href="./README_zh.md">简体中文</a>
</p>

# CubeSandbox Java SDK

[![Java Version](https://img.shields.io/badge/Java-17%2B-blue.svg)](https://openjdk.org/)
[![License](https://img.shields.io/badge/License-Apache%202.0-green.svg)](LICENSE)
[![CubeSandbox API](https://img.shields.io/badge/CubeSandbox-v0.8.0-orange.svg)](https://github.com/TencentCloud/CubeSandbox)

Unofficial Java SDK for [TencentCloud CubeSandbox](https://github.com/TencentCloud/CubeSandbox) OpenAPI.

## Features

- **JDK 17+ Native**: Built on `java.net.http.HttpClient` and Jackson, with zero heavy framework dependencies (no Spring/Guava/Lombok).
- **Stable Public API**: Strict two-layer isolation between generated OpenAPI models and public facade DTOs for smooth upgrades across CubeSandbox versions.
- **Built-in Resilience**: Automatic handling for `503 Service Unavailable` with `Retry-After` headers during sandbox lifecycle transitions.
- **Fluent Builder Pattern**: Clean request construction and unified exception handling (`CubeSandboxException`).

## Requirements

- Java 17 or higher

## Installation

### Maven

```xml
<dependency>
    <groupId>io.github.fanyiqun</groupId>
    <artifactId>cubesandbox-sdk-java</artifactId>
    <version>0.8.0</version>
</dependency>
```

### Gradle

```groovy
implementation 'io.github.fanyiqun:cubesandbox-sdk-java:0.8.0'
```

## Quick Start

```java
import io.github.fanyiqun.cubesandbox.client.CubeSandboxClient;
import io.github.fanyiqun.cubesandbox.model.CreateSandboxRequest;
import io.github.fanyiqun.cubesandbox.model.Sandbox;

import java.time.Duration;

public class Example {
    public static void main(String[] args) {
        CubeSandboxClient client = CubeSandboxClient.builder()
                .baseUrl("https://your-cubesandbox-host/cubeapi/v1")
                .apiKey("your-api-key")
                .timeout(Duration.ofSeconds(30))
                .maxRetries(3) // Auto-retry on 503 with Retry-After
                .build();

        // Create a sandbox
        Sandbox sandbox = client.sandboxes().create(
                CreateSandboxRequest.builder()
                        .templateId("base")
                        .timeout(300)
                        .build()
        );
        System.out.println("Created sandbox: " + sandbox.getSandboxId());

        // Kill the sandbox
        client.sandboxes().kill(sandbox.getSandboxId());
    }
}
```

## Version Compatibility

SDK major/minor versions align directly with CubeSandbox releases:

| SDK Version | CubeSandbox Version | Notes                                         |
| :---------- | :------------------ | :-------------------------------------------- |
| `0.8.x`     | `v0.8.0`            | Initial release, full OpenAPI v0.8.0 coverage |

## Build from Source

```bash
git clone https://github.com/fanyiqun/cubesandbox-sdk-java.git
cd cubesandbox-sdk-java
mvn clean test
```

## Documentation

- [Project Structure & File Index](docs/PROJECT_STRUCTURE.md) — Directory layout, two-layer isolation architecture, full file catalog, and quick lookup guide.

## License

Apache-2.0. See [LICENSE](LICENSE) for details.