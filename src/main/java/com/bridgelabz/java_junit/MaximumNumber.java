/*
 * Finds the maximum of the numeric inputs.
 */
package com.bridgelabz.java_junit;

public class MaximumNumber {

    // This signature is part of the contract implemented by the application layer.
    public int findMaximum(int a, int b, int c) {

        if (a >= b && a >= c) {
            return a;
        } else if (b >= a && b >= c) {
            return b;
        } else {
            return c;
        }
    }
}