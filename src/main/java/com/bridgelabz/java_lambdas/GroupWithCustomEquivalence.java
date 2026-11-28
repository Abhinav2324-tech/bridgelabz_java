/*
 * Medium: Group values using a caller-supplied equivalence relation. Compare
 * each new value with representative group members in encounter order.
 */
package com.bridgelabz.java_lambdas;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;

public class GroupWithCustomEquivalence {
    static <T> List<List<T>> group(List<T> values, BiPredicate<? super T, ? super T> same) {
        var groups = new ArrayList<List<T>>();
        for (T value : values) {
            List<T> match = null;
            // The first member represents a group under the equivalence supplied by the caller.
            for (List<T> group : groups) {
                if (same.test(group.getFirst(), value)) {
                    match = group;
                    break;
                }
            }
            if (match == null) {
                match = new ArrayList<>();
                groups.add(match);
            }
            match.add(value);
        }
        return groups;
    }

    public static void main(String[] args) {
        var result = group(List.of("red", "ox", "bee", "owl"), (a, b) -> a.length() == b.length());
        assert result.equals(List.of(List.of("red", "bee", "owl"), List.of("ox")));
        System.out.println(result);
    }
}
