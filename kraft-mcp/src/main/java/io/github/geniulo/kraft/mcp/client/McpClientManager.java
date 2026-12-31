package io.github.geniulo.kraft.mcp.client;

import io.github.geniulo.kraft.core.mcp.McpServerDefinition;
import io.github.geniulo.kraft.core.mcp.McpServerRegistry;
import org.springframework.ai.mcp.McpClient;
import org.springframework.ai.mcp.client.transport.ServerParameters;
import org.springframework.ai.mcp.client.transport.StdioClientTransport;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class McpClientManager {
    private final McpServerRegistry registry;
    private final Map<String, McpClient> clients = new ConcurrentHashMap<>();

    public McpClientManager(McpServerRegistry registry) { this.registry = registry; }

    public McpClient connect(McpServerDefinition server) {
        McpClient existing = clients.get(server.id());
        if (existing != null) return existing;

        McpClient client;
        if ("stdio".equalsIgnoreCase(server.transport())) {
            ServerParameters params = ServerParameters.builder(server.commandOrUrl())
                    .env(server.env())
                    .build();
            client = new McpClient(new StdioClientTransport(params));
        } else if ("sse".equalsIgnoreCase(server.transport()) || "http".equalsIgnoreCase(server.transport())) {
            throw new UnsupportedOperationException("SSE/HTTP transport requires Spring AI MCP client starter");
        } else {
            throw new IllegalArgumentException("Unknown transport: " + server.transport());
        }

        client.initialize();
        clients.put(server.id(), client);
        return client;
    }

    public McpClient getClient(String serverId) { return clients.get(serverId); }

    public void disconnect(String serverId) {
        McpClient client = clients.remove(serverId);
        if (client != null) client.close();
    }

    public void disconnectAll() {
        clients.forEach((id, c) -> c.close());
        clients.clear();
    }
}
