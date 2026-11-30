/*
 * Medium: Combine two sorted arrays of marks into one sorted array without
 * sorting the entire result again.
 */
package com.bridgelabz.java_sorting;

import java.util.Arrays;

public class MergeTwoSortedMarkLists {
    static int[] merge(int[] first, int[] second) {
        // Compare the leading values of the two sorted halves and copy the smaller one next.
        int[] result = new int[first.length + second.length];
        int left = 0;
        int right = 0;
        // Copy the smaller available mark at every output position.
        for (int index = 0; index < result.length; index++) {
            if (right == second.length || left < first.length && first[left] <= second[right]) {
                result[index] = first[left++];
            } else {
                result[index] = second[right++];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        int[] result = merge(new int[]{50, 60, 90}, new int[]{55, 60, 80});
        assert Arrays.equals(result, new int[]{50, 55, 60, 60, 80, 90});
        System.out.println(Arrays.toString(result));
    }
}
