/*
 * Medium: Use binary search to return the first occurrence of a price in a
 * sorted array with duplicate prices.
 */
package com.bridgelabz.java_searching;

public class FirstMatchingPrice {
    static int first(int[] prices, int target) {
        int left = 0;
        int right = prices.length - 1;
        int found = -1;
        // Keep searching to the left even after finding a match.
        while (left <= right) {
            int middle = left + (right - left) / 2;
            if (prices[middle] >= target) {
                if (prices[middle] == target) {
                    found = middle;
                }
                right = middle - 1;
            } else {
                left = middle + 1;
            }
        }
        return found;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        int[] prices = {10, 20, 20, 20, 30, 40};
        assert first(prices, 20) == 1 && first(prices, 25) == -1;
        System.out.println("First index: " + first(prices, 20));
    }
}
