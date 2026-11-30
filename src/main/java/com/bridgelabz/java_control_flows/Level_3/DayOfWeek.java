package com.bridgelabz.java_control_flows.Level_3;
/*
 * This program finds the day of the week for a given date.
 * It takes the month, day, and year as command-line arguments.
 * It uses the Gregorian calendar formula to calculate the day.
 * Finally, it displays a number from 0 to 6 representing Sunday to Saturday.
 */

public class DayOfWeek {
    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        int y0 = y - (14 - m) / 12;

        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;

        int m0 = m + 12 * ((14 - m) / 12) - 2;

        int d0 = (d + x + (31 * m0) / 12) % 7;

        System.out.println("Day of the week = " + d0);
    }
}