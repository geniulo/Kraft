package io.github.geniulo.kraft.core.rag;

import java.util.Map;

public record RagDocument(String id, String content, Map<String, Object> metadata) {}
