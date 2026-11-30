/*
 * Medium: Store five subject marks per student. Print each total, average and
 * grade, and find the highest average among five students.
 */
package com.bridgelabz.class_and_objects.Level_1;

public class StudentResultManagement {
    static class Student {
        final String name;
        private final int[] marks;

        Student(String name, int... marks) {
            // Store the values needed by the student.
            if (marks.length != 5) {
                throw new IllegalArgumentException("Exactly five marks are required");
            }
            // Visit each mark in the marks.
            for (int mark : marks) {
                if (mark < 0 || mark > 100) {
                    throw new IllegalArgumentException("Marks must be between 0 and 100");
                }
            }
            this.name = name;
            this.marks = marks.clone();
        }

        int total() {
            int sum = 0;
            // Add each subject mark to the student's total.
            for (int mark : marks) {
                sum += mark;
            }
            return sum;
        }

        double average() {
            return total() / 5.0;
        }

        String grade() {
            double average = average();
            if (average >= 85) {
                return "A";
            }
            if (average >= 70) {
                return "B";
            }
            return average >= 50 ? "C" : "D";
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Student[] students = {
                new Student("Anu", 80, 88, 91, 85, 90),
                new Student("Mira", 90, 95, 94, 89, 92),
                new Student("Ravi", 55, 60, 65, 59, 68),
                new Student("Neha", 75, 78, 82, 85, 81),
                new Student("Kabir", 70, 72, 68, 74, 76)
        };
        Student topper = students[0];
        // Visit each student in the students.
        for (Student student : students) {
            System.out.printf("%s: %d, %.1f%%, grade %s%n",
                    student.name, student.total(), student.average(), student.grade());
            if (student.average() > topper.average()) {
                topper = student;
            }
        }
        assert topper.name.equals("Mira");
        System.out.println("Topper: " + topper.name);
    }
}
