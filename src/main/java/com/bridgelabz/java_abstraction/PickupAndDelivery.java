/*
 * Medium: Implement a Fulfillment interface for pickup and home delivery.
 * Given an order amount, calculate the total using the selected option.
 */
package com.bridgelabz.java_abstraction;

public class PickupAndDelivery {
    interface Fulfillment {
        int fee();
    }

    static class Pickup implements Fulfillment {
        public int fee() {
            return 0;
        }
    }

    static class HomeDelivery implements Fulfillment {
        private final int kilometers;

        HomeDelivery(int kilometers) {
            // Store the values needed by the home delivery.
            if (kilometers < 0 || kilometers > 100) {
                throw new IllegalArgumentException("Distance must be between 0 and 100 km");
            }
            this.kilometers = kilometers;
        }

        public int fee() {
            return 25 + 5 * kilometers;
        }
    }

    static long total(int order, Fulfillment option) {
        // The billing method only needs the common interface.
        return (long) order + option.fee();
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        long collected = total(300, new Pickup());
        long delivered = total(300, new HomeDelivery(5));
        assert collected == 300 && delivered == 350;
        System.out.println("Pickup: " + collected + ", delivery: " + delivered);
    }
}
