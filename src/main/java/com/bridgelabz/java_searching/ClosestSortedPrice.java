/*
 * Medium: Find the closest value to a target in a nonempty sorted price
 * array. Prefer the smaller price if two are equally close.
 */
package com.bridgelabz.java_searching;

import java.util.Arrays;

public class ClosestSortedPrice {
    static int closest(int[] prices, int target) {
        if (prices.length == 0) {
            throw new IllegalArgumentException("Enter at least one price");
        }
        int index = Arrays.binarySearch(prices, target);
        if (index >= 0) {
            return prices[index];
        }
        // The insertion point separates the nearest lower and higher choices.
        int right = -index - 1;
        if (right == 0) {
            return prices[0];
        }
        if (right == prices.length) {
            return prices[right - 1];
        }
        int lower = prices[right - 1];
        int higher = prices[right];
        return (long) target - lower <= (long) higher - target ? lower : higher;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        int[] prices = {10, 20, 30, 40};
        assert closest(prices, 25) == 20 && closest(prices, 38) == 40 && closest(prices, 8) == 10;
        System.out.println("Closest price: " + closest(prices, 25));
    }
}
