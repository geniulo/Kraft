package io.github.geniulo.kraft.app.config;

import io.github.geniulo.kraft.llm.client.GatewayChatClientFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(GatewayChatClientFactory factory,
                                List<Advisor> advisors,
                                List<ToolCallback> toolCallbacks) {
        ChatClient.Builder builder = ChatClient.builder(factory.getChatModel());
        for (Advisor a : advisors) builder.defaultAdvisors(a);
        for (ToolCallback t : toolCallbacks) builder.defaultTools(t);
        return builder.build();
    }
}
