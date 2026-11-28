/*
 * Medium: Implement a positive-capacity least-recently-used cache using an
 * access-order map. Keep get, put, and eviction O(1) on average.
 */
package com.bridgelabz.java_complexity;

import java.util.LinkedHashMap;
import java.util.Objects;

public class ConstantTimeLruCache {
    static final class Cache<K, V> {
        private final int capacity;
        private final LinkedHashMap<K, V> values = new LinkedHashMap<>(16, 0.75f, true);

        Cache(int capacity) {
            if (capacity < 1) {
                throw new IllegalArgumentException("Capacity must be positive");
            }
            this.capacity = capacity;
        }

        V get(K key) {
            return values.get(key);
        }

        void put(K key, V value) {
            values.put(key, Objects.requireNonNull(value));
            // Access order puts the least recently used entry first.
            if (values.size() > capacity) {
                values.pollFirstEntry();
            }
        }
    }

    public static void main(String[] args) {
        var cache = new Cache<String, Integer>(2);
        cache.put("a", 1);
        cache.put("b", 2);
        int first = cache.get("a");
        cache.put("c", 3);
        assert first == 1 && cache.get("b") == null && cache.get("c") == 3;
        System.out.println(cache.get("a"));
    }
}
