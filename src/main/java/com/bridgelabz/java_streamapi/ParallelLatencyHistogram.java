/*
 * Difficult: Build a parallel collector that combines latency histograms
 * and computes an exact nearest-rank 95th percentile.
 */
package com.bridgelabz.java_streamapi;

import java.util.OptionalInt;
import java.util.TreeMap;
import java.util.stream.Collector;
import java.util.stream.Stream;

public class ParallelLatencyHistogram {
    static Collector<Integer, TreeMap<Integer, Long>, OptionalInt> percentile95() {
        // Look up the value used by this operation.
        return Collector.of(TreeMap::new,
                (counts, latency) -> counts.merge(latency, 1L, Long::sum),
                (left, right) -> {
                    // Each stream partition owns its map until the combiner merges its counts.
                    right.forEach((latency, count) -> left.merge(latency, count, Long::sum));
                    return left;
                },
                counts -> {
                    long total = counts.values().stream().mapToLong(Long::longValue).sum();
                    // ceil(0.95 * total) equals total minus floor(total / 20).
                    long rank = total - total / 20;
                    for (var bucket : counts.entrySet()) {
                        rank -= bucket.getValue();
                        if (rank <= 0) {
                            return OptionalInt.of(bucket.getKey());
                        }
                    }
                    return OptionalInt.empty();
                },
                Collector.Characteristics.UNORDERED);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var latencies = Stream.concat(Stream.generate(() -> 45).limit(95),
                Stream.generate(() -> 500).limit(5)).toList();
        // Collect the processed values into the list returned by this operation.
        var result = latencies.parallelStream().collect(percentile95());
        assert result.orElseThrow() == 45;
        assert result.equals(latencies.stream().collect(percentile95()));
        assert Stream.<Integer>empty().collect(percentile95()).isEmpty();
        System.out.println(result);
    }
}
