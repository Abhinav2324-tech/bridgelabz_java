/*
 * Medium: Sort an array in which each value is at most k positions from its
 * sorted position, using a heap with no more than k + 1 values.
 */
package com.bridgelabz.java_sorting;

import java.util.Arrays;
import java.util.PriorityQueue;

public class SortNearlyOrderedArray {
    static int[] sort(int[] values, int distance) {
        if (distance < 0) {
            throw new IllegalArgumentException("Distance must be nonnegative");
        }
        var upcoming = new PriorityQueue<Integer>();
        int[] result = new int[values.length];
        int write = 0;
        // The next sorted value must be present once k + 1 candidates have been read.
        for (int value : values) {
            upcoming.add(value);
            if (upcoming.size() > distance) {
                result[write++] = upcoming.remove();
            }
        }
        while (!upcoming.isEmpty()) {
            result[write++] = upcoming.remove();
        }
        return result;
    }

    public static void main(String[] args) {
        int[] result = sort(new int[]{3, 1, 2, 5, 4, 6}, 2);
        assert Arrays.equals(result, new int[]{1, 2, 3, 4, 5, 6});
        assert Arrays.equals(sort(new int[]{1, 2}, 0), new int[]{1, 2});
        System.out.println(Arrays.toString(result));
    }
}
