package io.github.geniulo.kraft.llm.client;

import io.github.geniulo.kraft.core.cache.SemanticCache;
import io.github.geniulo.kraft.core.llm.LlmGateway;
import io.github.geniulo.kraft.llm.model.GatewayProperties;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class GatewayChatClientFactory {

    private final LlmGateway gateway;
    private final SemanticCache semanticCache;
    private final GatewayProperties props;
    private final ChatModel chatModel;

    public GatewayChatClientFactory(LlmGateway gateway, SemanticCache semanticCache,
                                   GatewayProperties props, ChatModel chatModel) {
        this.gateway = gateway;
        this.semanticCache = semanticCache;
        this.props = props;
        this.chatModel = chatModel;
    }

    public ChatClient build(String tenantId, String capability) {
        String providerId = gateway.resolveProvider(tenantId, capability);
        return ChatClient.builder(chatModel).build();
    }

    public ChatModel getChatModel() { return chatModel; }
    public SemanticCache getSemanticCache() { return semanticCache; }
    public LlmGateway getGateway() { return gateway; }
}
