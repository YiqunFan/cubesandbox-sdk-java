# CubeSandbox Java SDK 项目结构与文件索引

本文档面向人类开发者与 AI Agent，系统介绍 `cubesandbox-sdk-java`（`0.8.0`）的目录布局、两层隔离架构、完整请求调用链路、仓库内所有核心文件（含全部 **83 个手写 Java 文件** 与关键配置文件）的职责定位，以及常见开发与排查场景的快速定位索引。

---

## 1. 仓库概览与两层隔离架构

为保证未来 CubeSandbox OpenAPI 升级到 `0.9.0+` 时调用方代码零修改或最小修改，项目严格遵循 `AGENTS.md` 定义的**两层隔离架构**：

```text
调用方业务代码
   │
   ▼
┌─────────────────────────────────────────────────────────────────────────┐
│ 对外门面层（Public Facade Layer）—— 稳定契约，严禁暴露 internal / JsonNullable │
│  ├── client.*    : CubeSandboxClient（统一入口）、5 个业务子客户端、RetryPolicy │
│  ├── model.*     : 66 个对外 DTO / 枚举（Builder 模式 + 无参构造 + Getter）     │
│  └── exception.* : CubeSandboxException（统一运行时异常）                    │
└───────────────────────────────┬─────────────────────────────────────────┘
                                │ 调用与模型映射
                                ▼
┌─────────────────────────────────────────────────────────────────────────┐
│ 内部适配与执行层（Internal Adapter & Executor Layer）—— 手写隔离缓冲区         │
│  └── internal.adapter.* :                                               │
│       ├── ApiExecutor   （统一异常转换、503 + Retry-After 退避重试、原始 GET） │
│       └── *Adapter      （门面 DTO ↔ 生成模型双向转换，屏蔽 JsonNullable/oneOf）│
└───────────────────────────────┬─────────────────────────────────────────┘
                                │ 委托 HTTP 调用
                                ▼
┌─────────────────────────────────────────────────────────────────────────┐
│ 内部生成层（Internal Generated Layer）—— Maven 编译期生成，严禁手改            │
│  └── target/generated-sources/openapi/.../internal/generated/           │
│       ├── api.*     : HandlersHealthApi / HandlersSandboxesApi 等       │
│       ├── model.*   : OpenAPI 生成模型（含 JsonNullable、AbstractOpenApiSchema）│
│       └── invoker.* : ApiClient（封装 JDK 17 HttpClient）、ApiException 等   │
└─────────────────────────────────────────────────────────────────────────┘
```

### 一次请求的完整调用流向

1. **构建客户端**：调用方通过 `CubeSandboxClient.builder()` 配置 `baseUrl`、`apiKey` / `bearerToken`、超时与 `RetryPolicy`；构造阶段会创建生成层 `ApiClient`，显式回写全局关闭 `DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES` 的 `ObjectMapper`，并注入鉴权/自定义请求头拦截器。
2. **门面方法调用**：调用方通过 `client.sandboxes().create(request)` 等子客户端方法发起请求；子客户端先做参数非空/非空白防御性校验（如 `sandboxId`、`templateId`）。
3. **请求模型适配**：子客户端调用 `internal.adapter.*Adapter.toGenerated(...)`，将门面层 `model.*` DTO 转换为 `internal.generated.model.*`，同时处理 `JsonNullable`（未赋值字段保持 `undefined` 避免误序列化为 `null`）及多态/双形态结构（如 `SandboxAutoResume`、`EgressRule` / `NetworkHostRule`）。
4. **统一执行与重试**：`ApiExecutor.execute(...)` / `executeVoid(...)` 执行生成层 `Handlers*Api` 方法（特殊场景如 `TemplatesClient.getBuildLogs` 调用 `ApiExecutor.executeRawGet` 直连 `ApiClient` 的 `HttpClient`）。若捕获 `ApiException`，`ApiExecutor` 解析响应体中的 `ApiError` 与 `Retry-After` 请求头并转换为 `CubeSandboxException`；当且仅当 HTTP 状态码为 `503` 且携带合法 `Retry-After` 时按 `RetryPolicy` 退避重试。
5. **响应模型适配**：成功响应由 `*Adapter.fromGenerated(...)` 映射回稳定的 `model.*` DTO（分页接口还会从响应头提取 `x-next-token` 组装为 `SandboxPage` / `SnapshotPage`），返回给调用方。

