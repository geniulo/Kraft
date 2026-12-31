package io.github.geniulo.kraft.core.prompt;

import java.util.List;

public record PromptVersionDiff(String name, int fromVersion, int toVersion, List<String> addedLines, List<String> removedLines, List<String> changedLines) {}
