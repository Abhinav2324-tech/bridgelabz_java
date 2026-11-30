/*
 * Find the fastest valid lap time in milliseconds. Exclude penalties and
 * nonpositive times while preserving an empty result for unclassified drivers.
 */
package com.bridgelabz.java_optionals;

import java.util.List;
import java.util.OptionalInt;

public class FindFastestValidLap {
    record Lap(int milliseconds, boolean penalized) {}

    static OptionalInt fastest(List<Lap> laps) {
        // IntStream.min preserves the absence of a valid lap without boxing the result.
        return laps.stream().filter(lap -> !lap.penalized() && lap.milliseconds() > 0)
                .mapToInt(Lap::milliseconds).min();
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = fastest(List.of(new Lap(90500, false), new Lap(87000, true),
                new Lap(89000, false), new Lap(0, false)));
        assert result.orElseThrow() == 89000;
        assert fastest(List.of(new Lap(71000, true))).isEmpty();
        System.out.println(result);
    }
}
