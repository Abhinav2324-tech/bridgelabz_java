/*
 * Medium: Define a source interface and summarize numeric readings from
 * different source implementations. Ignore values flagged as unreliable.
 */
package com.bridgelabz.java_abstraction;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.IntStream;

public class SourceQualitySummary {
    record Reading(int value, boolean reliable) {}

    interface ReadingSource {
        IntStream verifiedValues();
    }

    record Batch(List<Reading> readings) implements ReadingSource {
        public IntStream verifiedValues() {
            return readings.stream().filter(Reading::reliable).mapToInt(Reading::value);
        }
    }

    record ManualEntry(int[] values) implements ReadingSource {
        public IntStream verifiedValues() {
            return Arrays.stream(values);
        }
    }

    static IntSummaryStatistics summarize(List<ReadingSource> sources) {
        // Combine streams through their common interface regardless of source representation.
        return sources.stream().flatMapToInt(ReadingSource::verifiedValues).summaryStatistics();
    }

    public static void main(String[] args) {
        var result = summarize(List.of(new Batch(List.of(new Reading(3, true), new Reading(99, false))),
                                       new ManualEntry(new int[]{5, 7})));
        assert result.getCount() == 3 && result.getSum() == 15 && result.getMax() == 7;
        System.out.println(result);
    }
}
