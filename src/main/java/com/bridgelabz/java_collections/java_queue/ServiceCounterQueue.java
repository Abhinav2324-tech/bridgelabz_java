/*
 * Medium: Serve up to a specified number of people at a counter. Keep
 * unserved people in the queue in their original order.
 */
package com.bridgelabz.java_collections.java_queue;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.List;

public class ServiceCounterQueue {
    static Queue<String> serve(Queue<String> waiting, int limit) {
        // Reject the invalid input before it reaches the calculation.
        if (limit < 0) {
            throw new IllegalArgumentException("Limit must be nonnegative");
        }
        Queue<String> served = new ArrayDeque<>();
        // Remove people from the front until the counter reaches its limit.
        while (served.size() < limit && !waiting.isEmpty()) {
            served.add(waiting.remove());
        }
        return served;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Queue<String> waiting = new ArrayDeque<>(List.of("Anu", "Ravi", "Mira"));
        Queue<String> served = serve(waiting, 2);
        assert List.copyOf(served).equals(List.of("Anu", "Ravi")) && waiting.element().equals("Mira");
        System.out.println("Served: " + served + ", waiting: " + waiting);
    }
}
