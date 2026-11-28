/*
 * Medium: Repeatedly add the digits of a nonnegative integer until a single
 * digit remains. Print how many rounds were needed.
 */
package com.bridgelabz.java_control_flows.Level_3;

import java.util.Scanner;

public class RepeatedDigitSum {
    static int reduce(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Number must be nonnegative");
        }
        int rounds = 0;
        // Each outer pass replaces the current number with one full digit sum.
        while (number >= 10) {
            int sum = 0;
            while (number > 0) {
                sum += number % 10;
                number /= 10;
            }
            number = sum;
            rounds++;
            System.out.println("Round " + rounds + ": " + number);
        }
        return number;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a nonnegative number: ");
            int result = reduce(input.nextInt());
            System.out.println("Final digit: " + result);
            assert reduce(7) == 7;
        }
    }
}
