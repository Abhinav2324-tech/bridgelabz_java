/*
 * Medium: Move negative numbers to the end of a list. Keep the original
 * relative order among both negative and nonnegative values.
 */
package com.bridgelabz.java_collections.java_list;

import java.util.ArrayList;
import java.util.List;

public class MoveMarkedItems {
    static List<Integer> reorder(List<Integer> numbers) {
        List<Integer> result = new ArrayList<>();
        List<Integer> negatives = new ArrayList<>();
        // Separate values into two lists in the order they are encountered.
        for (int value : numbers) {
            if (value < 0) {
                negatives.add(value);
            } else {
                result.add(value);
            }
        }
        result.addAll(negatives);
        return result;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = reorder(List.of(4, -2, 0, -1, 8));
        assert result.equals(List.of(4, 0, 8, -2, -1));
        System.out.println(result);
    }
}
