/*
 * Medium: Read a JSON array of orders and sum quantity times unit price per
 * customer. Require positive integral quantities and nonnegative decimal
 * prices. Use Jackson Databind 2.x.
 */
package com.bridgelabz.java_json;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;

public class JsonOrderTotals {
    static Map<String, BigDecimal> totals(String document) throws IOException {
        JsonNode orders = new ObjectMapper()
                .enable(com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)
                .readTree(document);
        if (!orders.isArray()) {
            throw new IllegalArgumentException("Expected an array of orders");
        }
        var totals = new LinkedHashMap<String, BigDecimal>();
        for (JsonNode order : orders) {
            JsonNode customer = order.path("customer");
            JsonNode quantity = order.path("quantity");
            JsonNode price = order.path("price");
            if (!customer.isTextual() || customer.textValue().isBlank() || !quantity.isIntegralNumber()
                    || !quantity.canConvertToInt() || quantity.intValue() <= 0
                    || !price.isNumber() || price.decimalValue().signum() < 0) {
                throw new IllegalArgumentException("Invalid order");
            }
            // Keep amounts decimal while applying quantity and aggregating totals.
            BigDecimal amount = price.decimalValue().multiply(BigDecimal.valueOf(quantity.intValue()));
            totals.merge(customer.textValue(), amount, BigDecimal::add);
        }
        return totals;
    }

    public static void main(String[] args) throws IOException {
        var result = totals("""
                [{"customer":"Mira","quantity":2,"price":1.25},
                 {"customer":"Mira","quantity":3,"price":0.10}]
                """);
        assert result.get("Mira").compareTo(new BigDecimal("2.80")) == 0;
        System.out.println(result);
    }
}
