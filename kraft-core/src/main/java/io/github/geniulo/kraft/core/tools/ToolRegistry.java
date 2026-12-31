package io.github.geniulo.kraft.core.tools;

import java.util.List;

public interface ToolRegistry {
    void register(ToolDefinition tool);
    void unregister(String toolName);
    List<ToolDefinition> listTools();
    ToolDefinition getTool(String toolName);
}
