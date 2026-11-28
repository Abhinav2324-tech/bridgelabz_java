/*
 * Medium: Flatten lists of purchase tags, normalize case and surrounding
 * spaces, then emit distinct nonblank tags in alphabetical order.
 */
package com.bridgelabz.java_streamapi;

import java.util.List;
import java.util.Locale;

public class UniquePurchaseTags {
    record Purchase(String id, List<String> tags) {}

    static List<String> tags(List<Purchase> purchases) {
        // Flatten before normalizing so duplicates across purchases can be removed.
        return purchases.stream().flatMap(purchase -> purchase.tags().stream())
                .map(tag -> tag.strip().toLowerCase(Locale.ROOT)).filter(tag -> !tag.isEmpty())
                .distinct().sorted().toList();
    }

    public static void main(String[] args) {
        var result = tags(List.of(new Purchase("A", List.of(" Books ", "JAVA")),
                new Purchase("B", List.of("books", "  ", "code"))));
        assert result.equals(List.of("books", "code", "java"));
        System.out.println(result);
    }
}
