/*
 * Medium: Filter products within budget, sort by price and return the product
 * names. Use alphabetical order when prices tie.
 */
package com.bridgelabz.java_streamapi;

import java.util.List;
import java.util.Comparator;

public class SortProductsByPriceStream {
    static class Product {
        final String name;
        final int price;

        Product(String name, int price) {
            // Store the values needed by the product.
            this.name = name;
            this.price = price;
        }
    }

    static List<String> affordable(List<Product> products, int budget) {
        // Filter first so out-of-budget products do not need to be sorted.
        return products.stream().filter(product -> product.price <= budget)
                .sorted(Comparator.comparingInt((Product product) -> product.price)
                        .thenComparing(product -> product.name))
                .map(product -> product.name).toList();
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = affordable(List.of(new Product("Ruler", 30), new Product("Pen", 30),
                new Product("Bag", 200), new Product("Eraser", 20)), 50);
        assert result.equals(List.of("Eraser", "Pen", "Ruler"));
        System.out.println(result);
    }
}
