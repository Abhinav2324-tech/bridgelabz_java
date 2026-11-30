/*
 * Medium: Use an abstract Parcel class and two subclasses with different
 * charges. Print both charges for the same number of kilograms.
 */
package com.bridgelabz.java_abstraction;

public class CourierChargeOptions {
    abstract static class Parcel {
        abstract long cost(int kilograms);
    }

    static class LocalParcel extends Parcel {
        @Override
        long cost(int kilograms) {
            return 25 + 20L * kilograms;
        }
    }

    static class ExpressParcel extends Parcel {
        @Override
        long cost(int kilograms) {
            return 80 + 35L * kilograms;
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Parcel[] options = {new LocalParcel(), new ExpressParcel()};
        int kilograms = 4;
        // Call the same cost method for both types through the abstract class.
        for (Parcel option : options) {
            System.out.println(option.getClass().getSimpleName() + ": " + option.cost(kilograms));
        }
        assert options[0].cost(kilograms) == 105 && options[1].cost(kilograms) == 220;
    }
}
