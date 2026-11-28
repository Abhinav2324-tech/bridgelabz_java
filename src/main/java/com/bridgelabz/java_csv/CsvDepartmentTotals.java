/*
 * Medium: Aggregate nonnegative decimal sales amounts by department from
 * department,amount records. Preserve first-seen department order.
 */
package com.bridgelabz.java_csv;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CsvDepartmentTotals {
    static Map<String, BigDecimal> summarize(List<String> records) {
        var totals = new LinkedHashMap<String, BigDecimal>();
        for (String record : records) {
            var fields = CsvQuotedFields.parse(record);
            if (fields.size() != 2 || fields.getFirst().isBlank()) {
                throw new IllegalArgumentException("Expected department,amount");
            }
            BigDecimal amount = new BigDecimal(fields.getLast());
            if (amount.signum() < 0) {
                throw new IllegalArgumentException("Amount must be nonnegative");
            }
            // Decimal arithmetic avoids binary rounding errors on currency totals.
            totals.merge(fields.getFirst(), amount, BigDecimal::add);
        }
        return totals;
    }

    public static void main(String[] args) {
        var result = summarize(List.of("Books,0.10", "Cafe,3.20", "Books,0.20"));
        assert result.equals(Map.of("Books", new BigDecimal("0.30"), "Cafe", new BigDecimal("3.20")));
        assert List.copyOf(result.keySet()).equals(List.of("Books", "Cafe"));
        System.out.println(result);
    }
}
