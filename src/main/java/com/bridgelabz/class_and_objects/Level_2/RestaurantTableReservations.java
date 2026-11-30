/*
 * Medium: Use table objects to book a party at the smallest free table that
 * fits. Release a booked table and make it available again.
 */
package com.bridgelabz.class_and_objects.Level_2;

public class RestaurantTableReservations {
    static class Table {
        final int number;
        final int seats;
        boolean reserved;

        Table(int number, int seats) {
            // Store the values needed by the table.
            this.number = number;
            this.seats = seats;
        }

        void release() {
            reserved = false;
        }
    }

    static Table reserve(Table[] tables, int partySize) {
        // Reject the invalid input before it reaches the calculation.
        if (partySize <= 0) {
            throw new IllegalArgumentException("Party size must be positive");
        }
        Table best = null;
        // Of the free tables with enough seats, keep the smallest one.
        for (Table table : tables) {
            if (!table.reserved && table.seats >= partySize && (best == null || table.seats < best.seats)) {
                best = table;
            }
        }
        if (best != null) {
            best.reserved = true;
        }
        return best;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Table[] tables = {new Table(1, 6), new Table(2, 2), new Table(3, 4)};
        Table first = reserve(tables, 3);
        Table second = reserve(tables, 4);
        assert first.number == 3 && second.number == 1 && reserve(tables, 5) == null;
        first.release();
        Table reused = reserve(tables, 4);
        assert reused == first;
        System.out.println("Reserved table: " + reused.number);
    }
}
