package io.github.geniulo.kraft.llm.model;

import org.springframework.boot.context.properties.ConfigurationProperties;
import java.util.List;

@ConfigurationProperties(prefix = "kraft.llm.gateway")
public class GatewayProperties {
    private List<ProviderConfig> providers;
    private int circuitBreakerFailureThreshold = 5;
    private long circuitBreakerOpenDurationMs = 30000;
    private boolean semanticCacheEnabled = false;
    private String semanticCacheSimilarityThreshold = "0.95";

    public List<ProviderConfig> getProviders() { return providers; }
    public void setProviders(List<ProviderConfig> providers) { this.providers = providers; }
    public int getCircuitBreakerFailureThreshold() { return circuitBreakerFailureThreshold; }
    public void setCircuitBreakerFailureThreshold(int v) { this.circuitBreakerFailureThreshold = v; }
    public long getCircuitBreakerOpenDurationMs() { return circuitBreakerOpenDurationMs; }
    public void setCircuitBreakerOpenDurationMs(long v) { this.circuitBreakerOpenDurationMs = v; }
    public boolean isSemanticCacheEnabled() { return semanticCacheEnabled; }
    public void setSemanticCacheEnabled(boolean v) { this.semanticCacheEnabled = v; }
    public String getSemanticCacheSimilarityThreshold() { return semanticCacheSimilarityThreshold; }
    public void setSemanticCacheSimilarityThreshold(String v) { this.semanticCacheSimilarityThreshold = v; }
}
