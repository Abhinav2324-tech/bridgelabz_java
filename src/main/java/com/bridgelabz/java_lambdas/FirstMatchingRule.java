/*
 * Medium: Build a classifier from ordered predicate and transformation
 * lambdas with a configurable fallback. Stop at the first matching rule.
 */
package com.bridgelabz.java_lambdas;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class FirstMatchingRule {
    record Rule<T, R>(Predicate<? super T> condition, Function<? super T, ? extends R> action) {}

    static <T, R> Function<T, R> classifier(List<Rule<T, R>> rules,
                                           Function<? super T, ? extends R> fallback) {
        var snapshot = List.copyOf(rules);
        return value -> {
            // Later rules cannot override an earlier match.
            for (Rule<T, R> rule : snapshot) {
                if (rule.condition.test(value)) {
                    return rule.action.apply(value);
                }
            }
            return fallback.apply(value);
        };
    }

    public static void main(String[] args) {
        List<Rule<Integer, String>> rules = List.of(new Rule<>(n -> n < 0, n -> "negative"),
                new Rule<>(n -> n % 2 == 0, n -> "even"));
        var classify = classifier(rules, number -> "odd");
        assert classify.apply(-2).equals("negative") && classify.apply(2).equals("even");
        assert classify.apply(5).equals("odd");
        System.out.println(classify.apply(-2));
    }
}
