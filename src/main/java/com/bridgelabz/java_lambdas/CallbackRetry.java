/*
 * Medium: Run an operation lambda until it succeeds or exhausts a positive
 * attempt budget. Retry only exceptions approved by a predicate.
 */
package com.bridgelabz.java_lambdas;

import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;

public class CallbackRetry {
    static <T> T execute(Callable<T> action, Predicate<Exception> retryable, int limit) throws Exception {
        if (limit < 1) {
            throw new IllegalArgumentException("Attempts must be positive");
        }
        for (int remaining = limit; ; remaining--) {
            try {
                return action.call();
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
                throw interrupted;
            } catch (Exception failure) {
                // Keep the original error when the caller disallows retry or no attempts remain.
                if (remaining == 1 || !retryable.test(failure)) {
                    throw failure;
                }
            }
        }
    }

    public static void main(String[] args) throws Exception {
        var attempts = new AtomicInteger();
        String result = execute(() -> {
            if (attempts.incrementAndGet() < 3) {
                throw new IOException("temporary failure");
            }
            return "ready";
        }, failure -> failure instanceof IOException, 3);
        assert result.equals("ready") && attempts.get() == 3;
        System.out.println(result);
    }
}
