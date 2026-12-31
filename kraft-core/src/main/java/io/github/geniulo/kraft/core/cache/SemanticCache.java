package io.github.geniulo.kraft.core.cache;

import java.util.List;
import java.util.Optional;

public interface SemanticCache {
    Optional<CachedResponse> lookup(List<Float> queryEmbedding, double threshold);
    void store(List<Float> queryEmbedding, String query, String response, String providerId);
    void clear();
}
