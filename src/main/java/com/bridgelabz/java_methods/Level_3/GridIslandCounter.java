/*
 * Medium: Count connected land components in a rectangular binary grid using
 * four-neighbor flood fill. Leave the input grid intact.
 */
package com.bridgelabz.java_methods.Level_3;

import java.util.ArrayDeque;

public class GridIslandCounter {
    record Cell(int row, int column) {}

    static int count(int[][] grid) {
        if (grid.length == 0) {
            return 0;
        }
        boolean[][] seen = new boolean[grid.length][grid[0].length];
        int islands = 0;
        // Every unseen land cell starts one new component.
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (grid[row][column] == 1 && !seen[row][column]) {
                    islands++;
                    flood(grid, seen, row, column);
                }
            }
        }
        return islands;
    }

    private static void flood(int[][] grid, boolean[][] seen, int row, int column) {
        var pending = new ArrayDeque<Cell>();
        pending.push(new Cell(row, column));
        seen[row][column] = true;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!pending.isEmpty()) {
            Cell cell = pending.pop();
            for (int[] direction : directions) {
                int nextRow = cell.row + direction[0];
                int nextColumn = cell.column + direction[1];
                if (nextRow >= 0 && nextRow < grid.length && nextColumn >= 0
                        && nextColumn < grid[nextRow].length && grid[nextRow][nextColumn] == 1
                        && !seen[nextRow][nextColumn]) {
                    seen[nextRow][nextColumn] = true;
                    pending.push(new Cell(nextRow, nextColumn));
                }
            }
        }
    }

    public static void main(String[] args) {
        int[][] grid = {{1, 1, 0}, {0, 0, 1}, {1, 0, 1}};
        int result = count(grid);
        assert result == 3 && count(grid) == 3;
        System.out.println(result);
    }
}
