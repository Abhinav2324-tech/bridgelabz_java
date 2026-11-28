/*
 * Medium: Find the maximum sum of a nonempty contiguous subarray in O(n) time
 * and O(1) extra space, including all-negative inputs.
 */
package com.bridgelabz.java_complexity;

public class LinearMaximumSubarray {
    static long maximum(int[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("Expected at least one value");
        }
        long endingHere = values[0];
        long best = endingHere;
        // Either extend the previous subarray or begin again at this position.
        for (int index = 1; index < values.length; index++) {
            endingHere = Math.max(values[index], endingHere + values[index]);
            best = Math.max(best, endingHere);
        }
        return best;
    }

    public static void main(String[] args) {
        long result = maximum(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4});
        assert result == 6 && maximum(new int[]{-9, -3, -5}) == -3;
        System.out.println(result);
    }
}
