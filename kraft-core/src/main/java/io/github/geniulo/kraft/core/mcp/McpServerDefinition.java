package io.github.geniulo.kraft.core.mcp;

import java.util.Map;

public record McpServerDefinition(String id, String name, String transport, String commandOrUrl, Map<String, String> env) {}
