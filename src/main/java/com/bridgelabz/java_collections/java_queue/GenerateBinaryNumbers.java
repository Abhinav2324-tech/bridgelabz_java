/*
 * Uses a queue to generate binary representations in numeric order.
 */
package com.bridgelabz.java_collections.java_queue;
import java.util.LinkedList;
import java.util.Queue;

public class GenerateBinaryNumbers {

    public static void generateBinary(int n) {

        Queue<String> queue = new LinkedList<>();

        queue.add("1");

        // Process the item at the head of the queue before moving to the next waiting item.
        for (int i = 0; i < n; i++) {

            String current = queue.remove();

            System.out.print(current + " ");

            queue.add(current + "0");
            queue.add(current + "1");
        }
    }

    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        int n = 5;

        generateBinary(n);
    }
}
