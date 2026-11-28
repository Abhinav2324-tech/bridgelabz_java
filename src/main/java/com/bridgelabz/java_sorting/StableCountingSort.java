/*
 * Medium: Stably sort scored records whose scores are between zero and a
 * supplied maximum. Preserve input order within each score.
 */
package com.bridgelabz.java_sorting;

import java.util.Arrays;
import java.util.List;

public class StableCountingSort {
    record Entry(String name, int score) {}

    static List<Entry> sort(List<Entry> entries, int maximum) {
        if (maximum < 0) {
            throw new IllegalArgumentException("Maximum must be nonnegative");
        }
        int[] positions = new int[Math.addExact(maximum, 1)];
        for (Entry entry : entries) {
            if (entry.score < 0 || entry.score > maximum) {
                throw new IllegalArgumentException("Score is out of range");
            }
            positions[entry.score]++;
        }
        for (int score = 1; score < positions.length; score++) {
            positions[score] += positions[score - 1];
        }
        Entry[] sorted = new Entry[entries.size()];
        // Processing from the end keeps equal scores in original order.
        for (Entry entry : entries.reversed()) {
            sorted[--positions[entry.score]] = entry;
        }
        return Arrays.asList(sorted);
    }

    public static void main(String[] args) {
        var a = new Entry("A", 2);
        var b = new Entry("B", 1);
        var c = new Entry("C", 2);
        var result = sort(List.of(a, b, c), 3);
        assert result.equals(List.of(b, a, c));
        System.out.println(result);
    }
}
