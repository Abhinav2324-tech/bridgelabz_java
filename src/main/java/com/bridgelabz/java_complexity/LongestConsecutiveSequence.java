/*
 * Medium: Find the length of the longest run of consecutive integers in an
 * unsorted array in expected linear time. Ignore duplicates.
 */
package com.bridgelabz.java_complexity;

import java.util.HashSet;

public class LongestConsecutiveSequence {
    static int longest(int[] values) {
        var distinct = new HashSet<Integer>();
        for (int value : values) {
            distinct.add(value);
        }
        int best = 0;
        // Walk a run only from the value that has no predecessor.
        for (int start : distinct) {
            if (start != Integer.MIN_VALUE && distinct.contains(start - 1)) {
                continue;
            }
            int end = start;
            while (end != Integer.MAX_VALUE && distinct.contains(end + 1)) {
                end++;
            }
            best = Math.max(best, end - start + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        int result = longest(new int[]{100, 4, 200, 1, 3, 2, 2});
        assert result == 4 && longest(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}) == 1;
        System.out.println(result);
    }
}
