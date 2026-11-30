/*
 * Medium: Process counter tickets in arrival order. Keep a map of the number
 * of tickets each counter served.
 */
package com.bridgelabz.java_stack_queue_hashmap;

import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class QueueTicketTotals {
    static Map<String, Integer> process(Queue<String> tickets) {
        // Look up the or default used by this operation.
        Map<String, Integer> totals = new LinkedHashMap<>();
        // Each queue removal handles the oldest unprocessed ticket.
        while (!tickets.isEmpty()) {
            String counter = tickets.remove();
            totals.put(counter, totals.getOrDefault(counter, 0) + 1);
        }
        return totals;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Queue<String> tickets = new ArrayDeque<>(List.of("A", "B", "A", "C", "B"));
        var result = process(tickets);
        assert result.equals(Map.of("A", 2, "B", 2, "C", 1)) && tickets.isEmpty();
        System.out.println(result);
    }
}
