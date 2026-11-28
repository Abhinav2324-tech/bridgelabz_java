/*
 * Medium: Find the first and last index of a target in a sorted array that
 * can contain duplicates. Run both bound searches in logarithmic time.
 */
package com.bridgelabz.java_searching;

import java.util.Arrays;

public class FindValueBounds {
    static int[] range(int[] values, int target) {
        int first = bound(values, target, false);
        if (first == values.length || values[first] != target) {
            return new int[]{-1, -1};
        }
        return new int[]{first, bound(values, target, true) - 1};
    }

    private static int bound(int[] values, int target, boolean upper) {
        int low = 0, high = values.length;
        // For the upper bound, skip positions equal to the target too.
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] < target || upper && values[middle] == target) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
    }

    public static void main(String[] args) {
        int[] result = range(new int[]{1, 2, 2, 2, 4}, 2);
        assert Arrays.equals(result, new int[]{1, 3});
        assert Arrays.equals(range(new int[]{1, 2}, 3), new int[]{-1, -1});
        System.out.println(Arrays.toString(result));
    }
}
