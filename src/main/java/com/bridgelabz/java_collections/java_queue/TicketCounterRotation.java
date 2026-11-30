/*
 * Medium: Rotate a ticket queue by moving the front ticket to the back a
 * given number of times.
 */
package com.bridgelabz.java_collections.java_queue;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.List;

public class TicketCounterRotation {
    static void rotate(Queue<Integer> tickets, int moves) {
        // Reject the invalid input before it reaches the calculation.
        if (moves < 0) {
            throw new IllegalArgumentException("Moves must be nonnegative");
        }
        // Handle the tickets empty-value check before processing the input.
        if (tickets.isEmpty()) {
            return;
        }
        // Every complete round would leave the queue in its original order.
        int remaining = moves % tickets.size();
        for (int move = 0; move < remaining; move++) {
            tickets.add(tickets.remove());
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Queue<Integer> tickets = new ArrayDeque<>(List.of(10, 11, 12, 13));
        rotate(tickets, 6);
        assert List.copyOf(tickets).equals(List.of(12, 13, 10, 11));
        System.out.println(tickets);
    }
}
