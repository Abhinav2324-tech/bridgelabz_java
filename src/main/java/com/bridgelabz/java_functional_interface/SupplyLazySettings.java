/*
 * Load missing settings with a supplier and reuse the results for
 * subsequent lookups of the same key.
 */
package com.bridgelabz.java_functional_interface;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

public class SupplyLazySettings {
    static String getSetting(Map<String, String> cache, String key, Supplier<String> load) {
        // computeIfAbsent invokes the supplier only when the key has no mapped value.
        return cache.computeIfAbsent(key, ignored -> Objects.requireNonNull(load.get()));
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var cache = new HashMap<String, String>();
        var loadCount = new AtomicInteger();
        Supplier<String> loadTheme = () -> {
            loadCount.incrementAndGet();
            return "dark";
        };
        var result = getSetting(cache, "theme", loadTheme);
        var cached = getSetting(cache, "theme", loadTheme);
        assert result.equals("dark") && cached.equals(result) && loadCount.get() == 1;
        System.out.println(result);
    }
}
