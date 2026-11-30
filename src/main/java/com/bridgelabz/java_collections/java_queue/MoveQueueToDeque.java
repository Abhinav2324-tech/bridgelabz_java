/*
 * Medium: Load a queue into a deque so even-numbered tickets go to the back
 * and odd-numbered tickets go to the front.
 */
package com.bridgelabz.java_collections.java_queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

public class MoveQueueToDeque {
    static Deque<Integer> arrange(Queue<Integer> source) {
        Deque<Integer> result = new ArrayDeque<>();
        // Choose a deque end according to the ticket's parity.
        while (!source.isEmpty()) {
            int ticket = source.remove();
            // Handle the even case when division by two leaves no remainder.
            if (ticket % 2 == 0) {
                result.addLast(ticket);
            } else {
                result.addFirst(ticket);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Queue<Integer> source = new ArrayDeque<>(List.of(1, 4, 5, 2, 3));
        var result = arrange(source);
        assert List.copyOf(result).equals(List.of(3, 5, 1, 4, 2));
        System.out.println(result);
    }
}
