package io.github.geniulo.kraft.core.prompt;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DefaultPromptRenderer implements PromptRenderer {

    private static final Pattern PLACEHOLDER = Pattern.compile("\\{\\{(\\w+)\\}\\}");

    @Override
    public String render(String templateContent, Map<String, Object> variables) {
        if (templateContent == null) return "";
        Matcher m = PLACEHOLDER.matcher(templateContent);
        StringBuffer sb = new StringBuffer();
        while (m.find()) {
            String key = m.group(1);
            Object val = variables != null ? variables.get(key) : null;
            String replacement = val != null ? val.toString() : "";
            m.appendReplacement(sb, Matcher.quoteReplacement(replacement));
        }
        m.appendTail(sb);
        return sb.toString();
    }

    @Override
    public String render(PromptTemplate template, Map<String, Object> variables) {
        return render(template.content(), variables);
    }
}
