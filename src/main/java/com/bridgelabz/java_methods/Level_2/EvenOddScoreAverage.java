/*
 * Medium: Read several scores and use a method to calculate separate averages
 * for even and odd values. Show when a group is empty.
 */
package com.bridgelabz.java_methods.Level_2;

import java.util.Scanner;

public class EvenOddScoreAverage {
    static double average(int[] scores, boolean even) {
        long total = 0;
        int count = 0;
        // Include only values whose parity matches the requested group.
        for (int score : scores) {
            if ((score % 2 == 0) == even) {
                total += score;
                count++;
            }
        }
        return count == 0 ? Double.NaN : total / (double) count;
    }

    static void display(String group, double average) {
        // Print the fields that describe the current object.
        if (Double.isNaN(average)) {
            System.out.println(group + ": no scores");
        } else {
            System.out.printf("%s: %.2f%n", group, average);
        }
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter score count followed by the scores: ");
            int count = input.nextInt();
            // Reject the invalid input before it reaches the calculation.
            if (count < 0) {
                throw new IllegalArgumentException("Count must be nonnegative");
            }
            int[] scores = new int[count];
            // Read each input value into its corresponding array position.
            for (int index = 0; index < count; index++) {
                // Store the input value in the array at the current position.
                scores[index] = input.nextInt();
            }
            display("Even", average(scores, true));
            display("Odd", average(scores, false));
            assert average(new int[]{4, 7, 8}, true) == 6;
        }
    }
}
