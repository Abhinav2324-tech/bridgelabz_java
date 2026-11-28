/*
 * Medium: Find the longest common prefix of a list of strings. Return an
 * empty prefix for empty input or when the first characters differ.
 */
package com.bridgelabz.java_strings.Level_1;

import java.util.List;

public class CommonPrefix {
    static String prefix(List<String> words) {
        if (words.isEmpty()) {
            return "";
        }
        String first = words.get(0);
        int limit = first.length();
        for (String word : words) {
            int index = 0;
            // Compare only within the common prefix found so far.
            while (index < limit && index < word.length() && first.charAt(index) == word.charAt(index)) {
                index++;
            }
            limit = index;
        }
        return first.substring(0, limit);
    }

    public static void main(String[] args) {
        String result = prefix(List.of("flower", "flow", "flight"));
        assert result.equals("fl") && prefix(List.of()).isEmpty();
        System.out.println(result);
    }
}
