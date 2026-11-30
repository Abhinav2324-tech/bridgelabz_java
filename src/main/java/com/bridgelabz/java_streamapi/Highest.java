/*
 * Uses a stream to select the student with the highest mark.
 */
package com.bridgelabz.java_streamapi;
import java.util.*;

class Student {

    String name;
    int marks;

    Student(String name, int marks) {
        // Store the values needed by the student.
        this.name = name;
        this.marks = marks;
    }
}

public class Highest {
    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        List<Student> students = Arrays.asList(
                new Student("Rahul", 85),
                new Student("Priya", 95),
                new Student("Amit", 78),
                new Student("Sneha", 90)
        );

        Student topper = students.stream()
                .max(Comparator.comparingInt(s -> s.marks))
                .orElse(null);

        if (topper != null) {
            System.out.println(topper.name + " " + topper.marks);
        }
    }
}