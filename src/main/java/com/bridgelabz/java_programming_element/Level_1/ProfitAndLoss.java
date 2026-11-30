/*
 * Compares cost and selling price to calculate profit or loss and the
 * percentage change.
 */
package com.bridgelabz.java_programming_element.Level_1;

public class ProfitAndLoss {
    public static void main(String[] args){
        // Run the sample and display the result at the command line.
        double costPrice=129;
        double sellingPrice=191;
        // Subtract the cost price from the selling price to find the profit.
        double profit=sellingPrice-costPrice;
        // Divide profit by the original cost and scale the result to a percentage.
        double profitPercentage=(profit/costPrice)*100;
        System.out.println("The Cost Price is INR "+costPrice+" and Selling Price is INR "+sellingPrice+"\nThe profit is INR "+profit+" and the Profit Percentage is "+profitPercentage);
    }
}
