package io.github.geniulo.kraft.tools.config;

import io.github.geniulo.kraft.core.tools.ToolRegistry;
import io.github.geniulo.kraft.tools.registry.InMemoryToolRegistry;
import io.github.geniulo.kraft.tools.scanner.ToolScanner;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
}
