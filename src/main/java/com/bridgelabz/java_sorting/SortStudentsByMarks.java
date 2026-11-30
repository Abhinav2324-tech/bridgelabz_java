/*
 * Medium: Sort students by marks from highest to lowest using an array
 * comparator. Use alphabetical name order when marks tie.
 */
package com.bridgelabz.java_sorting;

import java.util.Arrays;

public class SortStudentsByMarks {
    static class Student {
        final String name;
        final int marks;

        Student(String name, int marks) {
            // Store the values needed by the student.
            this.name = name;
            this.marks = marks;
        }
    }

    static void sort(Student[] students) {
        // Compare marks first, then use the name only when the marks match.
        Arrays.sort(students, (first, second) -> {
            int marks = Integer.compare(second.marks, first.marks);
            return marks == 0 ? first.name.compareTo(second.name) : marks;
        });
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Student[] students = {new Student("Ravi", 90), new Student("Anu", 90), new Student("Mira", 80)};
        sort(students);
        assert students[0].name.equals("Anu") && students[2].name.equals("Mira");
        // Visit each student in the students.
        for (Student student : students) {
            System.out.println(student.name + ": " + student.marks);
        }
    }
}
