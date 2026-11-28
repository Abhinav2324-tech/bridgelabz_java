/*
 * Medium: Merge two queues of tickets ordered by time, keeping each queue
 * stable and preferring the left queue on equal timestamps.
 */
package com.bridgelabz.java_collections.java_queue;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

public class MergeTicketQueues {
    record Ticket(String id, long time) {}

    static Queue<Ticket> merge(Queue<Ticket> first, Queue<Ticket> second) {
        Queue<Ticket> left = new ArrayDeque<>(first);
        Queue<Ticket> right = new ArrayDeque<>(second);
        Queue<Ticket> result = new ArrayDeque<>();
        // Compare only the heads, since each input queue is already sorted.
        while (!left.isEmpty() && !right.isEmpty()) {
            Queue<Ticket> earlier = left.element().time() <= right.element().time() ? left : right;
            result.add(earlier.remove());
        }
        result.addAll(left);
        result.addAll(right);
        return result;
    }

    public static void main(String[] args) {
        var left = new ArrayDeque<>(List.of(new Ticket("A", 1), new Ticket("B", 3)));
        var right = new ArrayDeque<>(List.of(new Ticket("C", 1), new Ticket("D", 5)));
        var result = merge(left, right).stream().map(Ticket::id).toList();
        assert result.equals(List.of("A", "C", "B", "D")) && left.size() == 2;
        System.out.println(result);
    }
}
