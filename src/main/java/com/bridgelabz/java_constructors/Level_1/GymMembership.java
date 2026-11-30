/*
 * Medium: Use default, parameterized and copy constructors for a member and
 * number of months. Calculate the charge at 350 per unit.
 */
package com.bridgelabz.java_constructors.Level_1;

public class GymMembership {
    private final String member;
    private final int months;

    GymMembership() {
        // Store the values needed by the gym membership.
        this("Guest", 1);
    }

    GymMembership(String member, int months) {
        // Store the values needed by the gym membership.
        if (months < 1) {
            throw new IllegalArgumentException("At least one unit is required");
        }
        this.member = member;
        this.months = months;
    }

    GymMembership(GymMembership original) {
        // Call the same constructor to copy both fields.
        this(original.member, original.months);
    }

    long charge() {
        return 350L * months;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var guest = new GymMembership();
        var original = new GymMembership("Anu", 3);
        var copy = new GymMembership(original);
        assert guest.charge() == 350 && copy.charge() == 1050;
        System.out.println(copy.member + ": " + copy.charge());
    }
}
