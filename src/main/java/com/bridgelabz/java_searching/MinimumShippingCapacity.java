/*
 * Medium: Find the least capacity that ships ordered positive-weight packages
 * within a given number of days. Binary-search feasible capacities.
 */
package com.bridgelabz.java_searching;

public class MinimumShippingCapacity {
    static long capacity(int[] weights, int days) {
        if (days < 1) {
            throw new IllegalArgumentException("Days must be positive");
        }
        long low = 0, high = 0;
        for (int weight : weights) {
            if (weight <= 0) {
                throw new IllegalArgumentException("Weights must be positive");
            }
            low = Math.max(low, weight);
            high += weight;
        }
        // A feasible capacity makes every larger capacity feasible too.
        while (low < high) {
            long guess = low + (high - low) / 2;
            if (neededDays(weights, guess) <= days) {
                high = guess;
            } else {
                low = guess + 1;
            }
        }
        return low;
    }

    private static int neededDays(int[] weights, long capacity) {
        int days = 1;
        long load = 0;
        for (int weight : weights) {
            if (load + weight > capacity) {
                days++;
                load = 0;
            }
            load += weight;
        }
        return days;
    }

    public static void main(String[] args) {
        long result = capacity(new int[]{3, 2, 2, 4, 1, 4}, 3);
        assert result == 6 && capacity(new int[]{3, 7}, 1) == 10;
        System.out.println(result);
    }
}
