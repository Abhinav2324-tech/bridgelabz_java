/*
 * Medium: Find the shortest path between two cells in a rectangular grid
 * using four-direction moves and treating # as blocked.
 */
package com.bridgelabz.java_collections.java_queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class BreadthFirstGridPath {
    record Step(int row, int column, int distance) {}

    static int distance(char[][] grid, int endRow, int endColumn) {
        int width = grid[0].length;
        if (grid[0][0] == '#' || grid[endRow][endColumn] == '#') {
            return -1;
        }
        boolean[][] seen = new boolean[grid.length][width];
        Queue<Step> frontier = new ArrayDeque<>();
        frontier.add(new Step(0, 0, 0));
        seen[0][0] = true;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        // FIFO processing visits each reachable cell at its shortest distance.
        while (!frontier.isEmpty()) {
            Step step = frontier.remove();
            if (step.row() == endRow && step.column() == endColumn) {
                return step.distance();
            }
            for (int[] direction : directions) {
                int row = step.row() + direction[0];
                int column = step.column() + direction[1];
                if (row >= 0 && row < grid.length && column >= 0 && column < width
                        && !seen[row][column] && grid[row][column] != '#') {
                    seen[row][column] = true;
                    frontier.add(new Step(row, column, step.distance() + 1));
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        char[][] grid = {"...".toCharArray(), "##.".toCharArray(), "...".toCharArray()};
        int steps = distance(grid, 2, 0);
        assert steps == 6;
        assert distance(grid, 1, 0) == -1;
        System.out.println(steps);
    }
}
