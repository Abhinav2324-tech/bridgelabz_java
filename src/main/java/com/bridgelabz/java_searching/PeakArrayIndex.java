/*
 * Medium: Find any peak in logarithmic time for an array with unequal
 * adjacent elements. Regard the two outside positions as lower than all
 * elements.
 */
package com.bridgelabz.java_searching;

public class PeakArrayIndex {
    static int peak(int[] values) {
        if (values.length == 0) {
            return -1;
        }
        int low = 0, high = values.length - 1;
        // An uphill midpoint guarantees a peak somewhere to its right.
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] < values[middle + 1]) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
    }

    public static void main(String[] args) {
        assert peak(new int[]{1, 4, 6, 2}) == 2;
        assert peak(new int[]{3, 2, 1}) == 0 && peak(new int[0]) == -1;
        System.out.println(peak(new int[]{1, 4, 6, 2}));
    }
}
