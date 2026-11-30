/*
 * Demonstrates how division by zero is handled.
 */
package com.bridgelabz.java_junit;

public class Test {
    static void divide(int a, int b) {

        // Exercise divide and check the expected outcome.
        if (b == 0) {
            throw new ArithmeticException("Division by zero not possible");
        }
        int result = a / b;
        System.out.println(result);
    }

    public static void main(String[] args) {
        // Exercise main and check the expected outcome.
        try {
            divide(10, 0);
        } catch (Exception e) {
            System.out.println(e.getMessage());

        }
    }
}