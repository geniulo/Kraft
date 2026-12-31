package io.github.geniulo.kraft.tools.executor;

import java.lang.reflect.Method;

public record MethodInvoker(Object target, Method method) {
    public Object invoke(Object... args) throws Exception {
        method.setAccessible(true);
        return method.invoke(target, args);
    }
}
