/*
 * Medium: Model a stopwatch that accumulates only running time across start,
 * stop, and restart. Read the clock through a supplier so the behavior can be
 * tested deterministically.
 */
package com.bridgelabz.class_and_objects.Level_1;

import java.util.function.LongSupplier;

public class DigitalStopwatch {
    private final LongSupplier clock;
    private boolean running;
    private long startedAt;
    private long accumulated;

    DigitalStopwatch(LongSupplier clock) {
        this.clock = clock;
    }

    void start() {
        if (!running) {
            startedAt = clock.getAsLong();
            running = true;
        }
    }

    void stop() {
        if (running) {
            // Snapshot the running total before marking the watch stopped.
            accumulated = elapsed();
            running = false;
        }
    }

    long elapsed() {
        return running ? Math.addExact(accumulated, clock.getAsLong() - startedAt) : accumulated;
    }

    public static void main(String[] args) {
        var time = new java.util.concurrent.atomic.AtomicLong(10);
        var watch = new DigitalStopwatch(time::get);
        watch.start();
        time.set(15);
        watch.stop();
        time.set(50);
        assert watch.elapsed() == 5;
        watch.start();
        time.set(54);
        assert watch.elapsed() == 9;
        System.out.println(watch.elapsed());
    }
}
