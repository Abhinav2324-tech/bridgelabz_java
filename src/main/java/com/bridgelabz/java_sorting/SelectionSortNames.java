/*
 * Medium: Sort an array of student names alphabetically using selection sort
 * and print the sorted list.
 */
package com.bridgelabz.java_sorting;

import java.util.Arrays;

public class SelectionSortNames {
    static void sort(String[] names) {
        // Pick the smallest name for the next unsorted position.
        for (int start = 0; start < names.length - 1; start++) {
            int smallest = start;
            for (int index = start + 1; index < names.length; index++) {
                // Use the comparison result to select the matching case.
                if (names[index].compareTo(names[smallest]) < 0) {
                    smallest = index;
                }
            }
            String saved = names[start];
            names[start] = names[smallest];
            names[smallest] = saved;
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        String[] names = {"Ravi", "Mira", "Anu"};
        sort(names);
        assert Arrays.equals(names, new String[]{"Anu", "Mira", "Ravi"});
        System.out.println(Arrays.toString(names));
    }
}
