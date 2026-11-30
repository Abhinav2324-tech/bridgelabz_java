/*
 * Medium: Use linear search to record every zero-based position of a target
 * in an integer array that may be unsorted.
 */
package com.bridgelabz.java_searching;

import java.util.ArrayList;
import java.util.List;

public class FindAllTargetPositions {
    static List<Integer> find(int[] values, int target) {
        List<Integer> positions = new ArrayList<>();
        // Keep going after a match so duplicate occurrences are included.
        for (int index = 0; index < values.length; index++) {
            if (values[index] == target) {
                positions.add(index);
            }
        }
        return positions;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = find(new int[]{5, 7, 5, 3, 5}, 5);
        assert result.equals(List.of(0, 2, 4)) && find(new int[]{2}, 5).isEmpty();
        System.out.println(result);
    }
}
