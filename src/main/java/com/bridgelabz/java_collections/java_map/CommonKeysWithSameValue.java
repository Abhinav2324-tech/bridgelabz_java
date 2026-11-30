/*
 * Medium: Compare two product-price maps and return the products that appear
 * at the same price in both.
 */
package com.bridgelabz.java_collections.java_map;

import java.util.LinkedHashMap;
import java.util.Map;

public class CommonKeysWithSameValue {
    static Map<String, Integer> common(Map<String, Integer> first, Map<String, Integer> second) {
        // Look up the value used by this operation.
        Map<String, Integer> result = new LinkedHashMap<>();
        // Compare the corresponding price for each product in the first map.
        for (var entry : first.entrySet()) {
            if (entry.getValue().equals(second.get(entry.getKey()))) {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = common(Map.of("Bag", 500, "Pen", 20, "Box", 30), Map.of("Bag", 500, "Pen", 22));
        assert result.equals(Map.of("Bag", 500));
        System.out.println(result);
    }
}
