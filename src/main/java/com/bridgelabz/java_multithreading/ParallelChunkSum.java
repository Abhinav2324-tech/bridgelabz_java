/*
 * Medium: Use a fixed worker pool to sum independent chunks of an integer
 * array, then combine their long results without shared counters.
 */
package com.bridgelabz.java_multithreading;

import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ParallelChunkSum {
    static long sum(int[] values, int workers) throws Exception {
        if (workers < 1) {
            throw new IllegalArgumentException("Worker count must be positive");
        }
        if (values.length == 0) {
            return 0;
        }
        int tasks = Math.min(workers, values.length);
        try (var pool = Executors.newFixedThreadPool(tasks)) {
            var futures = new ArrayList<Future<Long>>();
            // Proportional boundaries cover the array once, even when sizes differ.
            for (int task = 0; task < tasks; task++) {
                int start = (int) ((long) task * values.length / tasks);
                int end = (int) ((long) (task + 1) * values.length / tasks);
                futures.add(pool.submit(() -> {
                    long partial = 0;
                    for (int index = start; index < end; index++) {
                        partial += values[index];
                    }
                    return partial;
                }));
            }
            long total = 0;
            for (var future : futures) {
                total += future.get();
            }
            return total;
        }
    }

    public static void main(String[] args) throws Exception {
        long result = sum(new int[]{Integer.MAX_VALUE, 2, -1, 4, 5}, 3);
        assert result == 2147483657L && sum(new int[0], 2) == 0;
        System.out.println(result);
    }
}
