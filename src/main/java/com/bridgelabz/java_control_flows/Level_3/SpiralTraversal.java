/*
 * Medium: Visit every element in a rectangular matrix in clockwise spiral
 * order, including single-row and single-column matrices.
 */
package com.bridgelabz.java_control_flows.Level_3;

import java.util.ArrayList;
import java.util.List;

public class SpiralTraversal {
    static List<Integer> spiral(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix.length == 0) {
            return result;
        }
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;
        // Trace one perimeter at a time and shrink its four boundaries.
        while (top <= bottom && left <= right) {
            for (int col = left; col <= right; col++) {
                result.add(matrix[top][col]);
            }
            top++;
            for (int row = top; row <= bottom; row++) {
                result.add(matrix[row][right]);
            }
            right--;
            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    result.add(matrix[bottom][col]);
                }
                bottom--;
            }
            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    result.add(matrix[row][left]);
                }
                left++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        var result = spiral(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}});
        assert result.equals(List.of(1, 2, 3, 6, 9, 8, 7, 4, 5));
        assert spiral(new int[][]{{1}, {2}}).equals(List.of(1, 2));
        System.out.println(result);
    }
}
