package io.github.geniulo.kraft.rag.config;

import io.github.geniulo.kraft.core.rag.Retriever;
import io.github.geniulo.kraft.rag.retriever.PgVectorRetriever;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.client.advisor.api.AdvisorChain;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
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
    public Advisor ragAdvisor(Retriever retriever) {
        return new CallAdvisor() {
            @Override
            public ChatClientResponse adviseCall(ChatClientRequest request, CallAdvisorChain chain) {
                String query = request.prompt().getUserMessage().getText();
                var docs = retriever.retrieve(query, 5);
                StringBuilder context = new StringBuilder();
                for (var doc : docs) {
                    context.append(doc.content()).append("\n---\n");
                }
                if (!context.isEmpty()) {
                    request = request.mutate()
                            .prompt(request.prompt().augmentUserMessage(
                                    "Context:\n" + context + "\n\nQuestion: " + query))
                            .build();
                }
                return chain.nextCall(request);
            }

            @Override
            public String getName() { return "RagAdvisor"; }

            @Override
            public int getOrder() { return 0; }
        };
    }
}
