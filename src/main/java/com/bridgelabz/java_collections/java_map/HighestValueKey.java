/*
 * Finds the map key associated with its highest value.
 */
package com.bridgelabz.java_collections.java_map;
import java.util.HashMap;
import java.util.Map;

public class HighestValueKey {

    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        Map<String, Integer> map = new HashMap<>();

        map.put("A", 10);
        map.put("B", 20);
        map.put("C", 15);

        String maxKey = null;
        int maxValue = Integer.MIN_VALUE;

        for (Map.Entry<String, Integer> entry : map.entrySet()) {

            if (entry.getValue() > maxValue) {
                maxValue = entry.getValue();
                maxKey = entry.getKey();
            }
        }

        System.out.println("Key with highest value: " + maxKey);
    }
}