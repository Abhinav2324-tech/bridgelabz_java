/*
 * Medium: Use a HashMap to count roll number appearances and return the first
 * number seen a second time.
 */
package com.bridgelabz.java_stack_queue_hashmap;

import java.util.HashMap;
import java.util.Map;

public class TrackFirstRepeatedRollNumber {
    static Integer firstRepeat(int[] numbers) {
        // Look up the or default used by this operation.
        Map<Integer, Integer> counts = new HashMap<>();
        // Return as soon as the current roll number reaches its second occurrence.
        for (int number : numbers) {
            int count = counts.getOrDefault(number, 0) + 1;
            counts.put(number, count);
            if (count == 2) {
                return number;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Integer result = firstRepeat(new int[]{8, 4, 7, 4, 8});
        assert result == 4 && firstRepeat(new int[]{1, 2, 3}) == null;
        System.out.println("First repeated roll number: " + result);
    }
}
