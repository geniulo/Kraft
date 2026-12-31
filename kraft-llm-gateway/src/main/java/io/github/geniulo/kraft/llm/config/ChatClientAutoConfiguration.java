package io.github.geniulo.kraft.llm.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientAutoConfiguration {

    @Bean
    public ChatClient chatClient(org.springframework.ai.chat.client.ChatClient.Builder builder) {
        return builder.build();
    }
}
