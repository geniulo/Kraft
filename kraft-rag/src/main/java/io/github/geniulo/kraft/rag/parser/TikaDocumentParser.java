package io.github.geniulo.kraft.rag.parser;

import io.github.geniulo.kraft.core.rag.DocumentParser;
import io.github.geniulo.kraft.core.rag.RagDocument;
import org.apache.tika.Tika;
import org.apache.tika.metadata.Metadata;

import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class TikaDocumentParser implements DocumentParser {
    private final Tika tika = new Tika();

    @Override
    public List<RagDocument> parse(InputStream input, String mimeType) {
        try {
            String text = tika.parseToString(input, new Metadata());
            return List.of(new RagDocument(UUID.randomUUID().toString(), text, Map.of("mimeType", mimeType)));
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse document", e);
        }
    }

    @Override
    public List<RagDocument> parse(String text) {
        return List.of(new RagDocument(UUID.randomUUID().toString(), text, Map.of()));
    }
}
