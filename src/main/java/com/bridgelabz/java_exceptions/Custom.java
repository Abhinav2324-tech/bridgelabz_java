/*
 * Demonstrates throwing and catching an application-specific exception.
 */
package com.bridgelabz.java_exceptions;

import java.util.Scanner;

// Custom Exception
class InvalidAgeException extends Exception {

    public InvalidAgeException(String message) {
        // Store the values needed by the invalid age exception.
        super(message);
    }
}

public class Custom {

    // Method that validates age
    public static void validateAge(int age) throws InvalidAgeException {

        // Check the age before continuing.
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above");
        }

        System.out.println("Access granted!");
    }

    public static void main(String[] args) {

        // Open the console input used by this example.
        Scanner input = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = input.nextInt();

        try {
            validateAge(age);

        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }

        input.close();
    }
}
