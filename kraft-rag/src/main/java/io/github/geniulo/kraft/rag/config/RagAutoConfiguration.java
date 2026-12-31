package io.github.geniulo.kraft.rag.config;

import io.github.geniulo.kraft.core.rag.Retriever;
import io.github.geniulo.kraft.rag.retriever.PgVectorRetriever;
import org.springframework.ai.chat.client.advisor.QuestionAnswerAdvisor;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class RagAutoConfiguration {

    @Bean
    public Retriever retriever(JdbcTemplate jdbcTemplate, EmbeddingModel embeddingModel) {
        return new PgVectorRetriever(jdbcTemplate, embeddingModel);
    }

    @Bean
    public QuestionAnswerAdvisor questionAnswerAdvisor(Retriever retriever) {
        return new QuestionAnswerAdvisor(retriever::retrieve);
    }
}
