/*
 * Search local inventory, a regional warehouse, and a supplier in order.
 * Return the first source with a confirmed positive quantity.
 */
package com.bridgelabz.java_optionals;

import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public class ResolveWarehouseStock {
    static Optional<Integer> available(Map<String, Integer> inventory, String sku) {
        return Optional.ofNullable(inventory.get(sku)).filter(count -> count > 0);
    }

    static Optional<Integer> findStock(String sku, Map<String, Integer> local,
            Supplier<Map<String, Integer>> regional, Supplier<Map<String, Integer>> supplier) {
        // Each or supplier runs only if every higher-priority source was empty.
        return available(local, sku).or(() -> available(regional.get(), sku))
                .or(() -> available(supplier.get(), sku));
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = findStock("A", Map.of("A", 0), () -> Map.of("A", 12),
                () -> { throw new AssertionError("Supplier should not be queried"); });
        assert result.orElseThrow() == 12;
        assert findStock("B", Map.of(), Map::of, () -> Map.of("B", 8)).orElseThrow() == 8;
        assert findStock("C", Map.of(), Map::of, Map::of).isEmpty();
        System.out.println(result);
    }
}
