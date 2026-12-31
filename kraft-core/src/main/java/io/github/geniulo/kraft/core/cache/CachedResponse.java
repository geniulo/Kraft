package io.github.geniulo.kraft.core.cache;

import java.time.Instant;

public record CachedResponse(String query, String response, String providerId, double similarity, Instant cachedAt) {}
