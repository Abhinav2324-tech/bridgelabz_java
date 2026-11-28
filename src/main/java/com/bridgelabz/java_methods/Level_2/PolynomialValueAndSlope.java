/*
 * Medium: Evaluate a polynomial and its derivative at x using Horner's
 * method. Supply coefficients from highest to lowest degree.
 */
package com.bridgelabz.java_methods.Level_2;

public class PolynomialValueAndSlope {
    static double value(double[] coefficients, double x) {
        double result = 0;
        // Fold the next coefficient into the already evaluated higher-degree terms.
        for (double coefficient : coefficients) {
            result = result * x + coefficient;
        }
        return result;
    }

    static double slope(double[] coefficients, double x) {
        double[] derivative = new double[Math.max(0, coefficients.length - 1)];
        for (int index = 0; index < derivative.length; index++) {
            derivative[index] = coefficients[index] * (derivative.length - index);
        }
        return value(derivative, x);
    }

    public static void main(String[] args) {
        double[] coefficients = {2, -3, 4};
        assert value(coefficients, 3) == 13 && slope(coefficients, 3) == 9;
        assert slope(new double[]{5}, 3) == 0;
        System.out.println(slope(coefficients, 3));
    }
}
