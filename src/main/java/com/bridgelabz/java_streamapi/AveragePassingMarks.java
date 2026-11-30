/*
 * Medium: Calculate the average of marks that meet a passing threshold with a
 * stream. Return zero if none pass.
 */
package com.bridgelabz.java_streamapi;

import java.util.List;

public class AveragePassingMarks {
    static double average(List<Integer> marks, int passingMark) {
        // Map to an integer stream after removing the failing marks.
        return marks.stream().filter(mark -> mark >= passingMark)
                .mapToInt(Integer::intValue).average().orElse(0);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        double result = average(List.of(40, 50, 70, 90), 50);
        assert result == 70 && average(List.of(40), 50) == 0;
        System.out.println("Average passing mark: " + result);
    }
}
