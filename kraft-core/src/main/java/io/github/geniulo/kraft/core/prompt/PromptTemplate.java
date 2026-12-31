package io.github.geniulo.kraft.core.prompt;

import java.time.Instant;
import java.util.Map;

public record PromptTemplate(String id, String name, String content, int version, Instant createdAt, Map<String, Object> metadata) {}
