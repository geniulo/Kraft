package io.github.geniulo.kraft.llm.cache;

import io.github.geniulo.kraft.core.cache.CachedResponse;
import io.github.geniulo.kraft.core.cache.SemanticCache;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

public class InMemorySemanticCache implements SemanticCache {
    private final List<Entry> entries = new CopyOnWriteArrayList<>();

    private record Entry(List<Float> embedding, String query, String response, String providerId, Instant cachedAt) {}

    @Override
    public Optional<CachedResponse> lookup(List<Float> queryEmbedding, double threshold) {
        CachedResponse best = null;
        double bestSim = threshold;
        for (Entry e : entries) {
            double sim = cosineSimilarity(queryEmbedding, e.embedding);
            if (sim >= bestSim) {
                bestSim = sim;
                best = new CachedResponse(e.query, e.response, e.providerId, sim, e.cachedAt);
            }
        }
        return Optional.ofNullable(best);
    }

    @Override
    public void store(List<Float> queryEmbedding, String query, String response, String providerId) {
        entries.add(new Entry(new ArrayList<>(queryEmbedding), query, response, providerId, Instant.now()));
    }

    @Override
    public void clear() { entries.clear(); }

    public int size() { return entries.size(); }

    private double cosineSimilarity(List<Float> a, List<Float> b) {
        if (a == null || b == null || a.size() != b.size() || a.isEmpty()) return 0.0;
        double dot = 0, na = 0, nb = 0;
        for (int i = 0; i < a.size(); i++) {
            float x = a.get(i), y = b.get(i);
            dot += x * y; na += x * x; nb += y * y;
        }
        if (na == 0 || nb == 0) return 0.0;
        return dot / (Math.sqrt(na) * Math.sqrt(nb));
    }
}
