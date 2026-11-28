/*
 * Medium: Move stock between two bins without changing either bin on invalid
 * quantities, insufficient stock, or destination overflow.
 */
package com.bridgelabz.class_and_objects.Level_2;

public class InventoryTransfer {
    private int units;

    InventoryTransfer(int units) {
        if (units < 0) {
            throw new IllegalArgumentException("Stock must be nonnegative");
        }
        this.units = units;
    }

    boolean transferTo(InventoryTransfer destination, int amount) {
        if (amount <= 0 || destination == this) {
            throw new IllegalArgumentException("Expected a positive amount and a different bin");
        }
        if (amount > units) {
            return false;
        }
        // Compute the destination balance before mutating the source.
        int newDestination = Math.addExact(destination.units, amount);
        destination.units = newDestination;
        units -= amount;
        return true;
    }

    public static void main(String[] args) {
        var source = new InventoryTransfer(8);
        var target = new InventoryTransfer(2);
        boolean moved = source.transferTo(target, 3);
        boolean oversized = source.transferTo(target, 6);
        assert moved && !oversized && source.units == 5 && target.units == 5;
        try {
            source.transferTo(new InventoryTransfer(Integer.MAX_VALUE), 1);
            throw new AssertionError("Expected overflow");
        } catch (ArithmeticException expected) {
            assert source.units == 5;
        }
        System.out.println(target.units);
    }
}
