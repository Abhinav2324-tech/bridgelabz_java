/*
 * Medium: Use a method to add a fixed monthly deposit and report how many
 * deposits are needed to reach a savings goal.
 */
package com.bridgelabz.java_methods.Level_3;

import java.util.Scanner;

public class SavingsGoalMonths {
    static long months(int opening, int deposit, int goal) {
        if (opening < 0 || deposit <= 0 || goal < 0) {
            throw new IllegalArgumentException("Invalid savings figures");
        }
        if (opening >= goal) {
            return 0;
        }
        // A partial final deposit still requires one full month.
        long needed = (long) goal - opening;
        return (needed + deposit - 1) / deposit;
    }

    static long finalBalance(int opening, int deposit, int goal) {
        return opening + months(opening, deposit, goal) * deposit;
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter opening balance, monthly deposit and goal: ");
            int opening = input.nextInt();
            int deposit = input.nextInt();
            int goal = input.nextInt();
            System.out.println(months(opening, deposit, goal) + " months, balance " + finalBalance(opening, deposit, goal));
            assert months(100, 30, 180) == 3 && finalBalance(100, 30, 180) == 190;
        }
    }
}
