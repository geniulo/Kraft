package io.github.geniulo.kraft.core.rag;

import java.io.InputStream;
import java.util.List;

public interface DocumentParser {
    List<RagDocument> parse(InputStream input, String mimeType);
    List<RagDocument> parse(String text);
}
