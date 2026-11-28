/*
 * Medium: Answer inclusive array range-sum queries in O(1) after O(n)
 * preprocessing. Use long totals and validate query bounds.
 */
package com.bridgelabz.java_complexity;

public class PrefixRangeSums {
    private final long[] totals;

    PrefixRangeSums(int[] values) {
        totals = new long[values.length + 1];
        // The extra zero represents the sum before the first element.
        for (int index = 0; index < values.length; index++) {
            totals[index + 1] = totals[index] + values[index];
        }
    }

    long sum(int start, int end) {
        if (start < 0 || end < start || end >= totals.length - 1) {
            throw new IndexOutOfBoundsException("Invalid inclusive range");
        }
        return totals[end + 1] - totals[start];
    }

    public static void main(String[] args) {
        var sums = new PrefixRangeSums(new int[]{5, -2, 4, Integer.MAX_VALUE});
        assert sums.sum(1, 2) == 2 && sums.sum(2, 3) == 2147483651L;
        System.out.println(sums.sum(0, 2));
    }
}
