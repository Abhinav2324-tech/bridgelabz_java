/*
 * Medium: Use breadth-first search to count all vertices that can be reached
 * from a starting vertex, including the start.
 */
package com.bridgelabz.java_treegraph;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

public class CountReachableVertices {
    static int count(List<List<Integer>> graph, int start) {
        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> pending = new ArrayDeque<>();
        pending.add(start);
        visited[start] = true;
        int count = 0;
        // Mark vertices when enqueuing them so each vertex is counted once.
        while (!pending.isEmpty()) {
            int current = pending.remove();
            count++;
            for (int next : graph.get(current)) {
                if (!visited[next]) {
                    visited[next] = true;
                    pending.add(next);
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var graph = List.of(List.of(1, 2), List.of(0), List.of(0), List.<Integer>of());
        assert count(graph, 0) == 3 && count(graph, 3) == 1;
        System.out.println("Reachable from 0: " + count(graph, 0));
    }
}
