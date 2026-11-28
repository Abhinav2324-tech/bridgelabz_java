/*
 * Medium: Calculate how many minutes a booking and a closure overlap within
 * one day, using a helper that converts valid clock components.
 */
package com.bridgelabz.java_methods.Level_2;

public class BreakTimeOverlap {
    static int minutes(int hour, int minute) {
        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
            throw new IllegalArgumentException("Invalid clock time");
        }
        return hour * 60 + minute;
    }

    static int overlap(int firstStart, int firstEnd, int secondStart, int secondEnd) {
        if (!valid(firstStart, firstEnd) || !valid(secondStart, secondEnd)) {
            throw new IllegalArgumentException("Expected ordered times within a day");
        }
        // A shared boundary contributes no minutes.
        return Math.max(0, Math.min(firstEnd, secondEnd) - Math.max(firstStart, secondStart));
    }

    private static boolean valid(int start, int end) {
        return start >= 0 && start <= end && end <= 1440;
    }

    public static void main(String[] args) {
        int result = overlap(minutes(11, 30), minutes(13, 0), minutes(12, 0), minutes(12, 45));
        assert result == 45 && overlap(0, 10, 10, 20) == 0;
        System.out.println(result);
    }
}
