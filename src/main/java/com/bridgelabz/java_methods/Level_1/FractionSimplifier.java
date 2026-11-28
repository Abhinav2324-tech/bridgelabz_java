/*
 * Medium: Split fraction reduction into a greatest-common-divisor helper and
 * normalization method. Return a positive denominator even for negative
 * inputs.
 */
package com.bridgelabz.java_methods.Level_1;

public class FractionSimplifier {
    record Fraction(long numerator, long denominator) {}

    static Fraction simplify(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Denominator must not be zero");
        }
        long divisor = gcd(Math.abs((long) numerator), Math.abs((long) denominator));
        long sign = denominator < 0 ? -1 : 1;
        return new Fraction(sign * numerator / divisor, sign * denominator / divisor);
    }

    private static long gcd(long a, long b) {
        // Replace the pair by the divisor and remainder until the remainder is zero.
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    public static void main(String[] args) {
        assert simplify(0, -5).equals(new Fraction(0, 1));
        var result = simplify(24, -36);
        assert result.equals(new Fraction(-2, 3));
        System.out.println(result);
    }
}