---

## 2. 目录树总览

```text
cubesandbox-sdk-java/
├── pom.xml                                  # Maven 构建配置、依赖管理与 openapi-generator 插件配置
├── README.md                                # 英文项目说明与快速开始
├── README_zh.md                             # 中文项目说明与快速开始
├── CHANGELOG.md                             # 版本变更记录（Keep a Changelog 格式）
├── LICENSE                                  # Apache-2.0 开源协议
├── AGENTS.md                                # 开发与复查规范（技术栈、两层隔离、三文档流程）
├── .gitignore                               # Git 忽略规则（忽略 target/、dev-logs/ 等）
├── spec/
│   └── openapi-0.8.0.yml                    # CubeSandbox v0.8.0 OpenAPI 规范文件（代码生成输入源）
├── docs/
│   └── PROJECT_STRUCTURE.md                 # 本文档：项目结构、架构分层与全量文件索引
├── dev-logs/                                # 【仅本地留存，不提交远端】多轮三文档协作日志（DEV_TASK/EXECUTION_LOG/REVIEW_REPORT）
├── target/                                  # 【Maven 构建产物目录】含编译字节码及 openapi-generator 自动生成源码
│   └── generated-sources/openapi/...        # 编译期自动生成的 internal.generated.* 源码（严禁手动编辑）
└── src/
    ├── main/
    │   ├── resources/                       # 主资源目录（当前为空，保留 Maven 标准结构）
    │   └── java/io/github/fanyiqun/cubesandbox/
    │       ├── client/                      # 对外客户端入口与业务子客户端（7 个文件）
    │       ├── exception/                   # 对外统一异常体系（1 个文件）
    │       ├── internal/                    # 内部实现根目录
    │       │   └── adapter/                 # 内部执行器与双向模型适配器（6 个文件）
    │       └── model/                       # 对外稳定 DTO 与枚举（66 个文件）
    └── test/
        └── java/io/github/fanyiqun/cubesandbox/
            ├── CubeSandboxClientMockTest.java   # WireMock 全模块端到端契约测试
            ├── RetryAndErrorHandlingTest.java   # 校验、异常转换与 503 重试专项测试
            └── PublicApiIsolationTest.java      # 反射审计：两层隔离与 DTO 向后兼容防线
```

---

## 3. 逐文件功能清单

### 3.1 根目录构建、规范与说明文件

| 文件路径 | 定位与职责说明 |
|---|---|
| `pom.xml` | Maven 项目核心配置（坐标 `io.github.fanyiqun:cubesandbox-sdk-java:0.8.0`，JDK 17 编译目标）；声明 Jackson、SLF4J API、JUnit 5、WireMock 依赖，并配置 `openapi-generator-maven-plugin`（`library=native`、schemaMappings、openApiNullable）在编译期生成 `internal.generated.*`。 |
| `spec/openapi-0.8.0.yml` | CubeSandbox OpenAPI v0.8.0 原始接口契约定义，涵盖 Health、Sandboxes、Snapshots、Templates、Volumes 共 5 个模块、38 个操作。 |
| `AGENTS.md` | 项目级开发与复查规范：约束 JDK 17+ / `HttpClient` / Jackson / `slf4j-api` 技术栈、严禁 Spring/Guava/Lombok、两层隔离与向后兼容铁律、多轮三文档工作流。 |
| `README.md` | 英文主页文档：核心特性、环境要求、Maven/Gradle 安装坐标、Quick Start 示例、版本兼容矩阵及结构文档导航。 |
| `README_zh.md` | 中文主页文档：与 `README.md` 对等的中文安装、快速开始及结构文档导航。 |
| `CHANGELOG.md` | 记录 `0.8.0` 初始版本的特性与模块覆盖情况。 |
| `LICENSE` | Apache License 2.0 授权协议全文。 |
| `.gitignore` | 排除 `target/`、IDE 个人配置及本地 `dev-logs/` 目录。 |
| `docs/PROJECT_STRUCTURE.md` | 项目全景结构文档与开发者/AI 快速定位索引。 |

