/*
 * Medium: Store each customer's old and new meter readings. Bill the first
 * 100 units at 4 per unit and the rest at 6, then compare bills.
 */
package com.bridgelabz.class_and_objects.Level_1;

public class ElectricityBillComparison {
    private final String customer;
    private final int units;

    ElectricityBillComparison(String customer, int previous, int current) {
        // Store the values needed by the electricity bill comparison.
        if (previous < 0 || current < previous) {
            throw new IllegalArgumentException("Invalid meter readings");
        }
        this.customer = customer;
        units = current - previous;
    }

    long amount() {
        // Split usage into the lower tier and any remaining units.
        int lower = Math.min(units, 100);
        return lower * 4L + (units - lower) * 6L;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        ElectricityBillComparison[] bills = {new ElectricityBillComparison("Anu", 110, 190),
                new ElectricityBillComparison("Ravi", 70, 190)};
        var highest = bills[0];
        // Visit each bill in the bills.
        for (var bill : bills) {
            System.out.println(bill.customer + ": " + bill.amount());
            if (bill.amount() > highest.amount()) {
                highest = bill;
            }
        }
        assert highest.amount() == 520;
        System.out.println("Highest bill: " + highest.customer);
    }
}
