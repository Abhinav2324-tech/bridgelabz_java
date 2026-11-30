/*
 * Merge repeated shipment estimates by tracking ID and keep the fastest
 * estimate, breaking ties by shipping cost.
 */
package com.bridgelabz.java_functional_interface;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class KeepBestShipment {
    record Estimate(String trackingId, int hours, long costInCents) {}

    static Map<String, Estimate> cheapestFastest(List<Estimate> estimates) {
        var order = Comparator.comparingInt(Estimate::hours).thenComparingLong(Estimate::costInCents);
        BinaryOperator<Estimate> preferred = BinaryOperator.minBy(order);

        // The merge callback compares estimates only when tracking IDs collide.
        return estimates.stream().collect(Collectors.toMap(Estimate::trackingId, Function.identity(), preferred));
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var best = new Estimate("A", 24, 700);
        var other = new Estimate("B", 12, 300);
        var result = cheapestFastest(List.of(new Estimate("A", 36, 500),
                new Estimate("A", 24, 850), best, other));
        assert result.equals(Map.of("A", best, "B", other));
        System.out.println(result.get("A"));
    }
}
