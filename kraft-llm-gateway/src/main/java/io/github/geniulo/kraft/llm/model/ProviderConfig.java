package io.github.geniulo.kraft.llm.model;

import java.util.Map;

public record ProviderConfig(String id, String type, String baseUrl, String apiKey, String model, int priority, boolean enabled, Map<String, Object> extra) {}
