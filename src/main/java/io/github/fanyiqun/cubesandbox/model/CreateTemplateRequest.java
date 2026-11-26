package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * {@code POST /templates} 基于容器镜像创建模板的请求体。
 *
 * <p>必须通过 {@link Builder#image(String)} 指定源容器镜像地址。</p>
 */
public class CreateTemplateRequest {
    private String alias;
    private Boolean allowInternetAccess;
    private List<String> allowOut;
    private List<String> args;
    private String backend;
    private List<String> command;
    private Integer cpu;
    private List<String> denyOut;
    private List<String> dns;
    private Boolean enableIvshmem;
    private List<String> env;
    private List<Integer> exposedPorts;
    private String image;
    private String instanceType;
    private Integer memory;
    private String name;
    private String networkType;
    private List<String> nodes;
    private String probePath;
    private Integer probePort;
    private String registryPassword;
    private String registryUsername;
    private String templateId;
    private String user;
    private Boolean withCubeCa;
    private String writableLayerSize;

    /**
     * 创建空的 {@link CreateTemplateRequest} 实例。
     */
    public CreateTemplateRequest() {
    }

    private CreateTemplateRequest(Builder builder) {
        this.alias = builder.alias;
        this.allowInternetAccess = builder.allowInternetAccess;
        this.allowOut = builder.allowOut != null ? List.copyOf(builder.allowOut) : null;
        this.args = builder.args != null ? List.copyOf(builder.args) : null;
        this.backend = builder.backend;
        this.command = builder.command != null ? List.copyOf(builder.command) : null;
        this.cpu = builder.cpu;
        this.denyOut = builder.denyOut != null ? List.copyOf(builder.denyOut) : null;
        this.dns = builder.dns != null ? List.copyOf(builder.dns) : null;
        this.enableIvshmem = builder.enableIvshmem;
        this.env = builder.env != null ? List.copyOf(builder.env) : null;
        this.exposedPorts = builder.exposedPorts != null ? List.copyOf(builder.exposedPorts) : null;
        this.image = builder.image;
        this.instanceType = builder.instanceType;
        this.memory = builder.memory;
        this.name = builder.name;
        this.networkType = builder.networkType;
        this.nodes = builder.nodes != null ? List.copyOf(builder.nodes) : null;
        this.probePath = builder.probePath;
        this.probePort = builder.probePort;
        this.registryPassword = builder.registryPassword;
        this.registryUsername = builder.registryUsername;
        this.templateId = builder.templateId;
        this.user = builder.user;
        this.withCubeCa = builder.withCubeCa;
        this.writableLayerSize = builder.writableLayerSize;
    }

    /** @return 新的建造器实例 */
    public static Builder builder() {
        return new Builder();
    }

    /** @return 已弃用的模板别名字段（建议改用 {@link #getName()} 或 {@code setAlias}） */
    public String getAlias() {
        return alias;
    }

    /** @return 是否默认允许公网访问 */
    public Boolean getAllowInternetAccess() {
        return allowInternetAccess;
    }

    /** @return 允许出站 CIDR/域名不可变列表，未设置时返回 {@code null} */
    public List<String> getAllowOut() {
        return allowOut == null ? null : Collections.unmodifiableList(allowOut);
    }

    /** @return 覆盖容器镜像 {@code CMD} 参数的不可变列表，未设置时返回 {@code null} */
    public List<String> getArgs() {
        return args == null ? null : Collections.unmodifiableList(args);
    }

    /** @return CoW 存储后端（{@code "xfs"} | {@code "s3"}） */
    public String getBackend() {
        return backend;
    }

    /** @return 覆盖容器镜像 {@code ENTRYPOINT} 命令的不可变列表，未设置时返回 {@code null} */
    public List<String> getCommand() {
        return command == null ? null : Collections.unmodifiableList(command);
    }

    /** @return CPU 配额（单位：毫核 millicores） */
    public Integer getCpu() {
        return cpu;
    }

    /** @return 拒绝出站 CIDR/域名不可变列表，未设置时返回 {@code null} */
    public List<String> getDenyOut() {
        return denyOut == null ? null : Collections.unmodifiableList(denyOut);
    }

    /** @return 自定义 DNS 服务器地址不可变列表，未设置时返回 {@code null} */
    public List<String> getDns() {
        return dns == null ? null : Collections.unmodifiableList(dns);
    }

    /** @return 是否启用 ivshmem 共享内存设备 */
    public Boolean getEnableIvshmem() {
        return enableIvshmem;
    }

    /** @return 环境变量不可变列表（格式 {@code KEY=VALUE}），未设置时返回 {@code null} */
    public List<String> getEnv() {
        return env == null ? null : Collections.unmodifiableList(env);
    }

    /** @return 对外暴露的容器端口号不可变列表，未设置时返回 {@code null} */
    public List<Integer> getExposedPorts() {
        return exposedPorts == null ? null : Collections.unmodifiableList(exposedPorts);
    }

    /** @return 源容器镜像地址（必填，例如 {@code ubuntu:22.04}） */
    public String getImage() {
        return image;
    }

    /** @return CubeMaster 实例规格类型 */
    public String getInstanceType() {
        return instanceType;
    }

    /** @return 内存配额（单位：MiB） */
    public Integer getMemory() {
        return memory;
    }

    /** @return E2B v3 规范模板名称 */
    public String getName() {
        return name;
    }

    /** @return 网络模式（例如 {@code "tap"}） */
    public String getNetworkType() {
        return networkType;
    }

    /** @return 指定下发构建的目标节点 ID/IP 不可变列表，未设置时返回 {@code null} */
    public List<String> getNodes() {
        return nodes == null ? null : Collections.unmodifiableList(nodes);
    }

    /** @return 就绪 HTTP 探针路径 */
    public String getProbePath() {
        return probePath;
    }

    /** @return 就绪 HTTP 探针端口 */
    public Integer getProbePort() {
        return probePort;
    }

    /** @return 私有镜像仓库密码 */
    public String getRegistryPassword() {
        return registryPassword;
    }

    /** @return 私有镜像仓库用户名 */
    public String getRegistryUsername() {
        return registryUsername;
    }

    /** @return 已弃用的客户端指定模板 ID（服务端将忽略此字段并自动生成） */
    public String getTemplateId() {
        return templateId;
    }

    /** @return 容器运行用户（如 {@code root} 或 UID） */
    public String getUser() {
        return user;
    }

    /** @return 构建时是否由 CubeMaster 将 CubeEgress 根 CA 证书写入 rootfs */
    public Boolean getWithCubeCa() {
        return withCubeCa;
    }

    /** @return 可写层磁盘配额大小（如 {@code "1G"}） */
    public String getWritableLayerSize() {
        return writableLayerSize;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CreateTemplateRequest that)) {
            return false;
        }
        return Objects.equals(alias, that.alias)
                && Objects.equals(allowInternetAccess, that.allowInternetAccess)
                && Objects.equals(allowOut, that.allowOut)
                && Objects.equals(args, that.args)
                && Objects.equals(backend, that.backend)
                && Objects.equals(command, that.command)
                && Objects.equals(cpu, that.cpu)
                && Objects.equals(denyOut, that.denyOut)
                && Objects.equals(dns, that.dns)
                && Objects.equals(enableIvshmem, that.enableIvshmem)
                && Objects.equals(env, that.env)
                && Objects.equals(exposedPorts, that.exposedPorts)
                && Objects.equals(image, that.image)
                && Objects.equals(instanceType, that.instanceType)
                && Objects.equals(memory, that.memory)
                && Objects.equals(name, that.name)
                && Objects.equals(networkType, that.networkType)
                && Objects.equals(nodes, that.nodes)
                && Objects.equals(probePath, that.probePath)
                && Objects.equals(probePort, that.probePort)
                && Objects.equals(registryPassword, that.registryPassword)
                && Objects.equals(registryUsername, that.registryUsername)
                && Objects.equals(templateId, that.templateId)
                && Objects.equals(user, that.user)
                && Objects.equals(withCubeCa, that.withCubeCa)
                && Objects.equals(writableLayerSize, that.writableLayerSize);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alias, allowInternetAccess, allowOut, args, backend, command, cpu, denyOut, dns,
                enableIvshmem, env, exposedPorts, image, instanceType, memory, name, networkType, nodes,
                probePath, probePort, registryPassword, registryUsername, templateId, user, withCubeCa, writableLayerSize);
    }

    @Override
    public String toString() {
        // 仅输出摘要并省略 registryUsername / registryPassword 等私有仓库凭据，防止敏感信息写入日志
        return "CreateTemplateRequest{" +
                "image='" + image + '\'' +
                ", name='" + name + '\'' +
                ", alias='" + alias + '\'' +
                ", cpu=" + cpu +
                ", memory=" + memory +
                '}';
    }

    /** {@link CreateTemplateRequest} 的建造器。 */
    public static final class Builder {
        private String alias;
        private Boolean allowInternetAccess;
        private List<String> allowOut;
        private List<String> args;
        private String backend;
        private List<String> command;
        private Integer cpu;
        private List<String> denyOut;
        private List<String> dns;
        private Boolean enableIvshmem;
        private List<String> env;
        private List<Integer> exposedPorts;
        private String image;
        private String instanceType;
        private Integer memory;
        private String name;
        private String networkType;
        private List<String> nodes;
        private String probePath;
        private Integer probePort;
        private String registryPassword;
        private String registryUsername;
        private String templateId;
        private String user;
        private Boolean withCubeCa;
        private String writableLayerSize;

        private Builder() {
        }

        /**
         * @param alias 模板别名
         * @return 当前建造器
         */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /**
         * @param allowInternetAccess 是否允许公网访问
         * @return 当前建造器
         */
        public Builder allowInternetAccess(Boolean allowInternetAccess) {
            this.allowInternetAccess = allowInternetAccess;
            return this;
        }

        /**
         * @param allowOut 允许出站 CIDR 列表
         * @return 当前建造器
         */
        public Builder allowOut(List<String> allowOut) {
            this.allowOut = allowOut;
            return this;
        }

        /**
         * @param args CMD 参数列表
         * @return 当前建造器
         */
        public Builder args(List<String> args) {
            this.args = args;
            return this;
        }

        /**
         * @param backend CoW 后端
         * @return 当前建造器
         */
        public Builder backend(String backend) {
            this.backend = backend;
            return this;
        }

        /**
         * @param command ENTRYPOINT 命令列表
         * @return 当前建造器
         */
        public Builder command(List<String> command) {
            this.command = command;
            return this;
        }

        /**
         * @param cpu CPU 配额（毫核）
         * @return 当前建造器
         */
        public Builder cpu(Integer cpu) {
            this.cpu = cpu;
            return this;
        }

        /**
         * @param denyOut 拒绝出站 CIDR 列表
         * @return 当前建造器
         */
        public Builder denyOut(List<String> denyOut) {
            this.denyOut = denyOut;
            return this;
        }

        /**
         * @param dns DNS 服务器列表
         * @return 当前建造器
         */
        public Builder dns(List<String> dns) {
            this.dns = dns;
            return this;
        }

        /**
         * @param enableIvshmem 是否启用 ivshmem
         * @return 当前建造器
         */
        public Builder enableIvshmem(Boolean enableIvshmem) {
            this.enableIvshmem = enableIvshmem;
            return this;
        }

        /**
         * @param env 环境变量列表（{@code KEY=VALUE}）
         * @return 当前建造器
         */
        public Builder env(List<String> env) {
            this.env = env;
            return this;
        }

        /**
         * @param exposedPorts 暴露端口列表
         * @return 当前建造器
         */
        public Builder exposedPorts(List<Integer> exposedPorts) {
            this.exposedPorts = exposedPorts;
            return this;
        }

        /**
         * @param image 源容器镜像地址（必填）
         * @return 当前建造器
         */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /**
         * @param instanceType 实例规格类型
         * @return 当前建造器
         */
        public Builder instanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }

        /**
         * @param memory 内存配额（MiB）
         * @return 当前建造器
         */
        public Builder memory(Integer memory) {
            this.memory = memory;
            return this;
        }

        /**
         * @param name 模板名称
         * @return 当前建造器
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * @param networkType 网络类型
         * @return 当前建造器
         */
        public Builder networkType(String networkType) {
            this.networkType = networkType;
            return this;
        }

        /**
         * @param nodes 目标节点 ID/IP 列表
         * @return 当前建造器
         */
        public Builder nodes(List<String> nodes) {
            this.nodes = nodes;
            return this;
        }

        /**
         * @param probePath HTTP 探针路径
         * @return 当前建造器
         */
        public Builder probePath(String probePath) {
            this.probePath = probePath;
            return this;
        }

        /**
         * @param probePort HTTP 探针端口
         * @return 当前建造器
         */
        public Builder probePort(Integer probePort) {
            this.probePort = probePort;
            return this;
        }

        /**
         * @param registryPassword 镜像仓库密码
         * @return 当前建造器
         */
        public Builder registryPassword(String registryPassword) {
            this.registryPassword = registryPassword;
            return this;
        }

        /**
         * @param registryUsername 镜像仓库用户名
         * @return 当前建造器
         */
        public Builder registryUsername(String registryUsername) {
            this.registryUsername = registryUsername;
            return this;
        }

        /**
         * @param templateId 已弃用的客户端指定模板 ID
         * @return 当前建造器
         */
        public Builder templateId(String templateId) {
            this.templateId = templateId;
            return this;
        }

        /**
         * @param user 容器运行用户
         * @return 当前建造器
         */
        public Builder user(String user) {
            this.user = user;
            return this;
        }

        /**
         * @param withCubeCa 是否注入 CubeEgress 根 CA
         * @return 当前建造器
         */
        public Builder withCubeCa(Boolean withCubeCa) {
            this.withCubeCa = withCubeCa;
            return this;
        }

        /**
         * @param writableLayerSize 可写层大小（如 {@code "1G"}）
         * @return 当前建造器
         */
        public Builder writableLayerSize(String writableLayerSize) {
            this.writableLayerSize = writableLayerSize;
            return this;
        }

        /**
         * 构建 {@link CreateTemplateRequest} 实例。
         *
         * @return 新的 {@link CreateTemplateRequest} 实例
         * @throws IllegalArgumentException 当必填的 {@code image} 为 null 或空白时抛出
         */
        public CreateTemplateRequest build() {
            if (image == null || image.isBlank()) {
                throw new IllegalArgumentException("image must not be null or blank");
            }
            return new CreateTemplateRequest(this);
        }
    }
}
