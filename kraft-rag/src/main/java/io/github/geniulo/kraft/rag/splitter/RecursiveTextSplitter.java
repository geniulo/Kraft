package io.github.geniulo.kraft.rag.splitter;

import io.github.geniulo.kraft.core.rag.RagDocument;
import io.github.geniulo.kraft.core.rag.TextSplitter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class RecursiveTextSplitter implements TextSplitter {
    private final int chunkSize;
    private final int chunkOverlap;

    public RecursiveTextSplitter(int chunkSize, int chunkOverlap) {
        this.chunkSize = chunkSize;
        this.chunkOverlap = chunkOverlap;
    }

    public RecursiveTextSplitter() { this(1000, 200); }

    @Override
    public List<RagDocument> split(RagDocument document) { return split(document.content()); }

    @Override
    public List<RagDocument> split(String text) {
        List<RagDocument> chunks = new ArrayList<>();
        if (text == null || text.isEmpty()) return chunks;
        int start = 0;
        while (start < text.length()) {
            int end = Math.min(start + chunkSize, text.length());
            chunks.add(new RagDocument(UUID.randomUUID().toString(), text.substring(start, end), Map.of()));
            if (end == text.length()) break;
            start = end - chunkOverlap;
            if (start < 0) start = 0;
        }
        return chunks;
    }
}
