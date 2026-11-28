/*
 * Medium: Schedule positive-duration jobs in FIFO order with a fixed time
 * quantum and report their completion order.
 */
package com.bridgelabz.java_collections.java_queue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class RoundRobinJobs {
    record Job(String name, int remaining) {
        Job {
            if (remaining <= 0) {
                throw new IllegalArgumentException("Duration must be positive");
            }
        }
    }

    static List<String> finishOrder(List<Job> jobs, int quantum) {
        if (quantum <= 0) {
            throw new IllegalArgumentException("Quantum must be positive");
        }
        Queue<Job> ready = new ArrayDeque<>(jobs);
        List<String> completed = new ArrayList<>();
        // Put unfinished jobs at the back so every job receives a turn.
        while (!ready.isEmpty()) {
            Job job = ready.remove();
            if (job.remaining() <= quantum) {
                completed.add(job.name());
            } else {
                ready.add(new Job(job.name(), job.remaining() - quantum));
            }
        }
        return completed;
    }

    public static void main(String[] args) {
        var result = finishOrder(List.of(new Job("A", 5), new Job("B", 2), new Job("C", 3)), 2);
        assert result.equals(List.of("B", "C", "A"));
        System.out.println(result);
    }
}
