/*
 * Tests whether the sum of a number's proper divisors is larger than the
 * number.
 */
package com.bridgelabz.java_control_flows.Level_3;
/*
 * This program checks whether a given number is an Abundant Number.
 * It finds all the proper divisors of the entered number and calculates their sum.
 * It compares the sum of the divisors with the original number.
 * Finally, it displays whether the number is an Abundant Number or not.
 */

import java.util.Scanner;

public class AbundantNumber {
    public static void main(String[] args) {

        // Open the console input used by this example.
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number:");
        int number = input.nextInt();

        int sum = 0;

        // Use the remainder to identify the values that satisfy the divisibility check.
        for (int i = 1; i < number; i++) {

            // Use the zero remainder to identify an exact divisor.
            if (number % i == 0) {
                sum = sum + i;
            }
        }

        if (sum > number) {
            System.out.println(number + " is an Abundant Number");
        }
        else {
            System.out.println(number + " is not an Abundant Number");
        }

        input.close();
    }
}
