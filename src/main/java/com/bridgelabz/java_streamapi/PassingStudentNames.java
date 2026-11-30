/*
 * Medium: Filter student objects with a stream. Print the names of passing
 * students in alphabetical order.
 */
package com.bridgelabz.java_streamapi;

import java.util.List;

public class PassingStudentNames {
    static class Student {
        final String name;
        final int mark;

        Student(String name, int mark) {
            // Store the values needed by the student.
            this.name = name;
            this.mark = mark;
        }
    }

    static List<String> passing(List<Student> students, int minimum) {
        // Filter by marks before keeping just the names.
        return students.stream().filter(student -> student.mark >= minimum)
                .map(student -> student.name).sorted().toList();
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = passing(List.of(new Student("Ravi", 80), new Student("Anu", 50), new Student("Mira", 49)), 50);
        assert result.equals(List.of("Anu", "Ravi"));
        System.out.println(result);
    }
}
