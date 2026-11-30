/*
 * Calculates the arithmetic average of the supplied values.
 */
package com.bridgelabz.java_programming_element.Level_1;

public class Average {
    public static void main(String[] args){
        // Run the sample and display the result at the command line.
        int math=94;
        int physics=95;
        int chemistry=96;
        // Divide the combined total by the number of values to get the average.
        double average=(math+physics+chemistry)/3.0;
        System.out.println("Sam’s average mark in PCM is:"+average);
    }
}
