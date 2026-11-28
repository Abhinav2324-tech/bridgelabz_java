/*
 * Medium: Determine whether an undirected adjacency list admits two colors.
 * Check all components and reject self-loops through the usual color rule.
 */
package com.bridgelabz.java_treegraph;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;

public class BipartiteGraphCheck {
    static boolean bipartite(List<List<Integer>> graph) {
        int[] color = new int[graph.size()];
        Arrays.fill(color, -1);
        var pending = new ArrayDeque<Integer>();
        // Start BFS at every uncolored vertex to include disconnected components.
        for (int start = 0; start < graph.size(); start++) {
            if (color[start] != -1) {
                continue;
            }
            color[start] = 0;
            pending.add(start);
            while (!pending.isEmpty()) {
                int node = pending.remove();
                for (int neighbor : graph.get(node)) {
                    if (color[neighbor] == color[node]) {
                        return false;
                    }
                    if (color[neighbor] == -1) {
                        color[neighbor] = 1 - color[node];
                        pending.add(neighbor);
                    }
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        var line = List.of(List.of(1), List.of(0, 2), List.of(1));
        var triangle = List.of(List.of(1, 2), List.of(0, 2), List.of(0, 1));
        assert bipartite(line) && !bipartite(triangle) && !bipartite(List.of(List.of(0)));
        System.out.println(bipartite(line));
    }
}
