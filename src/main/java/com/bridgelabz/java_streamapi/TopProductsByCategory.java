/*
 * Difficult: Aggregate sales by category and product, then find the top
 * products in each category with deterministic ranking for ties.
 */
package com.bridgelabz.java_streamapi;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class TopProductsByCategory {
    record Sale(String category, String product, long units) {}

    static Map<String, List<String>> topProducts(List<Sale> sales, int limit) {
        // Reject the invalid input before it reaches the calculation.
        if (limit < 0) {
            throw new IllegalArgumentException("Expected a nonnegative limit");
        }

        Comparator<Map.Entry<String, Long>> ranking = Map.Entry.<String, Long>comparingByValue()
                .reversed().thenComparing(Map.Entry.comparingByKey());

        // Finish each group only after repeated sales for every product have been summed.
        return sales.stream().collect(Collectors.groupingBy(Sale::category, TreeMap::new,
                Collectors.collectingAndThen(
                        Collectors.groupingBy(Sale::product, Collectors.summingLong(Sale::units)),
                        totals -> totals.entrySet().stream().sorted(ranking).limit(limit)
                                .map(Map.Entry::getKey).toList())));
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var sales = List.of(new Sale("Books", "Atlas", 5), new Sale("Books", "Atlas", 7),
                new Sale("Books", "Algebra", 12), new Sale("Books", "Biology", 8),
                new Sale("Games", "Chess", 9));
        var result = topProducts(sales, 2);
        assert result.equals(Map.of("Books", List.of("Algebra", "Atlas"), "Games", List.of("Chess")));
        assert topProducts(sales, 0).get("Books").isEmpty();
        System.out.println(result);
    }
}
