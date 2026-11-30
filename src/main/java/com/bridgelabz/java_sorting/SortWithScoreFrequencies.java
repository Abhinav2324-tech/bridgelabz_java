/*
 * Medium: Sort marks from 0 to 100 by counting how often each value appears.
 * Include repeated scores in the result.
 */
package com.bridgelabz.java_sorting;

import java.util.Arrays;

public class SortWithScoreFrequencies {
    static void sort(int[] marks) {
        int[] counts = new int[101];
        // Visit each mark in the marks.
        for (int mark : marks) {
            if (mark < 0 || mark > 100) {
                throw new IllegalArgumentException("Marks must be 0 to 100");
            }
            counts[mark]++;
        }
        int index = 0;
        // Write each possible mark once for every occurrence counted.
        for (int mark = 0; mark < counts.length; mark++) {
            for (int repeat = 0; repeat < counts[mark]; repeat++) {
                marks[index++] = mark;
            }
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        int[] marks = {70, 30, 100, 70, 0};
        sort(marks);
        assert Arrays.equals(marks, new int[]{0, 30, 70, 70, 100});
        System.out.println(Arrays.toString(marks));
    }
}
