/*
 * Medium: Search each independently sorted row of a matrix with binary
 * search. Return the row and column of the first matching row.
 */
package com.bridgelabz.java_searching;

import java.util.Arrays;

public class SearchMatrixByRows {
    static int[] find(int[][] rows, int target) {
        // A different row can have a different length, so search each row separately.
        for (int row = 0; row < rows.length; row++) {
            int column = Arrays.binarySearch(rows[row], target);
            if (column >= 0) {
                return new int[]{row, column};
            }
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        int[][] rows = {{1, 4, 8}, {2, 5, 9}, {7, 10}};
        int[] result = find(rows, 9);
        assert Arrays.equals(result, new int[]{1, 2});
        assert Arrays.equals(find(rows, 6), new int[]{-1, -1});
        System.out.println(Arrays.toString(result));
    }
}
