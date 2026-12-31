package io.github.geniulo.kraft.core.agent;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Runtime context for an agent session, carrying tenant, conversation, and metadata.
 */
public class AgentContext {

    private final String tenantId;
    private final String conversationId;
    private final Map<String, Object> attributes = new ConcurrentHashMap<>();

    public AgentContext(String tenantId, String conversationId) {
        this.tenantId = tenantId;
        this.conversationId = conversationId;
    }

    public String getTenantId() { return tenantId; }
    public String getConversationId() { return conversationId; }

    public void setAttribute(String key, Object value) { attributes.put(key, value); }
    public Object getAttribute(String key) { return attributes.get(key); }
    public Map<String, Object> getAttributes() { return attributes; }
}
