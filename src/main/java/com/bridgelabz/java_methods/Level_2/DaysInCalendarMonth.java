/*
 * Medium: Use a leap-year method and a month-length method to display the
 * number of days in a selected month and year.
 */
package com.bridgelabz.java_methods.Level_2;

import java.util.Scanner;

public class DaysInCalendarMonth {
    static boolean leapYear(int year) {
        return year % 400 == 0 || year % 4 == 0 && year % 100 != 0;
    }

    static int daysInMonth(int month, int year) {
        if (year < 1) {
            throw new IllegalArgumentException("Year must be positive");
        }
        // February is the only month that depends on the leap-year method.
        return switch (month) {
            case 2 -> leapYear(year) ? 29 : 28;
            case 4, 6, 9, 11 -> 30;
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            default -> throw new IllegalArgumentException("Month must be 1 through 12");
        };
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter month number and year: ");
            System.out.println("Days: " + daysInMonth(input.nextInt(), input.nextInt()));
            assert daysInMonth(2, 2000) == 29 && daysInMonth(2, 1900) == 28;
        }
    }
}
