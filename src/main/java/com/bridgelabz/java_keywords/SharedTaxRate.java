/*
 * Medium: Use a static tax rate for invoice objects and final invoice
 * numbers. Change the rate and display the resulting totals for two invoices.
 */
package com.bridgelabz.java_keywords;

public class SharedTaxRate {
    private static int taxPercent = 5;
    private final int number;
    private final int amount;

    SharedTaxRate(int number, int amount) {
        // Store the values needed by the shared tax rate.
        this.number = number;
        this.amount = amount;
    }

    static void setTax(int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Invalid tax rate");
        }
        taxPercent = percent;
    }

    double total() {
        // Each calculation uses today's class-wide rate.
        return amount * (1 + taxPercent / 100.0);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var first = new SharedTaxRate(1, 200);
        var second = new SharedTaxRate(2, 300);
        setTax(10);
        assert Math.abs(first.total() - 220) < 0.01 && Math.abs(second.total() - 330) < 0.01;
        System.out.printf("Invoice %d: %.2f%n", first.number, first.total());
    }
}
