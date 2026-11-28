/*
 * Medium: Count whitespace-delimited words from separate documents in
 * parallel. Merge into LongAdder counters and snapshot after all tasks
 * finish.
 */
package com.bridgelabz.java_multithreading;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.LongAdder;
import java.util.ArrayList;

public class ConcurrentWordHistogram {
    static Map<String, Long> count(List<String> documents) throws Exception {
        var counts = new ConcurrentHashMap<String, LongAdder>();
        try (var pool = Executors.newFixedThreadPool(3)) {
            var tasks = new ArrayList<Future<?>>();
            for (String document : documents) {
                tasks.add(pool.submit(() -> {
                    for (String token : document.toLowerCase(Locale.ROOT).split("\\s+")) {
                        if (!token.isEmpty()) {
                            counts.computeIfAbsent(token, word -> new LongAdder()).increment();
                        }
                    }
                }));
            }
            // Await every writer before reading the counters into an ordinary map.
            for (var task : tasks) {
                task.get();
            }
        }
        var snapshot = new HashMap<String, Long>();
        counts.forEach((word, total) -> snapshot.put(word, total.sum()));
        return snapshot;
    }

    public static void main(String[] args) throws Exception {
        var result = count(List.of(" Java code", "code review", "JAVA java"));
        assert result.equals(Map.of("java", 3L, "code", 2L, "review", 1L));
        System.out.println(result);
    }
}
