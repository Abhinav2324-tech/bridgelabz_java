/*
 * Shows how a method declares a possible exception and throws it when an
 * input is invalid.
 */
package com.bridgelabz.java_exceptions;
public class ThrowsThrow {

    public static double calculateInterest(double amount,
                                           double rate,
                                           int years)
            throws IllegalArgumentException {

        // Use the supplied values to calculate the interest.
        if (amount < 0 || rate < 0) {
            throw new IllegalArgumentException(
                    "Amount and rate must be positive"
            );
        }

        return (amount * rate * years) / 100;
    }

    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        try {

            double interest = calculateInterest(10000, 5, 2);

            System.out.println("Interest: " + interest);

        } catch (IllegalArgumentException e) {

            System.out.println("Invalid input: " + e.getMessage());
        }
    }
}