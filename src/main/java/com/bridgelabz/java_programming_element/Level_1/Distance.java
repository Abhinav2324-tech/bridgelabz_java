/*
 * Calculates and displays distances in the units used by the exercise.
 */
package com.bridgelabz.java_programming_element.Level_1;

public class Distance {
    public static void main(String[] args){
        // Run the sample and display the result at the command line.
        double kilometres=10.8;
        // Calculate the miles from the values prepared above.
        double miles=(kilometres)/1.6;
        System.out.println("The distance "+kilometres+"km in miles is:"+miles);
    }
}
