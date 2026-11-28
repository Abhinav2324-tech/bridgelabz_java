/*
 * Medium: Search a rectangular matrix whose rows and columns each increase
 * left to right and top to bottom. Use O(rows + columns) steps.
 */
package com.bridgelabz.java_searching;

public class SearchSortedMatrix {
    static boolean contains(int[][] matrix, int target) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }
        int row = 0, column = matrix[0].length - 1;
        // At the top-right of the remaining area, remove one row or column per step.
        while (row < matrix.length && column >= 0) {
            int current = matrix[row][column];
            if (current == target) {
                return true;
            }
            if (current > target) {
                column--;
            } else {
                row++;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] values = {{1, 4, 7}, {2, 5, 9}, {3, 8, 12}};
        assert contains(values, 8) && !contains(values, 6) && !contains(new int[0][], 1);
        System.out.println(contains(values, 8));
    }
}
