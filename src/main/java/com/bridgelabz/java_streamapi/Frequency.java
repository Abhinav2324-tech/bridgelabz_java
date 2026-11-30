/*
 * Counts the occurrences of values in the supplied input.
 */
package com.bridgelabz.java_streamapi;
import java.util.*;
import java.util.stream.*;

public class Frequency {
    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        String str = "programming";

        // Collect the processed values into the list returned by this operation.
        Map<Character, Long> result = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        c -> c,
                        Collectors.counting()
                ));

        System.out.println(result);
    }
}