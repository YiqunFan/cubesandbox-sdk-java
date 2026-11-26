package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Request body for creating a template from a container image via {@code POST /templates}.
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
     * Creates an empty {@link CreateTemplateRequest}.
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

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return deprecated template alias */
    public String getAlias() {
        return alias;
    }

    /** @return whether public internet access is allowed */
    public Boolean getAllowInternetAccess() {
        return allowInternetAccess;
    }

    /** @return unmodifiable allowed outbound CIDRs, or {@code null} */
    public List<String> getAllowOut() {
        return allowOut == null ? null : Collections.unmodifiableList(allowOut);
    }

    /** @return unmodifiable CMD args override, or {@code null} */
    public List<String> getArgs() {
        return args == null ? null : Collections.unmodifiableList(args);
    }

    /** @return CoW backend ({@code "xfs"} | {@code "s3"}) */
    public String getBackend() {
        return backend;
    }

    /** @return unmodifiable ENTRYPOINT override, or {@code null} */
    public List<String> getCommand() {
        return command == null ? null : Collections.unmodifiableList(command);
    }

    /** @return CPU in millicores */
    public Integer getCpu() {
        return cpu;
    }

    /** @return unmodifiable denied outbound CIDRs, or {@code null} */
    public List<String> getDenyOut() {
        return denyOut == null ? null : Collections.unmodifiableList(denyOut);
    }

    /** @return unmodifiable DNS nameservers, or {@code null} */
    public List<String> getDns() {
        return dns == null ? null : Collections.unmodifiableList(dns);
    }

    /** @return whether ivshmem is enabled */
    public Boolean getEnableIvshmem() {
        return enableIvshmem;
    }

    /** @return unmodifiable {@code KEY=VALUE} env strings, or {@code null} */
    public List<String> getEnv() {
        return env == null ? null : Collections.unmodifiableList(env);
    }

    /** @return unmodifiable exposed container ports, or {@code null} */
    public List<Integer> getExposedPorts() {
        return exposedPorts == null ? null : Collections.unmodifiableList(exposedPorts);
    }

    /** @return container image reference */
    public String getImage() {
        return image;
    }

    /** @return instance type */
    public String getInstanceType() {
        return instanceType;
    }

    /** @return memory in MiB */
    public Integer getMemory() {
        return memory;
    }

    /** @return E2B v3 template name */
    public String getName() {
        return name;
    }

    /** @return network type (e.g. {@code "tap"}) */
    public String getNetworkType() {
        return networkType;
    }

    /** @return unmodifiable target node IDs/IPs, or {@code null} */
    public List<String> getNodes() {
        return nodes == null ? null : Collections.unmodifiableList(nodes);
    }

    /** @return HTTP probe path */
    public String getProbePath() {
        return probePath;
    }

    /** @return HTTP probe port */
    public Integer getProbePort() {
        return probePort;
    }

    /** @return private registry password */
    public String getRegistryPassword() {
        return registryPassword;
    }

    /** @return private registry username */
    public String getRegistryUsername() {
        return registryUsername;
    }

    /** @return deprecated client-supplied template ID (ignored by server) */
    public String getTemplateId() {
        return templateId;
    }

    /** @return container user specification */
    public String getUser() {
        return user;
    }

    /** @return whether CubeMaster bakes the CubeEgress root CA into rootfs */
    public Boolean getWithCubeCa() {
        return withCubeCa;
    }

    /** @return writable layer size (e.g. {@code "1G"}) */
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
        return "CreateTemplateRequest{" +
                "image='" + image + '\'' +
                ", name='" + name + '\'' +
                ", alias='" + alias + '\'' +
                ", cpu=" + cpu +
                ", memory=" + memory +
                '}';
    }

    /** Builder for {@link CreateTemplateRequest}. */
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

        /** @param alias template alias @return this builder */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /** @param allowInternetAccess allow public internet access @return this builder */
        public Builder allowInternetAccess(Boolean allowInternetAccess) {
            this.allowInternetAccess = allowInternetAccess;
            return this;
        }

        /** @param allowOut allowed outbound CIDRs @return this builder */
        public Builder allowOut(List<String> allowOut) {
            this.allowOut = allowOut;
            return this;
        }

        /** @param args CMD args @return this builder */
        public Builder args(List<String> args) {
            this.args = args;
            return this;
        }

        /** @param backend CoW backend @return this builder */
        public Builder backend(String backend) {
            this.backend = backend;
            return this;
        }

        /** @param command ENTRYPOINT command @return this builder */
        public Builder command(List<String> command) {
            this.command = command;
            return this;
        }

        /** @param cpu CPU in millicores @return this builder */
        public Builder cpu(Integer cpu) {
            this.cpu = cpu;
            return this;
        }

        /** @param denyOut denied outbound CIDRs @return this builder */
        public Builder denyOut(List<String> denyOut) {
            this.denyOut = denyOut;
            return this;
        }

        /** @param dns DNS servers @return this builder */
        public Builder dns(List<String> dns) {
            this.dns = dns;
            return this;
        }

        /** @param enableIvshmem enable ivshmem @return this builder */
        public Builder enableIvshmem(Boolean enableIvshmem) {
            this.enableIvshmem = enableIvshmem;
            return this;
        }

        /** @param env environment variables ({@code KEY=VALUE}) @return this builder */
        public Builder env(List<String> env) {
            this.env = env;
            return this;
        }

        /** @param exposedPorts exposed ports @return this builder */
        public Builder exposedPorts(List<Integer> exposedPorts) {
            this.exposedPorts = exposedPorts;
            return this;
        }

        /** @param image container image reference (required) @return this builder */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /** @param instanceType instance type @return this builder */
        public Builder instanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }

        /** @param memory memory in MiB @return this builder */
        public Builder memory(Integer memory) {
            this.memory = memory;
            return this;
        }

        /** @param name template name @return this builder */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /** @param networkType network type @return this builder */
        public Builder networkType(String networkType) {
            this.networkType = networkType;
            return this;
        }

        /** @param nodes target node IDs/IPs @return this builder */
        public Builder nodes(List<String> nodes) {
            this.nodes = nodes;
            return this;
        }

        /** @param probePath HTTP probe path @return this builder */
        public Builder probePath(String probePath) {
            this.probePath = probePath;
            return this;
        }

        /** @param probePort HTTP probe port @return this builder */
        public Builder probePort(Integer probePort) {
            this.probePort = probePort;
            return this;
        }

        /** @param registryPassword registry password @return this builder */
        public Builder registryPassword(String registryPassword) {
            this.registryPassword = registryPassword;
            return this;
        }

        /** @param registryUsername registry username @return this builder */
        public Builder registryUsername(String registryUsername) {
            this.registryUsername = registryUsername;
            return this;
        }

        /** @param templateId deprecated template ID @return this builder */
        public Builder templateId(String templateId) {
            this.templateId = templateId;
            return this;
        }

        /** @param user container user @return this builder */
        public Builder user(String user) {
            this.user = user;
            return this;
        }

        /** @param withCubeCa bake CubeEgress root CA @return this builder */
        public Builder withCubeCa(Boolean withCubeCa) {
            this.withCubeCa = withCubeCa;
            return this;
        }

        /** @param writableLayerSize writable layer size @return this builder */
        public Builder writableLayerSize(String writableLayerSize) {
            this.writableLayerSize = writableLayerSize;
            return this;
        }

        /** @return a new {@link CreateTemplateRequest} */
        public CreateTemplateRequest build() {
            if (image == null || image.isBlank()) {
                throw new IllegalArgumentException("image must not be null or blank");
            }
            return new CreateTemplateRequest(this);
        }
    }
}
