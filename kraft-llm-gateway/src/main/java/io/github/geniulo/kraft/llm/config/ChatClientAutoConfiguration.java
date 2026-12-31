package io.github.geniulo.kraft.llm.config;

import io.github.geniulo.kraft.llm.client.GatewayChatClientFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientAutoConfiguration {

    @Bean
    public ChatClient chatClient(GatewayChatClientFactory factory) {
        return factory.build("default", "chat");
    }
}
