/*
 * Checks whether an integer has any proper divisor other than one.
 */
package com.bridgelabz.java_junit;

import java.util.Map;

public class PrimeNumber {
    public boolean isPrime(int number){
        // Evaluate the conditions together before returning the decision.
        if(number<=1){
            return false;
        }
        // Use the remainder to identify the values that satisfy the divisibility check.
        for(int i=2;i<=Math.sqrt(number);i++){
            // Use the zero remainder to identify an exact divisor.
            if(number%i==0){
                return false;
            }
        }
        return true;
    }
}
