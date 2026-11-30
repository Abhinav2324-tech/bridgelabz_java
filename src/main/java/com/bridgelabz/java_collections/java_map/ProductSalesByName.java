/*
 * Medium: Count the number of sales for each product from a list of product
 * names. Print only those sold at least twice.
 */
package com.bridgelabz.java_collections.java_map;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ProductSalesByName {
    static Map<String, Integer> repeatSales(List<String> sales) {
        // Look up the or default used by this operation.
        Map<String, Integer> totals = new LinkedHashMap<>();
        // Update the existing product count whenever another sale is encountered.
        for (String item : sales) {
            totals.put(item, totals.getOrDefault(item, 0) + 1);
        }
        totals.values().removeIf(count -> count < 2);
        return totals;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = repeatSales(List.of("Pen", "Book", "Pen", "Bag", "Book", "Pen"));
        assert result.equals(Map.of("Pen", 3, "Book", 2));
        System.out.println(result);
    }
}
