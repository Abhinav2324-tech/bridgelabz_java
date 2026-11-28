/*
 * Medium: Group words by length, retaining the order of first appearance for
 * each length and keeping duplicate words.
 */
package com.bridgelabz.java_collections.java_map;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GroupWordsByLength {
    static Map<Integer, List<String>> group(List<String> words) {
        Map<Integer, List<String>> buckets = new LinkedHashMap<>();
        // Create each length bucket the first time it appears.
        for (String word : words) {
            int length = word.codePointCount(0, word.length());
            buckets.computeIfAbsent(length, key -> new ArrayList<>()).add(word);
        }
        return buckets;
    }

    public static void main(String[] args) {
        var result = group(List.of("ant", "ox", "bee", "ox"));
        assert result.get(2).equals(List.of("ox", "ox"));
        assert new ArrayList<>(result.keySet()).equals(List.of(3, 2));
        System.out.println(result);
    }
}
