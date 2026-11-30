/*
 * Model a shipping fee as a custom functional interface and compose an
 * existing fee rule with a second rule that waives the fee for large orders.
 */
package com.bridgelabz.java_functional_interface;

import java.util.Objects;

public class RegisterShippingPolicy {
    @FunctionalInterface
    interface ShippingPolicy {
        long fee(long subtotalCents, int itemCount);

        default ShippingPolicy freeFrom(long thresholdCents) {
            // A default method can return a new strategy while retaining the single abstract method.
            return (subtotal, items) -> subtotal >= thresholdCents ? 0 : fee(subtotal, items);
        }
    }

    static long quote(ShippingPolicy policy, long subtotalCents, int itemCount) {
        if (subtotalCents < 0 || itemCount < 1) {
            throw new IllegalArgumentException("Expected a nonnegative subtotal and at least one item");
        }
        return Objects.requireNonNull(policy).fee(subtotalCents, itemCount);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        ShippingPolicy byItem = (subtotal, items) -> 199L + 35L * items;
        var policy = byItem.freeFrom(5000);
        var result = quote(policy, 4500, 3);
        assert result == 304;
        assert quote(policy, 5000, 3) == 0;
        System.out.println(result);
    }
}
