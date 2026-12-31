package io.github.geniulo.kraft.mcp.registry;

import io.github.geniulo.kraft.core.mcp.McpServerDefinition;
import io.github.geniulo.kraft.core.mcp.McpServerRegistry;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryMcpServerRegistry implements McpServerRegistry {
    private final Map<String, McpServerDefinition> servers = new ConcurrentHashMap<>();

    @Override
    public void register(McpServerDefinition server) { servers.put(server.id(), server); }

    @Override
    public void unregister(String serverId) { servers.remove(serverId); }

    @Override
    public McpServerDefinition getServer(String serverId) { return servers.get(serverId); }
}
