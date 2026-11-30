/*
 * Tests an input number for prime, neon, spy, automorphic, and buzz
 * properties.
 */
package com.bridgelabz.java_methods.Level_3;
/*
 * This program creates a NumberChecker utility class using static methods.
 * It checks whether a number is Prime, Neon, Spy, Automorphic, or Buzz.
 * Each property is checked using a separate method.
 * Finally, it displays the result of all the checks for the entered number.
 */

import java.util.Scanner;

public class NumberChecker3 {

    public static boolean isPrime(int number) {

        // Evaluate the conditions together before returning the decision.
        if (number <= 1) {
            return false;
        }

        // Use the remainder to identify the values that satisfy the divisibility check.
        for (int i = 2; i < number; i++) {
            // Use the zero remainder to identify an exact divisor.
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static boolean isNeon(int number) {

        // Sum the digits of the square and compare that total with the input.
        int square = number * number;
        int sum = 0;

        // Process the last decimal digit, then divide by ten to move to the next one.
        while (square != 0) {
            // Take the remainder after dividing by ten to isolate the final digit.
            int digit = square % 10;
            sum = sum + digit;
            square = square / 10;
        }

        return sum == number;
    }

    public static boolean isSpy(int number) {

        // Compare the sum of the digits with their product.
        int sum = 0;
        int product = 1;
        int temp = number;

        // Process the last decimal digit, then divide by ten to move to the next one.
        while (temp != 0) {
            // Take the remainder after dividing by ten to isolate the final digit.
            int digit = temp % 10;

            sum = sum + digit;
            product = product * digit;

            temp = temp / 10;
        }

        return sum == product;
    }

    public static boolean isAutomorphic(int number) {

        // Compare the original digits with the ending digits of the square.
        int square = number * number;
        int temp = number;

        // Process the last decimal digit, then divide by ten to move to the next one.
        while (temp != 0) {

            if (temp % 10 != square % 10) {
                return false;
            }

            temp = temp / 10;
            square = square / 10;
        }

        return true;
    }

    public static boolean isBuzz(int number) {

        // Check whether the input is divisible by seven or ends in seven.
        return number % 7 == 0 || number % 10 == 7;
    }

    public static void main(String[] args) {

        // Open the console input used by this example.
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number:");
        int number = input.nextInt();

        System.out.println("Prime Number = " + isPrime(number));
        System.out.println("Neon Number = " + isNeon(number));
        System.out.println("Spy Number = " + isSpy(number));
        System.out.println("Automorphic Number = " + isAutomorphic(number));
        System.out.println("Buzz Number = " + isBuzz(number));

        input.close();
    }
}