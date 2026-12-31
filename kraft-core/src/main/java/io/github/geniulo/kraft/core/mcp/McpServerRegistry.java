package io.github.geniulo.kraft.core.mcp;

public interface McpServerRegistry {
    void register(McpServerDefinition server);
    void unregister(String serverId);
    McpServerDefinition getServer(String serverId);
}
