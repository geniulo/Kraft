package io.github.geniulo.kraft.rag.retriever;

import io.github.geniulo.kraft.core.rag.RagDocument;
import io.github.geniulo.kraft.core.rag.Retriever;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;
import java.util.Map;

public class PgVectorRetriever implements Retriever {
    private final JdbcTemplate jdbcTemplate;
    private final EmbeddingModel embeddingModel;
    private final String tableName;

    public PgVectorRetriever(JdbcTemplate jdbcTemplate, EmbeddingModel embeddingModel) {
        this(jdbcTemplate, embeddingModel, "vector_store");
    }

    public PgVectorRetriever(JdbcTemplate jdbcTemplate, EmbeddingModel embeddingModel, String tableName) {
        this.jdbcTemplate = jdbcTemplate;
        this.embeddingModel = embeddingModel;
        this.tableName = tableName;
    }

    @Override
    public List<RagDocument> retrieve(String query, int topK) { return retrieve(query, topK, Map.of()); }

    @Override
    public List<RagDocument> retrieve(String query, int topK, Map<String, Object> filters) {
        float[] queryVec = embeddingModel.embed(query);
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < queryVec.length; i++) {
            if (i > 0) sb.append(",");
            sb.append(queryVec[i]);
        }
        sb.append("]");
        String vecLiteral = sb.toString();

        String sql = "SELECT id, content, metadata, 1 - (embedding <=> ?::vector) AS similarity FROM "
                + tableName + " ORDER BY embedding <=> ?::vector LIMIT ?";

        return jdbcTemplate.query(sql, (rs, rowNum) -> new RagDocument(
                rs.getString("id"),
                rs.getString("content"),
                Map.of("similarity", rs.getDouble("similarity"))
        ), vecLiteral, vecLiteral, topK);
    }
}
