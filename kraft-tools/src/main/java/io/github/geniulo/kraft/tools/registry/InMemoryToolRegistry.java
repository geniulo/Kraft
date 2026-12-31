package io.github.geniulo.kraft.tools.registry;

import io.github.geniulo.kraft.core.tools.ToolDefinition;
import io.github.geniulo.kraft.core.tools.ToolRegistry;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryToolRegistry implements ToolRegistry {
    private final Map<String, ToolDefinition> tools = new ConcurrentHashMap<>();

    @Override
    public void register(ToolDefinition tool) { tools.put(tool.name(), tool); }

    @Override
    public void unregister(String toolName) { tools.remove(toolName); }

    @Override
    public List<ToolDefinition> listTools() { return new ArrayList<>(tools.values()); }

    @Override
    public ToolDefinition getTool(String toolName) { return tools.get(toolName); }
}
