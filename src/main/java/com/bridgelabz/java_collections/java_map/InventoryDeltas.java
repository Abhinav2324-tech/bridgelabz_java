/*
 * Medium: Report the quantity change for each product between two snapshots.
 * Include additions and removals and omit unchanged products.
 */
package com.bridgelabz.java_collections.java_map;

import java.util.LinkedHashMap;
import java.util.Map;

public class InventoryDeltas {
    static Map<String, Long> changes(Map<String, Integer> before, Map<String, Integer> after) {
        Map<String, Long> delta = new LinkedHashMap<>();
        // Subtract every old balance before adding the new balances.
        before.forEach((item, quantity) -> delta.put(item, -(long) quantity));
        after.forEach((item, quantity) -> delta.merge(item, (long) quantity, Long::sum));
        delta.values().removeIf(change -> change == 0L);
        return delta;
    }

    public static void main(String[] args) {
        var result = changes(Map.of("pen", 4, "tape", 3, "clip", 6),
                             Map.of("pen", 1, "clip", 6, "pad", 2));
        assert result.equals(Map.of("pen", -3L, "tape", -3L, "pad", 2L));
        System.out.println(result);
    }
}
