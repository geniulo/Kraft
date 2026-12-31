package io.github.geniulo.kraft.core.rag;

import java.util.List;
import java.util.Map;

public interface Retriever {
    List<RagDocument> retrieve(String query, int topK);
    List<RagDocument> retrieve(String query, int topK, Map<String, Object> filters);
}
