/*
 * Use a custom functional interface to retry a checked I/O operation
 * a bounded number of times and propagate its final failure.
 */
package com.bridgelabz.java_functional_interface;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

public class RetryCheckedOperation {
    @FunctionalInterface
    interface IoOperation<T> {
        T execute() throws IOException;
    }

    static <T> T retry(int attempts, IoOperation<T> operation) throws IOException {
        if (attempts < 1) {
            throw new IllegalArgumentException("Expected a positive attempt count");
        }

        // The declared IOException lets lambdas use checked I/O calls directly.
        for (int attempt = 1; attempt < attempts; attempt++) {
            try {
                return operation.execute();
            } catch (IOException exception) {
                // Reserve the final attempt so its exception can propagate to the caller.
            }
        }
        return operation.execute();
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        var calls = new AtomicInteger();
        var result = retry(3, () -> {
            if (calls.incrementAndGet() < 3) {
                throw new IOException("Temporarily unavailable");
            }
            return "ready";
        });
        assert result.equals("ready") && calls.get() == 3;
        try {
            retry(1, () -> { throw new IOException("Still unavailable"); });
            throw new AssertionError("Expected the final IOException");
        } catch (IOException exception) {
            // Handle file or stream errors raised by the preceding operation.
            assert exception.getMessage().equals("Still unavailable");
        }
        System.out.println(result);
    }
}
