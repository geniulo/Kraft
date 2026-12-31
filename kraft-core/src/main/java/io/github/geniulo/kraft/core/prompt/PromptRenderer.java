package io.github.geniulo.kraft.core.prompt;

import java.util.Map;

public interface PromptRenderer {
    String render(String templateContent, Map<String, Object> variables);
    String render(PromptTemplate template, Map<String, Object> variables);
}