---

### 3.2 `client` 包（7 个 Java 文件）

路径：`src/main/java/io/github/fanyiqun/cubesandbox/client/`

| 文件 | 职责说明 |
|---|---|
| `CubeSandboxClient.java` | SDK 统一入口（线程安全、不可变）。内置 `Builder` 负责 `baseUrl` 格式校验与末尾 `/` 规范化、配置 `X-API-Key` / `Authorization: Bearer` 与自定义请求头、超时、重试策略、显式回写全局 `ObjectMapper`（关闭 `FAIL_ON_UNKNOWN_PROPERTIES`），并聚合 5 个领域子客户端。 |
| `RetryPolicy.java` | 针对 `503 Service Unavailable + Retry-After` 瞬态响应的重试策略配置类（默认 `maxRetries = 3`、`maxRetryDelay = 60s`），提供 `defaultPolicy()`、`noRetries()` 与流式 `Builder`。 |
| `HealthClient.java` | 健康检查子客户端，封装 `GET /health`（`check()`）。 |
| `SandboxesClient.java` | 沙箱生命周期子客户端，覆盖 16 个逻辑接口（含重载共 25 个方法）：`list` / `listV2`、`create` / `createV2`、`get`、`kill`、`connect` / `connectV2`、`fork`、`getLogs` / `getLogsV2`、`updateNetwork`、`pause`、`refresh`、`@Deprecated resume`、`setTimeout`。 |
| `SnapshotsClient.java` | 快照与回滚子客户端，封装 3 个接口：`create`、`list`（提取 `x-next-token` 分页游标）、`rollback`（注：删除快照由 `TemplatesClient.delete` 配合 `snapshotOnly=true` 提供）。 |
| `TemplatesClient.java` | 模板管理子客户端，覆盖 13 个接口：`list`、`create`、`getByAlias`、`getCompatMatrix`、`adoptCompatBaseline`、`get`、`rebuild`、`delete`、`update`、`setAlias`、`startBuild`、`getBuildLogs`（绕过生成层 `void` 方法直取原始正文）、`getBuildStatus`。 |
| `VolumesClient.java` | 持久化卷子客户端，覆盖 5 个接口：`create`、`createV2`、`list`、`get`、`delete`。 |

---

### 3.3 `exception` 包（1 个 Java 文件）

路径：`src/main/java/io/github/fanyiqun/cubesandbox/exception/`

| 文件 | 职责说明 |
|---|---|
| `CubeSandboxException.java` | SDK 统一运行时异常，屏蔽生成层 `ApiException`；携带 HTTP `statusCode`（未收到响应时为 `0`）、服务端业务 `errorCode`、异常 `message`、`retryAfterSeconds`（来自 `Retry-After`）以及原始错误响应体 `responseBody`。 |

---

### 3.4 `internal` 与 `internal.adapter` 包（6 个 Java 文件）

路径：`src/main/java/io/github/fanyiqun/cubesandbox/internal/`

| 文件 | 职责说明 |
|---|---|
| `internal/adapter/ApiExecutor.java` | 内部统一执行引擎：包装生成层调用，将 `ApiException` 解析并翻译为 `CubeSandboxException`，实现 `503 + Retry-After`（支持秒数与 RFC-1123 日期、溢出保护与中断恢复）自动重试循环；同时提供 `executeRawGet` 解决 `getBuildLogs` 响应体被生成层丢弃的问题。 |
| `internal/adapter/HealthAdapter.java` | 健康检查模型适配器：将生成层 `HealthResponse` 转换为门面层 `model.HealthResponse`。 |
| `internal/adapter/SandboxAdapter.java` | 沙箱域核心适配器：处理所有沙箱请求/响应双向转换、通用响应头提取（`extractHeader` 提取 `x-next-token`）、`JsonNullable` 隐式未定义保留、`SandboxAutoResume` 多态 `oneOf` 映射，以及 `EgressRule` / `NetworkHostRule` 双形态网络规则路由。 |
| `internal/adapter/SnapshotAdapter.java` | 快照域适配器：转换创建/列表/回滚快照的请求与响应 DTO，以及 `SnapshotMode` 枚举映射。 |
| `internal/adapter/TemplateAdapter.java` | 模板域适配器：转换模板创建、别名设置（显式传递 `null` 以支持清空别名）、摘要/详情、构建任务/状态与兼容性矩阵视图模型。 |
| `internal/adapter/VolumeAdapter.java` | 持久化卷域适配器：转换 V1/V2 创建卷请求、`Volume` 列表项与 `VolumeAndToken` 详情。 |

