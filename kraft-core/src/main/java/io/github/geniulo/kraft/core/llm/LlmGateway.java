package io.github.geniulo.kraft.core.llm;

public interface LlmGateway {
    String resolveProvider(String tenantId, String capability);
    boolean isHealthy(String providerId);
}
