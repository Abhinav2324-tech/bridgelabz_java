/*
 * Uses lambdas to supply different arithmetic operations through one
 * interface.
 */
package com.bridgelabz.java_lambdas;

@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

public class Operation {
    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        Calculator add = (a, b) -> a + b;
        Calculator sub = (a, b) -> a - b;
        Calculator mul = (a, b) -> a * b;
        Calculator div = (a, b) -> a / b;

        System.out.println(add.calculate(20, 10));
        System.out.println(sub.calculate(20, 10));
        System.out.println(mul.calculate(20, 10));
        System.out.println(div.calculate(20, 10));
    }
}