---

### 3.5 `model` 包（66 个 Java 文件）

路径：`src/main/java/io/github/fanyiqun/cubesandbox/model/`

> 所有 DTO 均为普通 `public class`，禁用 `record` 与多参数 `public` 构造方法，统一提供 `builder()`、无参构造与 Getter，保障向后兼容。

#### 通用枚举（4 个文件）

| 文件 | 职责说明 |
|---|---|
| `SandboxState.java` | 沙箱生命周期状态枚举：`RUNNING`、`PAUSED`、`PAUSING`、`UNKNOWN`。 |
| `SandboxOnTimeout.java` | 沙箱空闲超时动作枚举：`KILL`（销毁）、`PAUSE`（暂停）。 |
| `LogLevel.java` | 结构化沙箱日志级别枚举：`DEBUG`、`INFO`、`WARN`、`ERROR`。 |
| `SnapshotMode.java` | 快照制品模式枚举：`FULL`（全量含内存）、`FS_ONLY`（仅文件系统）。 |

#### 公共与嵌套配置模型（15 个文件）

| 文件 | 职责说明 |
|---|---|
| `SandboxAutoResume.java` | 自动恢复配置，支持序列化为裸布尔值或 `{"enabled": ...}` 对象两种线格式。 |
| `SandboxLifecycleConfig.java` | 沙箱生命周期配置，封装超时动作（`onTimeout`）与自动恢复开关（`autoResume`）。 |
| `SandboxVolumeMount.java` | 沙箱内持久化卷挂载配置（卷名 `name`、挂载路径 `path`、只读标志 `readOnly`）。 |
| `LivenessHttpGet.java` | 存活探针 HTTP GET 检查参数（请求路径 `path`、端口 `port`）。 |
| `LivenessTcp.java` | 存活探针 TCP 端口连通性检查参数（端口 `port`）。 |
| `LivenessProbe.java` | 沙箱运行时存活健康检查配置（失败阈值、初始延迟、探测周期、超时、HTTP/TCP 探针）。 |
| `RestartBackoff.java` | 沙箱重启退避策略配置（初始间隔、抖动因子、最大间隔、最大重启次数、稳定重置时长等）。 |
| `RestartStatus.java` | 沙箱节点本地重启状态记录（最近退出码/原因、重启次数、重启策略与时间戳）。 |
| `EgressRule.java` | CubeSandbox 标准 L7 出口网络规则（规则名 `name`、匹配条件 `match`、动作 `action`）。 |
| `EgressRuleMatch.java` | L7 出口规则匹配条件（Host、HTTP Method、Path、Port、Scheme、TLS SNI）。 |
| `EgressRuleAction.java` | L7 出口规则动作（是否放行 `allow`、审计级别 `audit`、凭据注入列表 `inject`）。 |
| `EgressRuleInject.java` | 出站请求头凭据注入规则（Header 名称、密钥引用 `secret`、格式模板 `format`）。 |
| `NetworkHostRule.java` | E2B 兼容格式的单 Host 网络规则条目（包含 `transform`）。 |
| `NetworkTransform.java` | E2B 兼容格式的请求头改写变换配置（`headers` 映射）。 |
| `SandboxNetworkConfig.java` | 沙箱出入口网络策略配置（支持 `allowOut`/`denyOut`/`allowPublicTraffic`/`maskRequestHost` 及规范 `rules` 或 E2B `hostRules`）。 |

#### Health 模块（1 个文件）

| 文件 | 职责说明 |
|---|---|
| `HealthResponse.java` | `GET /health` 健康检查响应 DTO（包含服务状态 `status`）。 |

