/*
 * Medium: Select available products at or below a supplied price from a JSON
 * array. Sort the surviving IDs by price, using ID to break ties. Use Jackson
 * Databind 2.x.
 */
package com.bridgelabz.java_json;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;

public class JsonProductFilter {
    record Product(String id, BigDecimal price) {}

    static List<String> select(String json, BigDecimal limit) throws IOException {
        JsonNode products = new ObjectMapper()
                .enable(com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)
                .readTree(json);
        if (!products.isArray()) {
            throw new IllegalArgumentException("Expected an array of products");
        }
        var matches = new ArrayList<Product>();
        // Check typed fields before converting a node into a Java value.
        for (JsonNode item : products) {
            var id = item.path("id");
            var price = item.path("price");
            if (id.isTextual() && price.isNumber() && item.path("available").isBoolean()
                    && item.path("available").booleanValue() && price.decimalValue().compareTo(limit) <= 0) {
                matches.add(new Product(id.textValue(), price.decimalValue()));
            }
        }
        matches.sort(Comparator.comparing(Product::price).thenComparing(Product::id));
        return matches.stream().map(Product::id).toList();
    }

    public static void main(String[] args) throws IOException {
        var result = select("""
                [{"id":"b","price":10,"available":true},{"id":"a","price":10,"available":true},
                 {"id":"c","price":3,"available":false},{"id":"d","price":11,"available":true}]
                """, BigDecimal.TEN);
        assert result.equals(List.of("a", "b"));
        System.out.println(result);
    }
}
