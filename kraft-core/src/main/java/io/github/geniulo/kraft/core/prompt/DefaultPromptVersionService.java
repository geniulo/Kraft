package io.github.geniulo.kraft.core.prompt;

import java.util.ArrayList;
import java.util.List;

public class DefaultPromptVersionService implements PromptVersionService {

    @Override
    public PromptVersionDiff diff(PromptTemplate from, PromptTemplate to) {
        List<String> fromLines = List.of(from.content().split("\\n"));
        List<String> toLines = List.of(to.content().split("\\n"));

        List<String> added = new ArrayList<>();
        List<String> removed = new ArrayList<>();
        List<String> changed = new ArrayList<>();

        int i = 0, j = 0;
        while (i < fromLines.size() || j < toLines.size()) {
            if (i < fromLines.size() && j < toLines.size() && fromLines.get(i).equals(toLines.get(j))) {
                i++;
                j++;
            } else if (j < toLines.size() && (i >= fromLines.size() || !containsInRest(fromLines, toLines.get(j), i))) {
                added.add(toLines.get(j));
                j++;
            } else if (i < fromLines.size()) {
                removed.add(fromLines.get(i));
                i++;
            } else {
                j++;
            }
        }

        int minLen = Math.min(fromLines.size(), toLines.size());
        for (int k = 0; k < minLen; k++) {
            if (!fromLines.get(k).equals(toLines.get(k))) {
                changed.add("- " + fromLines.get(k));
                changed.add("+ " + toLines.get(k));
            }
        }

        return new PromptVersionDiff(from.name(), from.version(), to.version(), added, removed, changed);
    }

    @Override
    public int latestVersion(String name, PromptTemplateRepository repository) {
        List<PromptTemplate> versions = repository.findVersionsByName(name);
        return versions.stream().mapToInt(PromptTemplate::version).max().orElse(0);
    }

    private boolean containsInRest(List<String> lines, String target, int fromIndex) {
        for (int i = fromIndex; i < lines.size(); i++) {
            if (lines.get(i).equals(target)) return true;
        }
        return false;
    }
}
