package io.github.geniulo.kraft.app;

import io.github.geniulo.kraft.core.cache.SemanticCache;
import io.github.geniulo.kraft.core.mcp.McpServerRegistry;
import io.github.geniulo.kraft.core.prompt.JdbcPromptTemplateRepository;
import io.github.geniulo.kraft.core.prompt.PromptTemplateRepository;
import io.github.geniulo.kraft.core.tools.ToolRegistry;
import io.github.geniulo.kraft.llm.cache.InMemorySemanticCache;
import io.github.geniulo.kraft.llm.config.GatewayAutoConfiguration;
import io.github.geniulo.kraft.mcp.registry.InMemoryMcpServerRegistry;
import io.github.geniulo.kraft.tools.registry.InMemoryToolRegistry;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;

@AutoConfiguration
@Import(GatewayAutoConfiguration.class)
public class KraftAutoConfiguration {
    @Bean @ConditionalOnMissingBean
    public ToolRegistry toolRegistry() { return new InMemoryToolRegistry(); }

    @Bean @ConditionalOnMissingBean
    public McpServerRegistry mcpServerRegistry() { return new InMemoryMcpServerRegistry(); }

    @Bean @ConditionalOnMissingBean
    public SemanticCache semanticCache() { return new InMemorySemanticCache(); }

    @Bean @ConditionalOnMissingBean
    public PromptTemplateRepository promptTemplateRepository(JdbcTemplate jdbcTemplate) {
        return new JdbcPromptTemplateRepository(jdbcTemplate);
    }
}
