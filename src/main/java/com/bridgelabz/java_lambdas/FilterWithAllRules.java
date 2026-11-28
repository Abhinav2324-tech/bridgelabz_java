/*
 * Medium: Combine an ordered list of predicate lambdas into a
 * short-circuiting filter. An empty rule list accepts every candidate.
 */
package com.bridgelabz.java_lambdas;

import java.util.List;
import java.util.function.Predicate;

public class FilterWithAllRules {
    static <T> Predicate<T> all(List<Predicate<? super T>> rules) {
        var snapshot = List.copyOf(rules);
        return element -> {
            // Stop evaluating rules once the element fails one.
            for (Predicate<? super T> rule : snapshot) {
                if (!rule.test(element)) {
                    return false;
                }
            }
            return true;
        };
    }

    public static void main(String[] args) {
        Predicate<String> word = all(List.of(text -> !text.isBlank(),
                text -> Character.isUpperCase(text.charAt(0))));
        var result = List.of("Java", "", "lower", "Streams").stream().filter(word).toList();
        assert result.equals(List.of("Java", "Streams")) && all(List.of()).test("");
        System.out.println(result);
    }
}
