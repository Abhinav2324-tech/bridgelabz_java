/*
 * Difficult: Join nested order lines to a product catalog and collect
 * revenue and missing product codes in a single downstream pass.
 */
package com.bridgelabz.java_streamapi;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class JoinAndSummarizeOrderLines {
    record Order(String region, List<Line> lines) {}
    record Line(String productCode, int quantity) {}
    record PricedLine(Line line, Long unitPrice) {}
    record Report(long revenueInCents, List<String> missingProductCodes) {}

    static Map<String, Report> summarize(List<Order> orders, Map<String, Long> catalog) {
        // Downstream flattening preserves a region even when all its orders contain no lines.
        return orders.stream().collect(Collectors.groupingBy(Order::region, TreeMap::new,
                Collectors.flatMapping(order -> order.lines().stream()
                                .map(line -> new PricedLine(line, catalog.get(line.productCode()))),
                        Collectors.teeing(
                                Collectors.filtering(line -> line.unitPrice() != null,
                                        Collectors.summingLong(line -> line.unitPrice() * line.line().quantity())),
                                Collectors.filtering(line -> line.unitPrice() == null,
                                        Collectors.mapping(line -> line.line().productCode(),
                                                Collectors.toCollection(TreeSet::new))),
                                (revenue, missing) -> new Report(revenue, List.copyOf(missing))))));
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var orders = List.of(new Order("North", List.of(new Line("P1", 3), new Line("X", 1))),
                new Order("North", List.of(new Line("X", 2), new Line("P2", 2))),
                new Order("South", List.of()));
        var result = summarize(orders, Map.of("P1", 500L, "P2", 125L));
        assert result.equals(Map.of("North", new Report(1750, List.of("X")),
                "South", new Report(0, List.of())));
        System.out.println(result);
    }
}
