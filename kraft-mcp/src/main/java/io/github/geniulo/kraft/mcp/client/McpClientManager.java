package io.github.geniulo.kraft.mcp.client;

import io.github.geniulo.kraft.core.mcp.McpServerDefinition;
import io.github.geniulo.kraft.core.mcp.McpServerRegistry;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Manages MCP server connections. Delegates to Spring AI MCP auto-configuration.
 */
public class McpClientManager {

    private final McpServerRegistry registry;
    private final Map<String, Object> clients = new ConcurrentHashMap<>();

    public McpClientManager(McpServerRegistry registry) {
        this.registry = registry;
    }

    public void register(String serverId, Object client) {
        clients.put(serverId, client);
    }

    public Object getClient(String serverId) {
        return clients.get(serverId);
    }

    public void disconnect(String serverId) {
        clients.remove(serverId);
    }

    public void disconnectAll() {
        clients.clear();
    }
}
