/*
 * Medium: Calculate gross and net salary using an allowance and tax rate.
 * Count the employees and find the employee with the highest net salary.
 */
package com.bridgelabz.class_and_objects.Level_1;

public class EmployeePayroll {
    static class Employee {
        static int count;
        final String name;
        final int basicPay;
        final int allowancePercent;
        final int taxPercent;

        Employee(String name, int basicPay, int allowancePercent, int taxPercent) {
            // Store the values needed by the employee.
            if (basicPay < 0 || allowancePercent < 0 || taxPercent < 0 || taxPercent > 100) {
                throw new IllegalArgumentException("Invalid salary details");
            }
            this.name = name;
            this.basicPay = basicPay;
            this.allowancePercent = allowancePercent;
            this.taxPercent = taxPercent;
            count++;
        }

        double gross() {
            return basicPay * (1 + allowancePercent / 100.0);
        }

        double net() {
            // Apply the tax to gross salary after adding the allowance.
            return gross() * (100 - taxPercent) / 100;
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Employee[] staff = {new Employee("Anu", 28000, 10, 5),
                new Employee("Ravi", 31000, 15, 5), new Employee("Mira", 30000, 10, 8)};
        Employee highest = staff[0];
        // Visit each employee in the staff.
        for (Employee employee : staff) {
            System.out.printf("%s: gross %.2f, net %.2f%n", employee.name, employee.gross(), employee.net());
            if (employee.net() > highest.net()) {
                highest = employee;
            }
        }
        assert Employee.count == 3 && highest.name.equals("Ravi");
        System.out.println("Highest net pay: " + highest.name);
    }
}
