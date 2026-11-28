/*
 * Medium: Count out-of-order index pairs in O(n log n) time with merge sort.
 * Ignore ties and keep the original array intact.
 */
package com.bridgelabz.java_complexity;

public class InversionCounting {
    static long count(int[] values) {
        return split(values.clone(), new int[values.length], 0, values.length);
    }

    private static long split(int[] values, int[] merged, int start, int end) {
        if (end - start < 2) {
            return 0;
        }
        int middle = start + (end - start) / 2;
        long inversions = split(values, merged, start, middle) + split(values, merged, middle, end);
        int left = start;
        int right = middle;
        for (int index = start; index < end; index++) {
            if (right == end || left < middle && values[left] <= values[right]) {
                merged[index] = values[left++];
            } else {
                // This right value is smaller than all remaining left values.
                inversions += middle - left;
                merged[index] = values[right++];
            }
        }
        System.arraycopy(merged, start, values, start, end - start);
        return inversions;
    }

    public static void main(String[] args) {
        int[] sample = {2, 4, 1, 3, 5};
        long result = count(sample);
        assert result == 3 && sample[0] == 2 && count(new int[]{2, 2, 1}) == 2;
        System.out.println(result);
    }
}
