/*
 * Medium: Use overloaded constructors for one-day or multi-day workshops.
 * Calculate the fee and count each valid booking once.
 */
package com.bridgelabz.java_constructors.Level_2;

public class WorkshopEnrollmentCount {
    private static int bookingCount;
    private final String attendee;
    private final int days;

    WorkshopEnrollmentCount(String attendee) {
        // Store the values needed by the workshop enrollment count.
        this(attendee, 1);
    }

    WorkshopEnrollmentCount(String attendee, int days) {
        // Store the values needed by the workshop enrollment count.
        if (attendee.isBlank() || days < 1) {
            throw new IllegalArgumentException("Invalid booking");
        }
        this.attendee = attendee;
        this.days = days;
        // Count in the shared constructor to count every booking once.
        bookingCount++;
    }

    long fee() {
        return 200L * days;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var first = new WorkshopEnrollmentCount("Anu");
        var second = new WorkshopEnrollmentCount("Mira", 3);
        assert bookingCount == 2 && first.fee() == 200 && second.fee() == 600;
        System.out.println(second.attendee + ": " + second.fee() + ", bookings: " + bookingCount);
    }
}
