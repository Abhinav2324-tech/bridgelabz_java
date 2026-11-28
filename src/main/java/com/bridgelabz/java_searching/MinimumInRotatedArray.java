/*
 * Medium: Find the minimum in a nonempty rotated sorted array with duplicates
 * by comparing midpoint and right endpoint values.
 */
package com.bridgelabz.java_searching;

public class MinimumInRotatedArray {
    static int minimum(int[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("Array must be nonempty");
        }
        int low = 0, high = values.length - 1;
        while (low < high) {
            int middle = low + (high - low) / 2;
            // Equal endpoints leave the side ambiguous, but one duplicate can be discarded.
            if (values[middle] == values[high]) {
                high--;
            } else if (values[middle] > values[high]) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return values[low];
    }

    public static void main(String[] args) {
        assert minimum(new int[]{2, 2, 2, 0, 1, 2}) == 0;
        assert minimum(new int[]{4, 4, 4}) == 4 && minimum(new int[]{1, 2, 3}) == 1;
        System.out.println(minimum(new int[]{3, 5, 1, 1, 2}));
    }
}
