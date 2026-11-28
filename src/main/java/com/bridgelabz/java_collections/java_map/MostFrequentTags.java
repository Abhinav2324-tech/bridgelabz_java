/*
 * Medium: Return up to k distinct tags ordered by decreasing frequency,
 * breaking ties in alphabetical order.
 */
package com.bridgelabz.java_collections.java_map;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MostFrequentTags {
    static List<String> rank(List<String> tags, int limit) {
        if (limit < 0) {
            throw new IllegalArgumentException("Limit must be nonnegative");
        }
        Map<String, Integer> counts = new HashMap<>();
        // Count occurrences before ranking the distinct tags.
        for (String tag : tags) {
            counts.merge(tag, 1, Integer::sum);
        }
        return counts.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(limit).map(Map.Entry::getKey).toList();
    }

    public static void main(String[] args) {
        var result = rank(List.of("io", "java", "git", "io", "java"), 2);
        assert result.equals(List.of("io", "java"));
        assert rank(List.of("io"), 0).isEmpty();
        System.out.println(result);
    }
}
