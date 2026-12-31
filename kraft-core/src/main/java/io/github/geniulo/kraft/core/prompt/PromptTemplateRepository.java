package io.github.geniulo.kraft.core.prompt;

import java.util.List;
import java.util.Optional;

public interface PromptTemplateRepository {
    PromptTemplate save(PromptTemplate template);
    Optional<PromptTemplate> findById(String id);
    Optional<PromptTemplate> findByNameAndVersion(String name, int version);
    List<PromptTemplate> findVersionsByName(String name);
    List<PromptTemplate> findAll();
    void delete(String id);
}
