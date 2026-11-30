/*
 * Medium: Use one method to compute rounded travel minutes from distance and
 * speed and another to display the result as hours and minutes.
 */
package com.bridgelabz.java_methods.Level_1;

import java.util.Scanner;

public class TravelTimeMethods {
    static long minutes(double kilometers, double speed) {
        // Reject non-finite input before applying the calculation.
        if (!Double.isFinite(kilometers) || !Double.isFinite(speed) || kilometers < 0 || speed <= 0) {
            throw new IllegalArgumentException("Enter a nonnegative distance and positive speed");
        }
        return Math.round(kilometers / speed * 60);
    }

    static String displayTime(long minutes) {
        // Integer division leaves whole hours, and the remainder gives leftover minutes.
        return minutes / 60 + " hour(s) and " + minutes % 60 + " minute(s)";
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter distance in km and speed in km/h: ");
            long duration = minutes(input.nextDouble(), input.nextDouble());
            System.out.println(displayTime(duration));
            assert minutes(90, 60) == 90;
        }
    }
}
