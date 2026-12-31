package io.github.geniulo.kraft.llm.service;

import io.github.geniulo.kraft.core.llm.LlmGateway;
import io.github.geniulo.kraft.llm.model.GatewayProperties;
import io.github.geniulo.kraft.llm.model.ProviderConfig;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class DefaultLlmGateway implements LlmGateway {
    private final GatewayProperties props;
    private final ConcurrentHashMap<String, AtomicInteger> failures = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Long> openUntil = new ConcurrentHashMap<>();

    public DefaultLlmGateway(GatewayProperties props) { this.props = props; }

    @Override
    public String resolveProvider(String tenantId, String capability) {
        List<ProviderConfig> enabled = props.getProviders().stream()
                .filter(ProviderConfig::enabled)
                .sorted(Comparator.comparingInt(ProviderConfig::priority))
                .toList();
        for (ProviderConfig p : enabled) {
            if (isHealthy(p.id())) return p.id();
        }
        return enabled.isEmpty() ? null : enabled.get(0).id();
    }

    @Override
    public boolean isHealthy(String providerId) {
        Long until = openUntil.get(providerId);
        if (until != null && System.currentTimeMillis() < until) return false;
        if (until != null) { openUntil.remove(providerId); failures.remove(providerId); }
        return true;
    }

    public void recordFailure(String providerId) {
        int count = failures.computeIfAbsent(providerId, k -> new AtomicInteger(0)).incrementAndGet();
        if (count >= props.getCircuitBreakerFailureThreshold()) {
            openUntil.put(providerId, System.currentTimeMillis() + props.getCircuitBreakerOpenDurationMs());
        }
    }

    public void recordSuccess(String providerId) {
        failures.remove(providerId);
        openUntil.remove(providerId);
    }
}
