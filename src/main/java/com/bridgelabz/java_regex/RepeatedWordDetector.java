/*
 * Medium: Find adjacent duplicate words case-insensitively using a regex
 * backreference. Match whole words separated by whitespace.
 */
package com.bridgelabz.java_regex;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class RepeatedWordDetector {
    private static final Pattern REPEAT = Pattern.compile(
            "\\b(\\p{L}+)\\s+\\1\\b", Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);

    static List<String> find(String text) {
        var matcher = REPEAT.matcher(text);
        List<String> duplicates = new ArrayList<>();
        // Each successful match stores the first spelling from the repeated pair.
        while (matcher.find()) {
            duplicates.add(matcher.group(1));
        }
        return duplicates;
    }

    public static void main(String[] args) {
        var result = find("This this works; go GO now, no nobody.");
        assert result.equals(List.of("This", "go"));
        System.out.println(result);
    }
}
