/*
 * Medium: Chain constructors for store pickup and home delivery. Store the
 * selected address and include the correct fee in the order total.
 */
package com.bridgelabz.java_constructors.Level_2;

public class DeliveryAddressOptions {
    private final String address;
    private final long total;

    DeliveryAddressOptions(int subtotal) {
        // Store the values needed by the delivery address options.
        this(subtotal, "Pickup counter", 0);
    }

    DeliveryAddressOptions(int subtotal, String address) {
        // Store the values needed by the delivery address options.
        this(subtotal, address, 40);
    }

    private DeliveryAddressOptions(int subtotal, String address, int fee) {
        // Store the values needed by the delivery address options.
        if (subtotal < 0 || address.isBlank()) {
            throw new IllegalArgumentException("Invalid order");
        }
        // Both order types share this total calculation.
        this.address = address;
        total = (long) subtotal + fee;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var pickup = new DeliveryAddressOptions(300);
        var delivery = new DeliveryAddressOptions(300, "12 Main Road");
        assert pickup.total == 300 && delivery.total == 340;
        System.out.println(delivery.address + ": " + delivery.total);
    }
}
