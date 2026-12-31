package io.github.geniulo.kraft.tools.scanner;

import io.github.geniulo.kraft.core.tools.KraftTool;
import io.github.geniulo.kraft.core.tools.ToolDefinition;
import io.github.geniulo.kraft.core.tools.ToolRegistry;

import java.lang.reflect.Method;
import java.util.Map;

public class ToolScanner {
    private final ToolRegistry registry;

    public ToolScanner(ToolRegistry registry) { this.registry = registry; }

    public void scan(Object bean) {
        for (Method method : bean.getClass().getDeclaredMethods()) {
            KraftTool annotation = method.getAnnotation(KraftTool.class);
            if (annotation != null) {
                String name = annotation.name().isEmpty() ? method.getName() : annotation.name();
                String description = annotation.description().isEmpty()
                        ? "Tool: " + method.getName() : annotation.description();
                ToolDefinition def = new ToolDefinition(name, description,
                        Map.of("parameters", method.getParameters().length),
                        new io.github.geniulo.kraft.tools.executor.MethodInvoker(bean, method));
                registry.register(def);
            }
        }
    }
}
