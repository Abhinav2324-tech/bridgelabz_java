/*
 * Medium: Run computations concurrently and return results in input order,
 * even when tasks finish in a different order.
 */
package com.bridgelabz.java_multithreading;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

public class OrderedParallelResults {
    static <T> List<T> run(List<? extends Callable<T>> tasks, int workers) throws Exception {
        if (workers < 1) {
            throw new IllegalArgumentException("Worker count must be positive");
        }
        try (var pool = Executors.newFixedThreadPool(workers)) {
            var result = new ArrayList<T>();
            // invokeAll supplies futures in submission order, independent of completion order.
            for (var future : pool.invokeAll(tasks)) {
                result.add(future.get());
            }
            return result;
        }
    }

    public static void main(String[] args) throws Exception {
        List<Callable<String>> tasks = List.of(() -> "first", () -> "second", () -> "third");
        var result = run(tasks, 2);
        assert result.equals(List.of("first", "second", "third"));
        System.out.println(result);
    }
}
