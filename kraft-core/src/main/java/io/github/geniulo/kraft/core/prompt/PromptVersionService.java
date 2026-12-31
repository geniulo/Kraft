package io.github.geniulo.kraft.core.prompt;

public interface PromptVersionService {
    PromptVersionDiff diff(PromptTemplate from, PromptTemplate to);
    int latestVersion(String name, PromptTemplateRepository repository);
}
