/*
 * Medium: Locate a target in a rotated sorted array of distinct integers in
 * O(log n) time. Return -1 for an absent target.
 */
package com.bridgelabz.java_searching;

public class RotatedSortedSearch {
    static int indexOf(int[] values, int target) {
        int low = 0, high = values.length - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            if (values[middle] == target) {
                return middle;
            }
            // At least one half is sorted, so its endpoints bound its values.
            if (values[low] <= values[middle]) {
                if (values[low] <= target && target < values[middle]) {
                    high = middle - 1;
                } else {
                    low = middle + 1;
                }
            } else if (values[middle] < target && target <= values[high]) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] values = {4, 5, 6, 7, 0, 1, 2};
        assert indexOf(values, 0) == 4 && indexOf(values, 3) == -1;
        assert indexOf(new int[]{1}, 1) == 0;
        System.out.println(indexOf(values, 0));
    }
}
