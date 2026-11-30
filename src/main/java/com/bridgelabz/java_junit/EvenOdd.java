/*
 * Separates or checks integers according to whether they are even or odd.
 */
package com.bridgelabz.java_junit;

public class EvenOdd {

    // This signature is part of the contract implemented by the application layer.
    public boolean isEven(int number) {
        return number % 2 == 0;
    }

    public boolean isOdd(int number) {
        return number % 2 != 0;
    }
}