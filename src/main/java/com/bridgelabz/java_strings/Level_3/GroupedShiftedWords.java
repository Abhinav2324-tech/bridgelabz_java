/*
 * Medium: Group lowercase ASCII strings whose letters differ by one constant
 * cyclic shift, preserving original group order.
 */
package com.bridgelabz.java_strings.Level_3;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class GroupedShiftedWords {
    static List<List<String>> group(List<String> words) {
        var groups = new LinkedHashMap<String, List<String>>();
        for (String word : words) {
            var normalized = new StringBuilder();
            // Normalize the first letter to a and express the rest relative to it.
            for (int index = 0; index < word.length(); index++) {
                char letter = word.charAt(index);
                if (letter < 'a' || letter > 'z') {
                    throw new IllegalArgumentException("Expected lowercase ASCII letters");
                }
                normalized.append((char) ('a' + Math.floorMod(letter - word.charAt(0), 26)));
            }
            groups.computeIfAbsent(normalized.toString(), key -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        var result = group(List.of("abc", "bcd", "az", "ba", "a", "z"));
        assert result.equals(List.of(List.of("abc", "bcd"), List.of("az", "ba"), List.of("a", "z")));
        System.out.println(result);
    }
}
