/*
 * Medium: Combine customer queues from two counters by serving one from each
 * in turn. Finish the queue that still has customers.
 */
package com.bridgelabz.java_collections.java_queue;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.List;

public class AlternateCounterQueues {
    static Queue<String> combine(Queue<String> first, Queue<String> second) {
        Queue<String> result = new ArrayDeque<>();
        // Continue alternating as long as either counter has a customer.
        while (!first.isEmpty() || !second.isEmpty()) {
            if (!first.isEmpty()) {
                result.add(first.remove());
            }
            if (!second.isEmpty()) {
                result.add(second.remove());
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Queue<String> first = new ArrayDeque<>(List.of("A1", "A2", "A3"));
        Queue<String> second = new ArrayDeque<>(List.of("B1", "B2"));
        var result = combine(first, second);
        assert List.copyOf(result).equals(List.of("A1", "B1", "A2", "B2", "A3"));
        System.out.println(result);
    }
}