#### Sandboxes 模块（22 个文件）

| 文件 | 职责说明 |
|---|---|
| `CreateSandboxRequest.java` | `POST /sandboxes` 创建沙箱请求体（必填 `templateId`，可选超时、网络、挂载卷、探针、重启、环境变量等）。 |
| `CreateSandboxV2Request.java` | `POST /v2/sandboxes` V2 创建沙箱请求体（新增 `autoPauseMemory` 控制自动暂停时是否保留内存快照）。 |
| `ConnectSandboxRequest.java` | `POST /sandboxes/{sandboxId}/connect` 连接/恢复沙箱请求体（`timeout`）。 |
| `ConnectSandboxV2Request.java` | `POST /v2/sandboxes/{sandboxId}/connect` V2 连接/恢复沙箱请求体（新增 `memory` 参数）。 |
| `ListSandboxesV2Request.java` | `GET /v2/sandboxes` 分页查询沙箱请求参数（`metadata`、`state`、`nextToken`、`limit`）。 |
| `SandboxPage.java` | `GET /v2/sandboxes` 分页响应包装（当前页 `sandboxes` 列表与来自 `x-next-token` 的 `nextToken`）。 |
| `ForkSandboxRequest.java` | `POST /sandboxes/{sandboxId}/fork` 分叉沙箱请求体（分叉数量 `count`、快照模式 `mode`、超时 `timeout`）。 |
| `ForkError.java` | 单次分叉失败时的错误信息（业务错误码 `code` 与描述 `message`）。 |
| `ForkResult.java` | 批量分叉结果中的单项条目（成功含 `sandbox`，失败含 `error`，提供 `isSuccess()` 便捷判断）。 |
| `GetSandboxLogsRequest.java` | `GET /sandboxes/{sandboxId}/logs` 旧版日志查询参数（`start`、`limit`）。 |
| `GetSandboxLogsV2Request.java` | `GET /v2/sandboxes/{sandboxId}/logs` V2 结构化日志查询参数（`cursor`、`limit`、`direction`）。 |
| `UpdateSandboxNetworkRequest.java` | `PUT /sandboxes/{sandboxId}/network` 全量替换沙箱网络策略请求体。 |
| `RefreshSandboxRequest.java` | `POST /sandboxes/{sandboxId}/refreshes` 续期沙箱 TTL 请求体（`duration`）。 |
| `ResumeSandboxRequest.java` | `@Deprecated` `POST /sandboxes/{sandboxId}/resume` 恢复沙箱请求体（推荐使用 `ConnectSandboxRequest`）。 |
| `SetSandboxTimeoutRequest.java` | `POST /sandboxes/{sandboxId}/timeout` 设置沙箱空闲超时请求体（必填 `timeout`）。 |
| `Sandbox.java` | 沙箱连接信息响应（创建、连接、恢复及分叉成功时返回，含访问域与 Token）。 |
| `ListedSandbox.java` | 沙箱列表摘要项（`GET /sandboxes`、`GET /v2/sandboxes` 返回，含规格、状态、挂载与重启状态）。 |
| `SandboxDetail.java` | 单个沙箱完整详情（`GET /sandboxes/{sandboxId}` 返回）。 |
| `SandboxLog.java` | 旧版单行原始日志记录（`timestamp`、`line`）。 |
| `SandboxLogEntry.java` | 结构化日志条目（`timestamp`、`message`、`level`、`fields`）。 |
| `SandboxLogs.java` | 旧版日志接口响应包装（同时包含原始 `logs` 与结构化 `logEntries`）。 |
| `SandboxLogsV2Response.java` | V2 日志接口响应包装（结构化 `logs` 列表）。 |

#### Snapshots 模块（7 个文件）

