package io.github.geniulo.kraft.core.rag;

import java.util.List;

public interface TextSplitter {
    List<RagDocument> split(RagDocument document);
    List<RagDocument> split(String text);
}
