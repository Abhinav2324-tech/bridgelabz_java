/*
 * Choose a cached quote when available. Calculate a fresh quote lazily
 * when the cache has no value.
 */
package com.bridgelabz.java_optionals;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntSupplier;

public class ChooseCachedQuote {
    static int quote(Optional<Integer> cachedCents, IntSupplier freshQuote) {
        // orElseGet defers the calculation until an actual cache miss.
        return cachedCents.orElseGet(freshQuote::getAsInt);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var calls = new AtomicInteger();
        IntSupplier freshQuote = () -> {
            calls.incrementAndGet();
            return 890;
        };
        var cached = quote(Optional.of(750), freshQuote);
        assert cached == 750 && calls.get() == 0;
        var fresh = quote(Optional.empty(), freshQuote);
        assert fresh == 890 && calls.get() == 1;
        System.out.println("Cached: " + cached + ", fresh: " + fresh);
    }
}
