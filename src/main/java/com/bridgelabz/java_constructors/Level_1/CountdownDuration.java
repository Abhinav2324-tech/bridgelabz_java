/*
 * Medium: Construct a nonnegative countdown by seconds or hours, minutes, and
 * seconds. Normalize to total seconds and reject invalid components.
 */
package com.bridgelabz.java_constructors.Level_1;

public class CountdownDuration {
    private final long totalSeconds;

    CountdownDuration(long seconds) {
        if (seconds < 0) {
            throw new IllegalArgumentException("Seconds must be nonnegative");
        }
        totalSeconds = seconds;
    }

    CountdownDuration(long hours, int minutes, int seconds) {
        this(convert(hours, minutes, seconds));
    }

    private static long convert(long hours, int minutes, int seconds) {
        if (hours < 0 || minutes < 0 || minutes >= 60 || seconds < 0 || seconds >= 60) {
            throw new IllegalArgumentException("Invalid clock components");
        }
        // Use exact operations so impossible totals fail during construction.
        return Math.addExact(Math.multiplyExact(hours, 3600), 60L * minutes + seconds);
    }

    public static void main(String[] args) {
        var components = new CountdownDuration(1, 2, 3);
        var scalar = new CountdownDuration(3723);
        assert components.totalSeconds == scalar.totalSeconds;
        System.out.println(components.totalSeconds);
    }
}
