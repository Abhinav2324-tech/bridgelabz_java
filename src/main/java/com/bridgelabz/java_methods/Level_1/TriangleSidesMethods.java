/*
 * Medium: Use separate methods to validate three integer sides and classify a
 * valid triangle as equilateral, isosceles or scalene.
 */
package com.bridgelabz.java_methods.Level_1;

import java.util.Scanner;

public class TriangleSidesMethods {
    static boolean valid(int a, int b, int c) {
        return a > 0 && b > 0 && c > 0 && a + (long) b > c
                && b + (long) c > a && a + (long) c > b;
    }

    static String classify(int a, int b, int c) {
        // Check validity before comparing the sides for a triangle type.
        if (!valid(a, b, c)) {
            return "Invalid";
        }
        if (a == b && b == c) {
            return "Equilateral";
        }
        return a == b || b == c || a == c ? "Isosceles" : "Scalene";
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter three side lengths: ");
            System.out.println(classify(input.nextInt(), input.nextInt(), input.nextInt()));
            assert classify(3, 3, 4).equals("Isosceles") && !valid(1, 2, 3);
        }
    }
}
