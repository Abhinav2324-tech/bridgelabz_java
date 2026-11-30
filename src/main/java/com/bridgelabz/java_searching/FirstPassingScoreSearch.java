/*
 * Medium: Find the index of the first score at or above a passing mark in a
 * sorted marks array using binary search.
 */
package com.bridgelabz.java_searching;

public class FirstPassingScoreSearch {
    static int firstPassing(int[] marks, int passMark) {
        int low = 0;
        int high = marks.length;
        // Move past failing marks until low reaches the first possible pass.
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (marks[middle] < passMark) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low == marks.length ? -1 : low;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        int[] marks = {20, 40, 49, 50, 50, 65};
        assert firstPassing(marks, 50) == 3 && firstPassing(marks, 80) == -1;
        System.out.println("First passing index: " + firstPassing(marks, 50));
    }
}
