/*
 * Medium: Search a sorted array by doubling an upper bound before running
 * binary search inside the bounded range.
 */
package com.bridgelabz.java_searching;

import java.util.Arrays;

public class ExponentialArraySearch {
    static int indexOf(int[] values, int target) {
        if (values.length == 0) {
            return -1;
        }
        int bound = 1;
        // Stop at the first sampled element at least as large as the target.
        while (bound < values.length && values[bound] < target) {
            bound = bound > values.length / 2 ? values.length : bound * 2;
        }
        int end = bound < values.length ? bound + 1 : values.length;
        int index = Arrays.binarySearch(values, bound / 2, end, target);
        return index < 0 ? -1 : index;
    }

    public static void main(String[] args) {
        int[] values = {1, 3, 7, 8, 12, 20};
        assert indexOf(values, 1) == 0 && indexOf(values, 20) == 5 && indexOf(values, 19) == -1;
        System.out.println(indexOf(values, 8));
    }
}
