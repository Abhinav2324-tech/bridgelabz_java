/*
 * Medium: Use methods to calculate an average and assign a grade for three
 * test marks. Show whether the average meets a passing level of 50.
 */
package com.bridgelabz.java_methods.Level_2;

import java.util.Scanner;

public class GradeReportMethods {
    static double average(int first, int second, int third) {
        // Validate all three marks and divide their total by three.
        int total = 0;
        for (int mark : new int[]{first, second, third}) {
            if (mark < 0 || mark > 100) {
                throw new IllegalArgumentException("Marks must be 0 through 100");
            }
            total += mark;
        }
        return total / 3.0;
    }

    static String grade(double mark) {
        // Check the thresholds from highest to lowest.
        if (mark >= 80) {
            return "A";
        }
        if (mark >= 65) {
            return "B";
        }
        return mark >= 50 ? "C" : "Fail";
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter three marks: ");
            double result = average(input.nextInt(), input.nextInt(), input.nextInt());
            System.out.printf("Average: %.2f, grade: %s%n", result, grade(result));
            assert grade(50).equals("C") && grade(49).equals("Fail");
        }
    }
}
