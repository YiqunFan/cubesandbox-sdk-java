<p align="center">
  <a href="./README.md">English</a> | <strong>简体中文</strong>
</p>

# CubeSandbox Java SDK

[![Java Version](https://img.shields.io/badge/Java-17%2B-blue.svg)](https://openjdk.org/)
[![License](https://img.shields.io/badge/License-Apache%202.0-green.svg)](LICENSE)
[![CubeSandbox API](https://img.shields.io/badge/CubeSandbox-v0.8.0-orange.svg)](https://github.com/TencentCloud/CubeSandbox)

面向 [TencentCloud CubeSandbox](https://github.com/TencentCloud/CubeSandbox) OpenAPI 的非官方 Java SDK。

## 核心特性

- **JDK 17+ 原生轻量**：底层基于 JDK 原生 `java.net.http.HttpClient` 与 Jackson 构建，零重型框架依赖（不引入 Spring、Guava、Lombok）。
- **稳定的对外 API**：严格执行“内部生成层 + 对外门面层”两层隔离架构，确保未来 CubeSandbox 升级新版本时，调用方代码平滑过渡。
- **内置弹性容错**：针对沙箱生命周期切换期间可能返回的 `503 Service Unavailable` 及 `Retry-After` 响应头，提供可配置的自动重试机制。
- **流式 Builder 设计**：清晰的请求构造方式与统一的异常处理体系（`CubeSandboxException`）。

## 环境要求

- Java 17 及以上版本

## 引入依赖

### Maven

```xml
<dependency>
    <groupId>io.github.yiqunfan</groupId>
    <artifactId>cubesandbox-sdk-java</artifactId>
    <version>0.8.0</version>
</dependency>
```

### Gradle

```groovy
implementation 'io.github.yiqunfan:cubesandbox-sdk-java:0.8.0'
```

## 快速开始

```java
import io.github.yiqunfan.cubesandbox.client.CubeSandboxClient;
import io.github.yiqunfan.cubesandbox.model.CreateSandboxRequest;
import io.github.yiqunfan.cubesandbox.model.Sandbox;

import java.time.Duration;

public class Example {
    public static void main(String[] args) {
        CubeSandboxClient client = CubeSandboxClient.builder()
                .baseUrl("https://your-cubesandbox-host/cubeapi/v1")
                .apiKey("your-api-key")
                .timeout(Duration.ofSeconds(30))
                .maxRetries(3) // 遇到 503 且携带 Retry-After 时自动重试
                .build();

        // 创建沙箱
        Sandbox sandbox = client.sandboxes().create(
                CreateSandboxRequest.builder()
                        .templateId("base")
                        .timeout(300)
                        .build()
        );
        System.out.println("Created sandbox: " + sandbox.getSandboxId());

        // 销毁沙箱
        client.sandboxes().kill(sandbox.getSandboxId());
    }
}
```

## 版本兼容说明

SDK 的主次版本号直接与 CubeSandbox 服务端版本对齐：

| SDK 版本 | CubeSandbox 版本 | 说明                                  |
| :------- | :--------------- | :------------------------------------ |
| `0.8.x`  | `v0.8.0`         | 首个发布版本，完整覆盖 OpenAPI v0.8.0 |

## 本地构建与测试

```bash
git clone https://github.com/yiqunfan/cubesandbox-sdk-java.git
cd cubesandbox-sdk-java
mvn clean test
```

## 相关文档

- [项目结构与文件索引](docs/PROJECT_STRUCTURE.md) —— 仓库目录树、两层隔离架构、全量文件职责清单与快速定位指南。

## 开源协议

本项目基于 Apache-2.0 协议开源，详情请参阅 [LICENSE](LICENSE)。