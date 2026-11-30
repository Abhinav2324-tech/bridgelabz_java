/*
 * Medium: Use a Strategy interface to switch between standard and express
 * shipping rates. Calculate both quotes for the same order amount.
 */
package com.bridgelabz.java_designpatterns;

public class DeliveryFeeStrategy {
    interface DeliveryFee {
        int fee(int subtotal);
    }

    static class Standard implements DeliveryFee {
        public int fee(int subtotal) {
            return subtotal >= 500 ? 0 : 40;
        }
    }

    static class Express implements DeliveryFee {
        public int fee(int subtotal) {
            return 75;
        }
    }

    static long quote(int subtotal, DeliveryFee method) {
        // Reject the invalid input before it reaches the calculation.
        if (subtotal < 0) {
            throw new IllegalArgumentException("Invalid subtotal");
        }
        // The same checkout uses the fee rule supplied for this order.
        return (long) subtotal + method.fee(subtotal);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        long standard = quote(600, new Standard());
        long express = quote(600, new Express());
        assert standard == 600 && express == 675;
        System.out.println("Standard: " + standard + ", express: " + express);
    }
}
