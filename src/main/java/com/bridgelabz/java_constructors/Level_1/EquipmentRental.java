/*
 * Medium: Use default, parameterized and copy constructors for a renter and
 * number of days. Calculate the charge at 120 per unit.
 */
package com.bridgelabz.java_constructors.Level_1;

public class EquipmentRental {
    private final String renter;
    private final int days;

    EquipmentRental() {
        // Store the values needed by the equipment rental.
        this("Guest", 1);
    }

    EquipmentRental(String renter, int days) {
        // Store the values needed by the equipment rental.
        if (days < 1) {
            throw new IllegalArgumentException("At least one unit is required");
        }
        this.renter = renter;
        this.days = days;
    }

    EquipmentRental(EquipmentRental original) {
        // Call the same constructor to copy both fields.
        this(original.renter, original.days);
    }

    long charge() {
        return 120L * days;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var guest = new EquipmentRental();
        var original = new EquipmentRental("Neha", 2);
        var copy = new EquipmentRental(original);
        assert guest.charge() == 120 && copy.charge() == 240;
        System.out.println(copy.renter + ": " + copy.charge());
    }
}
