/*
 * Medium: Track the highest observed nonnegative measurement across threads
 * with a compare-and-set loop. Lower observations never reduce it.
 */
package com.bridgelabz.java_multithreading;

import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class AtomicHighWaterMark {
    private final AtomicInteger high = new AtomicInteger();

    void observe(int measurement) {
        if (measurement < 0) {
            throw new IllegalArgumentException("Measurement must be nonnegative");
        }
        int current = high.get();
        while (measurement > current) {
            // If a competing update won, reread the value before deciding to retry.
            if (high.compareAndSet(current, measurement)) {
                return;
            }
            current = high.get();
        }
    }

    int high() {
        return high.get();
    }

    public static void main(String[] args) throws Exception {
        var mark = new AtomicHighWaterMark();
        try (var pool = Executors.newFixedThreadPool(2)) {
            var first = pool.submit(() -> mark.observe(17));
            var second = pool.submit(() -> mark.observe(22));
            first.get();
            second.get();
        }
        mark.observe(9);
        assert mark.high() == 22;
        System.out.println(mark.high());
    }
}
