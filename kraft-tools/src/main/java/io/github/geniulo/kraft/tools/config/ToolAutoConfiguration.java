package io.github.geniulo.kraft.tools.config;

import io.github.geniulo.kraft.core.tools.ToolDefinition;
import io.github.geniulo.kraft.core.tools.ToolRegistry;
import io.github.geniulo.kraft.tools.registry.InMemoryToolRegistry;
import io.github.geniulo.kraft.tools.scanner.ToolScanner;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.function.FunctionToolCallback;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ToolAutoConfiguration {

    @Bean
    public ToolRegistry toolRegistry() {
        return new InMemoryToolRegistry();
    }

    @Bean
    public BeanPostProcessor toolScannerPostProcessor(ToolRegistry registry) {
        return new BeanPostProcessor() {
            @Override
            public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
                new ToolScanner(registry).scan(bean);
                return bean;
            }
        };
    }

    @Bean
    public List<ToolCallback> toolCallbacks(ToolRegistry registry) {
        return registry.listTools().stream()
                .map(def -> (ToolCallback) FunctionToolCallback.<Object, Object>builder(def.name(), (args) -> {
                    try {
                        return ((io.github.geniulo.kraft.tools.executor.MethodInvoker) def.handler()).invoke(args);
                    } catch (Exception e) {
                        return "Error: " + e.getMessage();
                    }
                }).description(def.description()).inputType(Object.class).build())
                .toList();
    }
}
