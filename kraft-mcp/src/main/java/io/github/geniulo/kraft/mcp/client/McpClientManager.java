package io.github.geniulo.kraft.mcp.client;

import io.github.geniulo.kraft.core.mcp.McpServerDefinition;
import io.github.geniulo.kraft.core.mcp.McpServerRegistry;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class McpClientManager {
    private final McpServerRegistry registry;
    private final Map<String, Object> clients = new ConcurrentHashMap<>();

    public McpClientManager(McpServerRegistry registry) { this.registry = registry; }

    public Object connect(McpServerDefinition server) {
        Object existing = clients.get(server.id());
        if (existing != null) return existing;
        // Placeholder for Spring AI McpClient initialization
        clients.put(server.id(), new Object());
        return clients.get(server.id());
    }

    public Object getClient(String serverId) { return clients.get(serverId); }

    public void disconnect(String serverId) { clients.remove(serverId); }

    public void disconnectAll() { clients.clear(); }
}
