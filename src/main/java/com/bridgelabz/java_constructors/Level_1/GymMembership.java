/*
 * Medium: Use default, parameterized and copy constructors for a member and
 * number of months. Calculate the charge at 350 per unit.
 */
package com.bridgelabz.java_constructors.Level_1;

public class GymMembership {
    private final String member;
    private final int months;

    GymMembership() {
        this("Guest", 1);
    }

    GymMembership(String member, int months) {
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
        var guest = new GymMembership();
        var original = new GymMembership("Anu", 3);
        var copy = new GymMembership(original);
        assert guest.charge() == 350 && copy.charge() == 1050;
        System.out.println(copy.member + ": " + copy.charge());
    }
}
