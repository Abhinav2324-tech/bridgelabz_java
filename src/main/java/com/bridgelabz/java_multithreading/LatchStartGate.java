/*
 * Medium: Open a common start gate only after worker tasks report readiness.
 * Use bounded waits and preserve interruption when waiting.
 */
package com.bridgelabz.java_multithreading;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class LatchStartGate {
    static List<Integer> run(int workers) throws Exception {
        if (workers < 1) {
            throw new IllegalArgumentException("Worker count must be positive");
        }
        var ready = new CountDownLatch(workers);
        var gate = new CountDownLatch(1);
        var futures = new ArrayList<Future<Integer>>();
        try (var pool = Executors.newFixedThreadPool(workers)) {
            try {
                for (int index = 0; index < workers; index++) {
                    int id = index;
                    futures.add(pool.submit(() -> {
                        ready.countDown();
                        if (!gate.await(10, TimeUnit.SECONDS)) {
                            throw new TimeoutException("Start gate did not open");
                        }
                        return id;
                    }));
                }
                if (!ready.await(10, TimeUnit.SECONDS)) {
                    throw new TimeoutException("Workers did not become ready");
                }
            } finally {
                // Open the gate on failure too, so pool shutdown cannot strand workers.
                gate.countDown();
            }
            var result = new ArrayList<Integer>();
            for (var future : futures) {
                result.add(future.get(10, TimeUnit.SECONDS));
            }
            return result;
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
            throw interrupted;
        }
    }

    public static void main(String[] args) throws Exception {
        var result = run(3);
        assert result.equals(List.of(0, 1, 2));
        System.out.println(result);
    }
}
