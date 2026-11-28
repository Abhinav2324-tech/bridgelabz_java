/*
 * Medium: Count unordered index pairs whose values sum to a target. Repeated
 * values at different positions count separately.
 */
package com.bridgelabz.java_collections.java_map;

import java.util.HashMap;
import java.util.Map;

public class DistinctPairsWithTarget {
    static long count(int[] values, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        long pairs = 0;
        for (int value : values) {
            // Count only earlier complements so each index pair is counted once.
            long complement = (long) target - value;
            if (complement >= Integer.MIN_VALUE && complement <= Integer.MAX_VALUE) {
                pairs += seen.getOrDefault((int) complement, 0);
            }
            seen.merge(value, 1, Integer::sum);
        }
        return pairs;
    }

    public static void main(String[] args) {
        long result = count(new int[]{1, 3, 3, 1, 2, 2}, 4);
        assert result == 5;
        assert count(new int[]{Integer.MAX_VALUE, 1}, Integer.MIN_VALUE) == 0;
        System.out.println(result);
    }
}
