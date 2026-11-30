/*
 * Medium: Use methods to total each row of a marks matrix and identify the
 * student row with the highest total.
 */
package com.bridgelabz.java_methods.Level_3;

import java.util.Scanner;

public class MatrixRowTotals {
    static long total(int[] scores) {
        long sum = 0;
        // Visit each score in the scores.
        for (int score : scores) {
            sum += score;
        }
        return sum;
    }

    static int highestRow(int[][] marks) {
        if (marks.length == 0) {
            return -1;
        }
        int best = 0;
        long maximum = total(marks[0]);
        // Reuse the row-total method for each student.
        for (int row = 1; row < marks.length; row++) {
            long score = total(marks[row]);
            if (score > maximum) {
                maximum = score;
                best = row;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter student count and subject count, then the marks: ");
            int students = input.nextInt();
            int subjects = input.nextInt();
            if (students < 1 || subjects < 1) {
                throw new IllegalArgumentException("Counts must be positive");
            }
            int[][] marks = new int[students][subjects];
            // Visit each row in the marks.
            for (int[] row : marks) {
                // Read each input value into its corresponding array position.
                for (int subject = 0; subject < subjects; subject++) {
                    // Store the input value in the array at the current position.
                    row[subject] = input.nextInt();
                }
            }
            int best = highestRow(marks);
            System.out.println("Top student: " + (best + 1) + ", total: " + total(marks[best]));
            assert highestRow(new int[][]{{5, 4}, {8, 2}}) == 1;
        }
    }
}
