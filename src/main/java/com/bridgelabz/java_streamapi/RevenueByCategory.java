/*
 * Medium: Use a downstream reduction to calculate decimal revenue by category
 * from paid sales only. Return categories in sorted order.
 */
package com.bridgelabz.java_streamapi;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class RevenueByCategory {
    record Sale(String category, int units, BigDecimal price, boolean paid) {
        BigDecimal revenue() {
            return price.multiply(BigDecimal.valueOf(units));
        }
    }

    static Map<String, BigDecimal> summarize(List<Sale> sales) {
        // Reduce each category separately without converting monetary amounts to floating point.
        return sales.stream().filter(Sale::paid)
                .collect(Collectors.groupingBy(Sale::category, TreeMap::new,
                        Collectors.reducing(BigDecimal.ZERO, Sale::revenue, BigDecimal::add)));
    }

    public static void main(String[] args) {
        var result = summarize(List.of(new Sale("Books", 2, new BigDecimal("3.50"), true),
                new Sale("Books", 1, BigDecimal.ONE, true), new Sale("Food", 4, BigDecimal.TEN, false)));
        assert result.equals(Map.of("Books", new BigDecimal("8.00")));
        System.out.println(result);
    }
}
