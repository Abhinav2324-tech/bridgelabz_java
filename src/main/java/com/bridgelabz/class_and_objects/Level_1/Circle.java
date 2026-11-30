/*
 * Represents a circle with a radius and calculates its measurements.
 */
package com.bridgelabz.class_and_objects.Level_1;
import java.util.Scanner;

public class Circle {
    double radius;
    public Circle(double radius){
        // Store the values needed by the circle.
        this.radius=radius;
    }
    public double calculateArea(){
        // Use the supplied values to calculate the area.
        return Math.PI*radius*radius;
    }
    public double calculateCircumference(){
        // Use the supplied values to calculate the circumference.
        return 2*Math.PI*radius;
    }
    public void displayDetails(){
        // Print the fields that describe the current object.
        System.out.println("Radius of the circle is:"+radius);
        System.out.println("The area of the circle is:"+calculateArea());
        System.out.println("The circumference of the circle is:"+calculateCircumference());
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the radius of the circle:");
        double radius=input.nextDouble();
        Circle circle=new Circle(radius);
        circle.displayDetails();
        input.close();
    }
}
