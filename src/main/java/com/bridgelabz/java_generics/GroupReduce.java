/*
 * Medium: Group heterogeneous input values by an extracted key and aggregate
 * each group using a value mapper and a reducer. Accept compatible function
 * types through wildcards and preserve the order in which keys first appear.
 */
package com.bridgelabz.java_generics;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;

public class GroupReduce {
    private interface Sale {
        String region();
        int units();
    }

    private record OnlineSale(String region, int units) implements Sale {}
    private record StoreSale(String region, int units) implements Sale {}

    public static <T, K, V> Map<K, V> reduce(
            Iterable<? extends T> items,
            Function<? super T, ? extends K> keyOf,
            Function<? super T, ? extends V> valueOf,
            BiFunction<? super V, ? super V, ? extends V> combine) {
        Map<K, V> totals = new LinkedHashMap<>();
        // Visit each item in the items.
        for (T item : items) {
            // Aggregate in input order so reducers may depend on encounter order.
            K key = keyOf.apply(item);
            V value = Objects.requireNonNull(valueOf.apply(item));
            totals.merge(key, value, (current, next) -> Objects.requireNonNull(combine.apply(current, next)));
        }
        return totals;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        List<Sale> sales = List.of(new OnlineSale("West", 4), new StoreSale("East", 2),
                                   new StoreSale("West", 3));
        Map<String, Integer> result = reduce(sales, Sale::region, Sale::units, Integer::sum);
        assert result.equals(Map.of("West", 7, "East", 2));
        assert List.copyOf(result.keySet()).equals(List.of("West", "East"));
        System.out.println(result);
    }
}
