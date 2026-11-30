/*
 * Stores graph connections in adjacency lists and shows the neighbors of
 * each vertex.
 */
package com.bridgelabz.java_treegraph;

import java.util.*;

public class GraphAdjacencyList {

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        int vertices = 4;

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        graph.get(0).add(1);
        graph.get(1).add(0);

        graph.get(0).add(2);
        graph.get(2).add(0);

        graph.get(1).add(3);
        graph.get(3).add(1);

        for (int i = 0; i < vertices; i++) {
            System.out.println(i + " -> " + graph.get(i));
        }
    }
}