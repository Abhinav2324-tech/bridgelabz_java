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
        if (moves < 0) {
            throw new IllegalArgumentException("Moves must be nonnegative");
        }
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
        Queue<Integer> tickets = new ArrayDeque<>(List.of(10, 11, 12, 13));
        rotate(tickets, 6);
        assert List.copyOf(tickets).equals(List.of(12, 13, 10, 11));
        System.out.println(tickets);
    }
}
