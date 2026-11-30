/*
 * Medium: Use linear search on an unordered array of students. Return the
 * name for a roll number or display when it is missing.
 */
package com.bridgelabz.java_searching;

public class SearchStudentByRollNumber {
    static class Student {
        final int rollNumber;
        final String name;

        Student(int rollNumber, String name) {
            // Store the values needed by the student.
            this.rollNumber = rollNumber;
            this.name = name;
        }
    }

    static Student find(Student[] students, int rollNumber) {
        // Compare each student in order until the requested roll number is found.
        for (Student student : students) {
            if (student.rollNumber == rollNumber) {
                return student;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Student[] students = {new Student(12, "Anu"), new Student(5, "Ravi"), new Student(7, "Mira")};
        Student found = find(students, 7);
        assert found.name.equals("Mira") && find(students, 3) == null;
        System.out.println(found == null ? "Student not found" : found.name);
    }
}
