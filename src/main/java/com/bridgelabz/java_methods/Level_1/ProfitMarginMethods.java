/*
 * Medium: Write methods to calculate profit and percentage gain or loss from
 * cost and selling price.
 */
package com.bridgelabz.java_methods.Level_1;

import java.util.Scanner;

public class ProfitMarginMethods {
    static double profit(double cost, double sellingPrice) {
        return sellingPrice - cost;
    }

    static double percentage(double cost, double sellingPrice) {
        if (cost <= 0 || sellingPrice < 0) {
            throw new IllegalArgumentException("Enter a positive cost and a nonnegative selling price");
        }
        // Use the original cost as the base for both profit and loss.
        return profit(cost, sellingPrice) / cost * 100;
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter cost and selling price: ");
            double cost = input.nextDouble();
            double selling = input.nextDouble();
            System.out.printf("Difference: %.2f, change: %.2f%%%n", profit(cost, selling), percentage(cost, selling));
            assert Math.abs(percentage(100, 80) + 20) < 0.01;
        }
    }
}
