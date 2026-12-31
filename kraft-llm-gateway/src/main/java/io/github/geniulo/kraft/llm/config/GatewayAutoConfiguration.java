package io.github.geniulo.kraft.llm.config;

import io.github.geniulo.kraft.llm.model.GatewayProperties;
import io.github.geniulo.kraft.llm.service.DefaultLlmGateway;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(GatewayProperties.class)
public class GatewayAutoConfiguration {
    @Bean
    public io.github.geniulo.kraft.core.llm.LlmGateway llmGateway(GatewayProperties props) {
        return new DefaultLlmGateway(props);
    }
}
