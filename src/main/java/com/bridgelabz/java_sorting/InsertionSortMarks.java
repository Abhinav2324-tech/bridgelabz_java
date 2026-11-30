/*
 * Medium: Sort marks in ascending order with insertion sort. Move larger
 * values to the right before inserting the current mark.
 */
package com.bridgelabz.java_sorting;

import java.util.Arrays;

public class InsertionSortMarks {
    static void sort(int[] marks) {
        for (int index = 1; index < marks.length; index++) {
            int saved = marks[index];
            int position = index;
            // Shift larger earlier marks until the saved mark has a place.
            while (position > 0 && marks[position - 1] > saved) {
                marks[position] = marks[position - 1];
                position--;
            }
            marks[position] = saved;
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        int[] marks = {70, 50, 90, 50, 60};
        sort(marks);
        assert Arrays.equals(marks, new int[]{50, 50, 60, 70, 90});
        System.out.println(Arrays.toString(marks));
    }
}
