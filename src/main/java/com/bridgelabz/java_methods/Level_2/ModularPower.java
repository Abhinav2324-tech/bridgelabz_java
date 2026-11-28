/*
 * Medium: Calculate a nonnegative integer power modulo a positive integer by
 * repeated squaring, without building the full power.
 */
package com.bridgelabz.java_methods.Level_2;

public class ModularPower {
    static int power(int base, int exponent, int modulus) {
        if (exponent < 0 || modulus <= 0) {
            throw new IllegalArgumentException("Invalid exponent or modulus");
        }
        long factor = Math.floorMod(base, modulus);
        long result = 1 % modulus;
        // The low bit selects the current power, then squaring doubles that power.
        while (exponent != 0) {
            if ((exponent & 1) == 1) {
                result = multiply(result, factor, modulus);
            }
            factor = multiply(factor, factor, modulus);
            exponent >>>= 1;
        }
        return (int) result;
    }

    private static long multiply(long first, long second, int modulus) {
        return first * second % modulus;
    }

    public static void main(String[] args) {
        int result = power(-2, 5, 7);
        assert result == 3 && power(15, 0, 1) == 0;
        System.out.println(result);
    }
}
