/*
 * Medium: Publish a complete immutable configuration snapshot through
 * volatile. Update the paired fields together so readers observe one coherent
 * version.
 */
package com.bridgelabz.java_keywords;

import java.util.concurrent.Executors;

public class VolatileConfiguration {
    record Config(int minimum, int maximum) {
        Config {
            if (minimum > maximum) {
                throw new IllegalArgumentException("Invalid limits");
            }
        }

        int width() {
            return Math.subtractExact(maximum, minimum);
        }
    }

    private volatile Config config = new Config(0, 5);

    void publish(int minimum, int maximum) {
        config = new Config(minimum, maximum);
    }

    int width() {
        // One volatile reference read captures both fields from the same version.
        Config snapshot = config;
        return snapshot.width();
    }

    public static void main(String[] args) throws Exception {
        var settings = new VolatileConfiguration();
        try (var pool = Executors.newFixedThreadPool(2)) {
            var writer = pool.submit(() -> settings.publish(100, 105));
            var reader = pool.submit(settings::width);
            writer.get();
            int observed = reader.get();
            assert observed == 5 && settings.width() == 5;
        }
        System.out.println(settings.width());
    }
}
