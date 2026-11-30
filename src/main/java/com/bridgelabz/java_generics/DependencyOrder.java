/*
 * Hard: Given nodes of any type and their prerequisite lists, return a valid
 * execution order. Include prerequisites without their own entries, ignore
 * duplicate edges, and report cycles that prevent a complete schedule.
 */
package com.bridgelabz.java_generics;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class DependencyOrder {
    public static <T> List<T> sort(Map<T, ? extends Collection<? extends T>> prerequisites) {
        // Look up the key used by this operation.
        Map<T, Integer> pending = new LinkedHashMap<>();
        Map<T, Set<T>> dependents = new LinkedHashMap<>();

        // Reverse prerequisite edges so each finished node can unlock work.
        for (var entry : prerequisites.entrySet()) {
            T node = entry.getKey();
            pending.putIfAbsent(node, 0);
            for (T prerequisite : entry.getValue()) {
                pending.putIfAbsent(prerequisite, 0);
                if (dependents.computeIfAbsent(prerequisite, key -> new LinkedHashSet<>()).add(node)) {
                    pending.merge(node, 1, Integer::sum);
                }
            }
        }

        // Seed the queue with nodes that can run immediately.
        Deque<T> ready = new ArrayDeque<>();
        for (var entry : pending.entrySet()) {
            if (entry.getValue() == 0) {
                ready.addLast(entry.getKey());
            }
        }

        // Unlock a dependent when its last prerequisite is processed.
        List<T> result = new ArrayList<>();
        while (!ready.isEmpty()) {
            T node = ready.removeFirst();
            result.add(node);
            for (T dependent : dependents.getOrDefault(node, Set.of())) {
                if (pending.merge(dependent, -1, Integer::sum) == 0) {
                    ready.addLast(dependent);
                }
            }
        }

        // Nodes left pending indicate a cycle in the graph.
        if (result.size() != pending.size()) {
            throw new IllegalArgumentException("Dependencies contain a cycle");
        }
        return result;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        List<String> result = sort(Map.of("package", List.of("test"),
                                          "test", List.of("compile", "compile")));
        assert result.equals(List.of("compile", "test", "package"));
        try {
            sort(Map.of("a", List.of("b"), "b", List.of("a")));
            throw new AssertionError("Expected a dependency cycle");
        } catch (IllegalArgumentException expected) {
            System.out.println(expected.getMessage());
        }
        System.out.println(result);
    }
}
