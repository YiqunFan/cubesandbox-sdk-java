package io.github.fanyiqun.cubesandbox;

import io.github.fanyiqun.cubesandbox.client.CubeSandboxClient;
import io.github.fanyiqun.cubesandbox.exception.CubeSandboxException;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 架构守卫反射测试：校验项目严格遵守 {@code AGENTS.md} 中的两层隔离与向后兼容约束。
 *
 * <p>核心验证点包括：</p>
 * <ul>
 *   <li>对外包（{@code client} / {@code model} / {@code exception}）的所有公共构造器、字段、方法返回值、
 *       入参及异常声明均不得泄漏 {@code internal.*} 或 {@code JsonNullable} 类型；</li>
 *   <li>{@code model} 包中的对外 DTO 不得使用 Java {@code record}，且不得暴露任何多参数 {@code public} 构造方法。</li>
 * </ul>
 */
class PublicApiIsolationTest {

    private static final String BASE_PACKAGE = "io.github.fanyiqun.cubesandbox";
    private static final List<String> PUBLIC_PACKAGES = List.of(
            BASE_PACKAGE + ".client",
            BASE_PACKAGE + ".model",
            BASE_PACKAGE + ".exception"
    );

    /**
     * 反射扫描全部对外公共类与成员签名，验证无内部类型泄漏且 DTO 满足向后兼容约束。
     *
     * @throws Exception 反射扫描类路径或加载类失败时抛出
     */
    @Test
    void publicPackagesDoNotExposeInternalOrRecordTypesOrMultiArgConstructors() throws Exception {
        List<Class<?>> publicClasses = new ArrayList<>();
        for (String pkg : PUBLIC_PACKAGES) {
            publicClasses.addAll(findClasses(pkg));
        }
        assertFalse(publicClasses.isEmpty(), "Expected public facade classes to be discovered");

        for (Class<?> clazz : publicClasses) {
            if (!Modifier.isPublic(clazz.getModifiers())) {
                continue;
            }
            // 对外 DTO 向后兼容铁律：禁止使用 record（新增字段会改变规范构造器签名），且禁止暴露多参构造
            if (clazz.getPackageName().equals(BASE_PACKAGE + ".model")) {
                assertFalse(clazz.isRecord(), "Public DTO must not be a record: " + clazz.getName());
                for (Constructor<?> ctor : clazz.getConstructors()) {
                    assertEquals(0, ctor.getParameterCount(),
                            "Public DTO must not expose multi-arg constructor: " + ctor);
                }
            }

            // 递归扫描所有 public 构造器参数、public 字段与 public 方法签名（含泛型实参与通配符边界）
            for (Constructor<?> ctor : clazz.getConstructors()) {
                for (Type paramType : ctor.getGenericParameterTypes()) {
                    assertNoForbiddenType(paramType, "constructor " + ctor);
                }
            }
            for (Field field : clazz.getFields()) {
                assertNoForbiddenType(field.getGenericType(), "field " + field);
            }
            for (Method method : clazz.getMethods()) {
                if (method.getDeclaringClass() == Object.class) {
                    continue;
                }
                assertNoForbiddenType(method.getGenericReturnType(), "return type of " + method);
                for (Type paramType : method.getGenericParameterTypes()) {
                    assertNoForbiddenType(paramType, "parameter of " + method);
                }
                for (Type exType : method.getGenericExceptionTypes()) {
                    assertNoForbiddenType(exType, "throws of " + method);
                }
            }
        }

        // 冒烟确认核心入口类与统一异常类为 public 可见
        assertTrue(Modifier.isPublic(CubeSandboxClient.class.getModifiers()));
        assertTrue(Modifier.isPublic(CubeSandboxException.class.getModifiers()));
    }

    /**
     * 递归检查反射 {@link Type}（普通类、数组、泛型参数化类型、通配符）是否泄漏内部包或 {@code JsonNullable}。
     */
    private static void assertNoForbiddenType(Type type, String location) {
        if (type instanceof Class<?> cls) {
            if (cls.isArray()) {
                assertNoForbiddenType(cls.getComponentType(), location);
                return;
            }
            String name = cls.getName();
            assertFalse(name.startsWith(BASE_PACKAGE + ".internal"),
                    "Public API leaks internal class " + name + " at " + location);
            assertFalse(name.startsWith("org.openapitools.jackson.nullable"),
                    "Public API leaks JsonNullable " + name + " at " + location);
        } else if (type instanceof ParameterizedType pt) {
            assertNoForbiddenType(pt.getRawType(), location);
            for (Type arg : pt.getActualTypeArguments()) {
                assertNoForbiddenType(arg, location);
            }
        } else if (type instanceof WildcardType wt) {
            for (Type upper : wt.getUpperBounds()) {
                assertNoForbiddenType(upper, location);
            }
            for (Type lower : wt.getLowerBounds()) {
                assertNoForbiddenType(lower, location);
            }
        }
    }

    /**
     * 扫描指定包在本地编译目录中的所有类（跳过 {@code package-info}）。
     */
    private static List<Class<?>> findClasses(String packageName) throws Exception {
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        String path = packageName.replace('.', '/');
        Enumeration<URL> resources = classLoader.getResources(path);
        List<Class<?>> classes = new ArrayList<>();
        while (resources.hasMoreElements()) {
            URL resource = resources.nextElement();
            if (!"file".equals(resource.getProtocol())) {
                continue;
            }
            File dir = new File(resource.toURI());
            File[] files = dir.listFiles((d, name) -> name.endsWith(".class"));
            if (files == null) {
                continue;
            }
            for (File file : files) {
                String simpleName = file.getName().substring(0, file.getName().length() - 6);
                if ("package-info".equals(simpleName)) {
                    continue;
                }
                classes.add(Class.forName(packageName + "." + simpleName));
            }
        }
        return classes;
    }
}
