/*
 * Medium: Limit simultaneous calls to a service with a semaphore and return a
 * permit even when the operation throws.
 */
package com.bridgelabz.java_multithreading;

import java.util.concurrent.Callable;
import java.util.concurrent.Semaphore;

public class SemaphoreServiceSlots {
    private final Semaphore permits;

    SemaphoreServiceSlots(int slots) {
        if (slots < 1) {
            throw new IllegalArgumentException("Slots must be positive");
        }
        permits = new Semaphore(slots, true);
    }

    <T> T call(Callable<T> operation) throws Exception {
        permits.acquire();
        try {
            return operation.call();
        } finally {
            // Release only after a successful acquire, regardless of the operation's result.
            permits.release();
        }
    }

    public static void main(String[] args) throws Exception {
        var service = new SemaphoreServiceSlots(1);
        try {
            service.call(() -> { throw new IllegalStateException("service failed"); });
            throw new AssertionError("Expected operation failure");
        } catch (IllegalStateException expected) {
            assert service.permits.availablePermits() == 1;
        }
        String result = service.call(() -> "available");
        assert result.equals("available");
        System.out.println(result);
    }
}
