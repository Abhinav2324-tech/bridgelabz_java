/*
 * Medium: Replace simple variable placeholders using a map. Keep unknown
 * placeholders literal and handle replacement text containing dollar signs or
 * backslashes.
 */
package com.bridgelabz.java_regex;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TemplateVariableExpansion {
    private static final Pattern PLACEHOLDER = Pattern.compile("\\$\\{([A-Za-z_][A-Za-z0-9_]*)}");

    static String expand(String template, Map<String, String> values) {
        Matcher matcher = PLACEHOLDER.matcher(template);
        StringBuilder output = new StringBuilder();
        // Quote each replacement so regex replacement metacharacters stay literal.
        while (matcher.find()) {
            String replacement = values.getOrDefault(matcher.group(1), matcher.group());
            matcher.appendReplacement(output, Matcher.quoteReplacement(replacement));
        }
        matcher.appendTail(output);
        return output.toString();
    }

    public static void main(String[] args) {
        String result = expand("Price ${price}; path ${path}; ${missing}",
                               Map.of("price", "$20", "path", "C:\\tmp"));
        assert result.equals("Price $20; path C:\\tmp; ${missing}");
        System.out.println(result);
    }
}