| 文件 | 职责说明 |
|---|---|
| `CreateSnapshotRequest.java` | `POST /sandboxes/{sandboxId}/snapshots` 创建快照请求体（`mode`、`backend`、`name`、兼容参数 `memory`/`keepMemory`）。 |
| `ListSnapshotsRequest.java` | `GET /snapshots` 分页查询快照请求参数（`sandboxId`、`limit`、`nextToken`、`name`、`backend`）。 |
| `SnapshotInfo.java` | 创建快照响应信息（`snapshotId`、`names`、`mode`、`backend`、`remoteStatus`）。 |
| `SnapshotListItem.java` | 快照列表单项摘要（含 `originSandboxId`、`status`、`createdAt`、`updatedAt` 等）。 |
| `SnapshotPage.java` | 快照分页响应包装（`snapshots` 列表与来自 `x-next-token` 的 `nextToken`）。 |
| `RollbackSandboxRequest.java` | `POST /sandboxes/{sandboxId}/rollback` 沙箱回滚请求体（必填 `snapshotId`、可选 `backend`）。 |
| `RollbackResponse.java` | 沙箱回滚操作响应（`operationId`、`sandboxId`、`snapshotId`、`status`）。 |

#### Templates 模块（13 个文件）

| 文件 | 职责说明 |
|---|---|
| `CreateTemplateRequest.java` | `POST /templates` 创建模板请求体（必填容器镜像 `image`，可选 CPU/内存/环境变量/出口网络/探针/仓库凭据等）。 |
| `DeleteTemplateRequest.java` | `DELETE /templates/{templateId}` 删除模板或快照的查询参数（`instanceType`、`sync`、`snapshotOnly`）。 |
| `SetTemplateAliasRequest.java` | `PUT /templates/{templateId}/alias` 设置/更新/清空模板别名请求体（含 `clearAlias()` 便捷方法）。 |
| `TemplateSummary.java` | `GET /templates` 模板摘要项（ID、是否公开、状态、别名、镜像信息、最近构建任务与错误等）。 |
| `TemplateDetail.java` | `GET /templates/{templateId}` 与别名更新返回的模板详情（含 `createRequest`、`replicas`、`networkType` 等）。 |
| `TemplateBuildJob.java` | 创建、重建、启动模板构建时返回的异步任务信封（`jobId`、`status`、`phase`、`progress` 等）。 |
| `TemplateBuildStatus.java` | `GET /templates/{templateId}/builds/{buildId}/status` 构建进度与状态响应。 |
| `TemplateAliasLookupResponse.java` | `GET /templates/aliases/{alias}` 别名反查模板响应（`templateId`、`isPublic`）。 |
| `TemplateCompatSummary.java` | 模板兼容性矩阵汇总指标（受影响节点数、缺失/过期/未知副本数等）。 |
| `TemplateNodeCompat.java` | 单个计算节点上的模板兼容性详情（绑定版本与当前节点 Agent/GuestImage/Kernel 版本）。 |
| `TemplateCompatRow.java` | 兼容性矩阵中单条模板维度的行记录（含节点列表 `nodes`）。 |
| `TemplateCompatMatrix.java` | `GET /templates/compat` 完整兼容性矩阵响应（`summary` + `templates` 行列表）。 |
| `TemplateCompatAdoptResponse.java` | `POST /templates/compat/{templateId}/adopt-baseline` 采纳基线响应（更新副本数 `updated`）。 |

#### Volumes 模块（4 个文件）

| 文件 | 职责说明 |
|---|---|
| `CreateVolumeRequest.java` | `POST /volumes` 创建持久化卷请求体（`driver`、`name`）。 |
| `CreateVolumeV2Request.java` | `POST /v2/volumes` V2 创建持久化卷请求体（新增 `privateData` 透传插件参数）。 |
| `Volume.java` | 持久化卷基础描述符（`GET /volumes` 列表项，含 `volumeId`、`name`）。 |
| `VolumeAndToken.java` | 持久化卷详情与访问令牌（创建及单条查询返回，含 `volumeId`、`name`、`token`）。 |

---

### 3.6 `test` 包（3 个 Java 文件）

路径：`src/test/java/io/github/fanyiqun/cubesandbox/`

