/*
 * Medium: Compare a list of guesses with a secret value. Print too low or too
 * high for each attempt and report when it is found.
 */
package com.bridgelabz.java_control_flows.Level_3;

import java.util.Scanner;

public class NumberGuessFeedback {
    static int guess(int secret, int[] attempts) {
        // Stop giving hints as soon as the exact number is guessed.
        for (int index = 0; index < attempts.length; index++) {
            if (attempts[index] == secret) {
                return index + 1;
            }
            System.out.println(attempts[index] < secret ? "Too low" : "Too high");
        }
        return -1;
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the secret value and number of attempts: ");
            int secret = input.nextInt();
            int count = input.nextInt();
            // Reject the invalid input before it reaches the calculation.
            if (count < 0) {
                throw new IllegalArgumentException("Attempt count must be nonnegative");
            }
            int[] attempts = new int[count];
            // Read each input value into its corresponding array position.
            for (int index = 0; index < count; index++) {
                // Store the input value in the array at the current position.
                attempts[index] = input.nextInt();
            }
            int result = guess(secret, attempts);
            System.out.println(result < 0 ? "No correct guess" : "Found on attempt " + result);
            assert guess(7, new int[]{7}) == 1;
        }
    }
}
