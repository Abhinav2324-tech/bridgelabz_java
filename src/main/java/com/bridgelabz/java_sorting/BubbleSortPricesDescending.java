/*
 * Medium: Sort prices from highest to lowest using adjacent swaps. Stop early
 * if a pass makes no swaps.
 */
package com.bridgelabz.java_sorting;

import java.util.Arrays;

public class BubbleSortPricesDescending {
    static void sort(int[] prices) {
        for (int end = prices.length - 1; end > 0; end--) {
            boolean swapped = false;
            // Move smaller prices towards the end of the unsorted portion.
            for (int index = 0; index < end; index++) {
                if (prices[index] < prices[index + 1]) {
                    int saved = prices[index];
                    prices[index] = prices[index + 1];
                    prices[index + 1] = saved;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        int[] prices = {45, 10, 20, 45, 5};
        sort(prices);
        assert Arrays.equals(prices, new int[]{45, 45, 20, 10, 5});
        System.out.println(Arrays.toString(prices));
    }
}
