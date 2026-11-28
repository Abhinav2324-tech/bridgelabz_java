/*
 * Medium: For each fixed-width window, report its number of distinct values.
 * Pair a set with a frequency map to handle repeated values.
 */
package com.bridgelabz.java_collections.java_set;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class UniqueWindowCounts {
    static List<Integer> count(int[] values, int width) {
        if (width < 1 || width > values.length) {
            throw new IllegalArgumentException("Window width is out of range");
        }
        Map<Integer, Integer> frequency = new HashMap<>();
        Set<Integer> distinct = new HashSet<>();
        List<Integer> result = new ArrayList<>();
        for (int index = 0; index < values.length; index++) {
            int incoming = values[index];
            frequency.merge(incoming, 1, Integer::sum);
            distinct.add(incoming);
            // Remove an outgoing value from the set only after its final occurrence leaves.
            if (index >= width) {
                int outgoing = values[index - width];
                if (frequency.merge(outgoing, -1, Integer::sum) == 0) {
                    frequency.remove(outgoing);
                    distinct.remove(outgoing);
                }
            }
            if (index >= width - 1) {
                result.add(distinct.size());
            }
        }
        return result;
    }

    public static void main(String[] args) {
        var result = count(new int[]{1, 2, 1, 3, 3}, 3);
        assert result.equals(List.of(2, 3, 2));
        System.out.println(result);
    }
}
