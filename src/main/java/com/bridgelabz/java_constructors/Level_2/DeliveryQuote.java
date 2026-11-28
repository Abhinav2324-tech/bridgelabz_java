/*
 * Medium: Use chained constructors to build a delivery quote with optional
 * insurance. Calculate and store the full quote only after validating every
 * component.
 */
package com.bridgelabz.java_constructors.Level_2;

public class DeliveryQuote {
    private final long quotedCents;

    DeliveryQuote(int distanceKm, int weightGrams) {
        this(distanceKm, weightGrams, 0);
    }

    DeliveryQuote(int distanceKm, int weightGrams, int insuredValueCents) {
        if (distanceKm < 0 || weightGrams < 1 || insuredValueCents < 0) {
            throw new IllegalArgumentException("Invalid quote inputs");
        }
        // Round up both the kilogram charge and one-percent insurance charge.
        long kilograms = (weightGrams + 999L) / 1000;
        long insurance = (insuredValueCents + 99L) / 100;
        quotedCents = 250 + 20L * distanceKm + 60 * kilograms + insurance;
    }

    public static void main(String[] args) {
        var standard = new DeliveryQuote(5, 1001);
        var insured = new DeliveryQuote(5, 1001, 501);
        assert standard.quotedCents == 470 && insured.quotedCents == 476;
        System.out.println(insured.quotedCents);
    }
}
