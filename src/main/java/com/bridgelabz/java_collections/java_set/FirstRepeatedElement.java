/*
 * Reports the first input value encountered for a second time.
 */
package com.bridgelabz.java_collections.java_set;
import java.util.*;

public class FirstRepeatedElement {
    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        List<Integer> list = List.of(1, 2, 3, 2, 4, 1);

        Set<Integer> seen = new HashSet<>();

        // Visit each value in the list.
        for (int value : list) {

            if (!seen.add(value)) {
                System.out.println("First repeated element: " + value);
                break;
            }
        }
    }
}

