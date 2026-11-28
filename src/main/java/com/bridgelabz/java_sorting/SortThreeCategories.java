/*
 * Medium: Sort an array containing only 0, 1, and 2 in one partitioning pass
 * and constant extra space.
 */
package com.bridgelabz.java_sorting;

import java.util.Arrays;

public class SortThreeCategories {
    static void sort(int[] values) {
        int low = 0, scan = 0, high = values.length - 1;
        // Keep zeroes before low and twos after high, with unclassified values between scan and high.
        while (scan <= high) {
            switch (values[scan]) {
                case 0 -> swap(values, low++, scan++);
                case 1 -> scan++;
                case 2 -> swap(values, scan, high--);
                default -> throw new IllegalArgumentException("Expected 0, 1, or 2");
            }
        }
    }

    private static void swap(int[] values, int first, int second) {
        int previous = values[first];
        values[first] = values[second];
        values[second] = previous;
    }

    public static void main(String[] args) {
        int[] result = {2, 0, 2, 1, 1, 0};
        sort(result);
        assert Arrays.equals(result, new int[]{0, 0, 1, 1, 2, 2});
        System.out.println(Arrays.toString(result));
    }
}
