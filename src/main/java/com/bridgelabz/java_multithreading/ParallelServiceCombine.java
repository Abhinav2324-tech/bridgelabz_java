/*
 * Medium: Start two independent suppliers asynchronously and combine their
 * results into one report. Propagate supplier failures to the caller.
 */
package com.bridgelabz.java_multithreading;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.function.Supplier;

public class ParallelServiceCombine {
    record Report(String status, int count) {}

    static CompletableFuture<Report> report(Supplier<String> status, Supplier<Integer> count, Executor executor) {
        var first = CompletableFuture.supplyAsync(status, executor);
        var second = CompletableFuture.supplyAsync(count, executor);
        // Combine only after both independent results become available.
        return first.thenCombine(second, Report::new);
    }

    public static void main(String[] args) {
        try (var pool = Executors.newFixedThreadPool(2)) {
            Report result = report(() -> "ready", () -> 12, pool).join();
            assert result.equals(new Report("ready", 12));
            var failure = report(() -> { throw new IllegalStateException("unavailable"); }, () -> 0, pool);
            try {
                failure.join();
                throw new AssertionError("Expected supplier failure");
            } catch (java.util.concurrent.CompletionException expected) {
                assert expected.getCause() instanceof IllegalStateException;
            }
            System.out.println(result);
        }
    }
}
