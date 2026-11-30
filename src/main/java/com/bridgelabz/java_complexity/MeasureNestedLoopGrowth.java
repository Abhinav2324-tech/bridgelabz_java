/*
 * Medium: Compare the number of visits made by a single loop and by two
 * nested loops for several input sizes.
 */
package com.bridgelabz.java_complexity;

public class MeasureNestedLoopGrowth {
    static long singleVisits(int size) {
        long count = 0;
        for (int index = 0; index < size; index++) {
            count++;
        }
        return count;
    }

    static long nestedVisits(int size) {
        long count = 0;
        // Every change of the outer index causes a full inner pass.
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        for (int size : new int[]{5, 10, 20}) {
            System.out.println(size + ": " + singleVisits(size) + " vs " + nestedVisits(size));
        }
        assert singleVisits(20) == 20 && nestedVisits(20) == 400;
    }
}
