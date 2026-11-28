/*
 * Medium: Wrap a pure function in a single-threaded memoizing lambda. Reuse
 * computed results even when a result is null.
 */
package com.bridgelabz.java_lambdas;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

public class MemoizedFunction {
    static <T, R> Function<T, R> memoize(Function<? super T, ? extends R> source) {
        var cache = new HashMap<T, R>();
        return value -> {
            // containsKey distinguishes a cached null from a missing value.
            if (!cache.containsKey(value)) {
                cache.put(value, source.apply(value));
            }
            return cache.get(value);
        };
    }

    public static void main(String[] args) {
        var calls = new AtomicInteger();
        Function<String, Integer> length = memoize(text -> {
            calls.incrementAndGet();
            return text.isBlank() ? null : text.length();
        });
        Integer first = length.apply("java");
        Integer second = length.apply("java");
        Integer blank = length.apply("");
        Integer repeatedBlank = length.apply("");
        assert first == 4 && second == 4 && blank == null && repeatedBlank == null && calls.get() == 2;
        System.out.println(calls.get());
    }
}