| 文件 | 职责说明 |
|---|---|
| `CubeSandboxClientMockTest.java` | 基于 WireMock 的全量契约测试，通过 5 个 `@Nested` 类（`HealthTests`、`SandboxesTests`、`SnapshotsTests`、`TemplatesTests`、`VolumesTests`）覆盖全部 5 个子客户端、DTO 往返序列化、分页头提取及未知字段容错。 |
| `RetryAndErrorHandlingTest.java` | 专项测试 `Builder` 参数合法性校验、`400/404/408/409/500` 异常映射、`503 + Retry-After` 自动重试成功与重试耗尽场景，以及无 `Retry-After` 的 `503` 不误重试边界。 |
| `PublicApiIsolationTest.java` | 反射架构守卫：扫描 `client`、`model`、`exception` 全部公共类型与成员签名，强制校验未泄露 `internal.*` 与 `JsonNullable`、`model` 类不为 `record` 且不存在多参公共构造方法。 |

---

### 3.7 自动生成层映射说明（`internal.generated`）

> ⚠️ 以下代码由 `pom.xml` 中的 `openapi-generator-maven-plugin` 在编译期根据 `spec/openapi-0.8.0.yml` 自动生成于 `target/generated-sources/openapi/src/main/java/io/github/fanyiqun/cubesandbox/internal/generated/`，**每次 `mvn clean` 后重新生成，严禁手动修改**。

- **`internal.generated.api`**：`HandlersHealthApi`、`HandlersSandboxesApi`、`HandlersSnapshotsApi`、`HandlersTemplatesApi`、`HandlersVolumesApi`，分别对应门面层的 5 个业务子客户端。
- **`internal.generated.invoker`**：`ApiClient`（封装 `java.net.http.HttpClient`、序列化 `ObjectMapper` 与请求/响应拦截器）、`ApiException`、`ApiResponse`、`Configuration`、`JSON`、`Pair`、`RFC3339DateFormat`、`ServerConfiguration`、`ServerVariable`。
- **`internal.generated.model`**：根据 OpenAPI Schema 生成的 60 余个原始传输模型（含 `ApiError`、`AbstractOpenApiSchema`、`SandboxAutoResumeOneOf` 等）；其中 `EgressRulesInput`、`SandboxNetworkRulesInput`、`E2bNetworkRule`、`E2bNetworkTransform` 等在 `pom.xml` 中通过 `<schemaMapping>` 映射或保留为 `Object` 以支持多形态规则结构，由 `SandboxAdapter` 负责具体组装。

---

## 4. 开发者 & AI 快速索引（场景 → 文件映射）

| 高频场景 | 优先查看与修改的文件 |
|---|---|
| **新增或升级 OpenAPI 接口** | 1. 更新 `spec/openapi-0.8.0.yml`（或新版规范）及 `pom.xml` 的 `inputSpec`<br>2. 在 `model/` 新增或调整门面 DTO（保持 Builder + 无参构造）<br>3. 在 `internal/adapter/*Adapter.java` 补充双向转换逻辑<br>4. 在 `client/*Client.java` 暴露强类型门面方法<br>5. 在 `CubeSandboxClientMockTest.java` 补充 WireMock 用例，并确保 `PublicApiIsolationTest` 通过 |
| **排查 503 重试、超时睡眠与异常转换** | `internal/adapter/ApiExecutor.java`（重试判定、`Retry-After` 解析、退避上限、`ApiError` 解析）、`client/RetryPolicy.java`、`exception/CubeSandboxException.java`、`RetryAndErrorHandlingTest.java` |
| **排查模板构建日志正文或特殊原始响应** | `client/TemplatesClient.java`（`getBuildLogs`）→ `internal/adapter/ApiExecutor.java`（`executeRawGet`） |
| **排查客户端鉴权头、BaseURL 与 Jackson 配置** | `client/CubeSandboxClient.java`（`normalizeBaseUrl`、`setObjectMapper` 回写、拦截器注入 `X-API-Key` / `Authorization`） |
| **排查 `JsonNullable` / 多态 `oneOf` / 双形态网络规则序列化问题** | `internal/adapter/SandboxAdapter.java`、`internal/adapter/TemplateAdapter.java`、`model/SandboxAutoResume.java`、`model/SandboxNetworkConfig.java`、`model/UpdateSandboxNetworkRequest.java` |
| **核查两层隔离与向后兼容规范** | `AGENTS.md`、`src/test/java/io/github/fanyiqun/cubesandbox/PublicApiIsolationTest.java` |
