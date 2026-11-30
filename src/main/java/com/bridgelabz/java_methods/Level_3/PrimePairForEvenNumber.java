/*
 * Medium: Use a primality method to find the first pair of prime numbers
 * whose sum is a supplied even number, if a pair exists.
 */
package com.bridgelabz.java_methods.Level_3;

import java.util.Scanner;

public class PrimePairForEvenNumber {
    static boolean prime(int value) {
        if (value < 2) {
            return false;
        }
        // Use the remainder to identify the values that satisfy the divisibility check.
        for (int divisor = 2; divisor <= value / divisor; divisor++) {
            // Use the zero remainder to identify an exact divisor.
            if (value % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    static int firstPrime(int number) {
        if (number < 4 || number % 2 != 0) {
            throw new IllegalArgumentException("Enter an even number of at least four");
        }
        // Searching to the halfway point avoids considering either pair twice.
        for (int first = 2; first <= number / 2; first++) {
            if (prime(first) && prime(number - first)) {
                return first;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter an even number: ");
            int number = input.nextInt();
            int first = firstPrime(number);
            System.out.println(first < 0 ? "No pair found" : first + " + " + (number - first));
            assert firstPrime(10) == 3 && firstPrime(4) == 2;
        }
    }
}
