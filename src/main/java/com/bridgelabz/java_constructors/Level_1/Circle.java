/*
 * Represents a circle with a radius and calculates its measurements.
 */
package com.bridgelabz.java_constructors.Level_1;
/*
This program creates a Circle class with radius as an attribute.
It uses constructor chaining to initialize the radius using
a default value and a user-provided value.
*/

import java.util.Scanner;

public class Circle {

    private double radius;

    public Circle() {
        // Store the values needed by the circle.
        this(1.0);
    }

    public Circle(double radius) {
        // Store the values needed by the circle.
        this.radius = radius;
    }

    public void displayDetails() {
        // Print the fields that describe the current object.
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + Math.PI * radius * radius);
    }

    public static void main(String[] args) {

        // Open the console input used by this example.
        Scanner input = new Scanner(System.in);

        Circle circle1 = new Circle();

        System.out.println("Default Circle:");
        circle1.displayDetails();

        System.out.println("Enter radius:");
        double radius = input.nextDouble();

        Circle circle2 = new Circle(radius);

        System.out.println("User Provided Circle:");
        circle2.displayDetails();

        input.close();
    }
}