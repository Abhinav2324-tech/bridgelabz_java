/*
 * Stores player heights in an array and summarizes the team's measurements.
 */
package com.bridgelabz.java_methods.Level_3;

public class FootballTeam {
    public int findSum(int[] heights) {
        int sum = 0;
        // Add each qualifying value to the running total.
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }
        return sum;
    }

    public double findMean(int[] heights) {
        // Look up the sum used by this operation.
        double mean = (double) findSum(heights) / heights.length;
        return mean;
    }

    public int findShortest(int[] heights) {
        // Search the supplied values for the shortest.
        int shortest = heights[0];
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] < shortest) {
                shortest = heights[i];
            }
        }
        return shortest;
    }

    public int findTallest(int[] heights) {
        // Search the supplied values for the tallest.
        int tallest = heights[0];
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > tallest) {
                tallest = heights[i];
            }
        }
        return tallest;
    }

    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        int[] heights = new int[11];
        for (int i = 0; i < heights.length; i++) {
            heights[i] = 150 + (int) (Math.random() * 101);
        }
        FootballTeam obj = new FootballTeam();
        int sum = obj.findSum(heights);
        double mean = obj.findMean(heights);
        int shortest = obj.findShortest(heights);
        int tallest = obj.findTallest(heights);
        System.out.println("The heights of the players are:");
        for (int i = 0; i < heights.length; i++) {
            System.out.println("Payer " + (i + 1) + ":" + heights[i] + " cm");
        }
        System.out.println("The sum of player heights is: " + sum);
        System.out.println("The mean of player heights is: " + mean);
        System.out.println("The shortest player is: " + shortest);
        System.out.println("The tallest palyer is: " + tallest);
    }
}