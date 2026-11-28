/*
 * Medium: Find the longest contiguous span containing equal numbers of zeroes
 * and ones using a prefix-balance map.
 */
package com.bridgelabz.java_collections.java_map;

import java.util.HashMap;
import java.util.Map;

public class LongestBalancedBinarySpan {
    static int longest(int[] bits) {
        Map<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);
        int balance = 0;
        int best = 0;
        for (int index = 0; index < bits.length; index++) {
            int bit = bits[index];
            if (bit != 0 && bit != 1) {
                throw new IllegalArgumentException("Expected a binary value");
            }
            // Equal prefix balances enclose a span with equal counts.
            balance += bit == 0 ? -1 : 1;
            Integer first = firstIndex.putIfAbsent(balance, index);
            if (first != null) {
                best = Math.max(best, index - first);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int result = longest(new int[]{0, 1, 0, 1, 1, 1});
        assert result == 4;
        assert longest(new int[]{0, 0}) == 0;
        System.out.println(result);
    }
}
