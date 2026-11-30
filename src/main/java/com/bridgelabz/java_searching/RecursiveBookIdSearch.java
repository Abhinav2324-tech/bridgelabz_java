/*
 * Medium: Use recursive binary search to find a book ID in a sorted array.
 * Stop if the search interval becomes empty.
 */
package com.bridgelabz.java_searching;

public class RecursiveBookIdSearch {
    static int search(int[] ids, int target, int left, int right) {
        if (left > right) {
            return -1;
        }
        int middle = left + (right - left) / 2;
        if (ids[middle] == target) {
            return middle;
        }
        // Call the method again for just the half where the target can still lie.
        if (ids[middle] < target) {
            return search(ids, target, middle + 1, right);
        }
        return search(ids, target, left, middle - 1);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        int[] ids = {5, 15, 21, 38, 49};
        int result = search(ids, 38, 0, ids.length - 1);
        assert result == 3 && search(ids, 20, 0, ids.length - 1) == -1;
        System.out.println("Book index: " + result);
    }
}
