/*
 * Medium: Price adult and child tickets with overloaded constructors. Default
 * the child count to zero and store the total group charge.
 */
package com.bridgelabz.java_constructors.Level_2;

public class FamilyTicketOptions {
    private final long total;

    FamilyTicketOptions(int adults) {
        // Store the values needed by the family ticket options.
        this(adults, 0);
    }

    FamilyTicketOptions(int adults, int children) {
        // Store the values needed by the family ticket options.
        if (adults < 0 || children < 0 || adults == 0 && children == 0) {
            throw new IllegalArgumentException("Enter a nonempty group");
        }
        // The group charge includes both ticket types at their own rates.
        total = adults * 150L + children * 90L;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var single = new FamilyTicketOptions(1);
        var family = new FamilyTicketOptions(2, 3);
        assert single.total == 150 && family.total == 570;
        System.out.println("Group charge: " + family.total);
    }
}
