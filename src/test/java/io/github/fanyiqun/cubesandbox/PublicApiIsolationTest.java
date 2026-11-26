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
 * Verifies strict two-layer isolation and backward-compatibility constraints from AGENTS.md.
 */
class PublicApiIsolationTest {

    private static final String BASE_PACKAGE = "io.github.fanyiqun.cubesandbox";
    private static final List<String> PUBLIC_PACKAGES = List.of(
            BASE_PACKAGE + ".client",
            BASE_PACKAGE + ".model",
            BASE_PACKAGE + ".exception"
    );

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
            if (clazz.getPackageName().equals(BASE_PACKAGE + ".model")) {
                assertFalse(clazz.isRecord(), "Public DTO must not be a record: " + clazz.getName());
                for (Constructor<?> ctor : clazz.getConstructors()) {
                    assertEquals(0, ctor.getParameterCount(),
                            "Public DTO must not expose multi-arg constructor: " + ctor);
                }
            }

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

        // Smoke-verify key entry types are present and public
        assertTrue(Modifier.isPublic(CubeSandboxClient.class.getModifiers()));
        assertTrue(Modifier.isPublic(CubeSandboxException.class.getModifiers()));
    }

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
