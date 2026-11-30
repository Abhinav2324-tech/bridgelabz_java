/*
 * Medium: Associate courses with existing student objects. Avoid duplicate
 * enrollments and print the number enrolled in each of two courses.
 */
package com.bridgelabz.java_objectmodelling;

import java.util.HashMap;
import java.util.Map;

public class CourseStudentAssociation {
    static class Student {
        final int id;

        Student(int id) {
            // Store the values needed by the student.
            this.id = id;
        }
    }

    static class Course {
        final String title;
        private final Map<Integer, Student> enrolled = new HashMap<>();

        Course(String title) {
            // Store the values needed by the course.
            this.title = title;
        }

        boolean enroll(Student student) {
            // A student ID can appear once per course and can also be enrolled elsewhere.
            return enrolled.putIfAbsent(student.id, student) == null;
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Student anu = new Student(1);
        Student ravi = new Student(2);
        Course java = new Course("Java");
        Course sql = new Course("SQL");
        java.enroll(anu);
        java.enroll(ravi);
        sql.enroll(anu);
        boolean duplicate = java.enroll(anu);
        assert !duplicate && java.enrolled.size() == 2 && sql.enrolled.size() == 1;
        System.out.println(java.title + ": " + java.enrolled.size());
        System.out.println(sql.title + ": " + sql.enrolled.size());
    }
}
