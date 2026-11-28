/*
 * Medium: Model warehouse stock reservations and use boundary scenarios to
 * verify failed reservations leave inventory intact.
 */
package com.bridgelabz.java_tdd;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StockReservationTest {
    static final class Stock {
        private int available;

        Stock(int available) {
            if (available < 0) {
                throw new IllegalArgumentException("Stock cannot be negative");
            }
            this.available = available;
        }

        boolean reserve(int quantity) {
            if (quantity < 1) {
                throw new IllegalArgumentException("Quantity must be positive");
            }
            // A failed reservation never enters the mutation path.
            if (quantity > available) {
                return false;
            }
            available -= quantity;
            return true;
        }
    }

    @Test
    void supportsExactReservationAndRejectsOversell() {
        var stock = new Stock(5);
        Assertions.assertFalse(stock.reserve(6));
        Assertions.assertTrue(stock.reserve(5));
        Assertions.assertFalse(stock.reserve(1));
        Assertions.assertEquals(0, stock.available);
    }

    @Test
    void rejectsNonpositiveRequestsWithoutMutation() {
        var stock = new Stock(2);
        Assertions.assertThrows(IllegalArgumentException.class, () -> stock.reserve(0));
        Assertions.assertEquals(2, stock.available);
    }
}
