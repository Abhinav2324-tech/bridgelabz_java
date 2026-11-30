/*
 * Medium: Use a static final seat limit shared by course objects and a
 * private enrollment count unique to each course.
 */
package com.bridgelabz.java_keywords;

public class CourseSeatLimit {
    private static final int LIMIT = 30;
    private final String name;
    private int enrolled;

    CourseSeatLimit(String name) {
        // Store the values needed by the course seat limit.
        this.name = name;
    }

    boolean add(int students) {
        // Compare with the available seats before changing this course's count.
        if (students < 1 || students > LIMIT - enrolled) {
            return false;
        }
        enrolled += students;
        return true;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var java = new CourseSeatLimit("Java");
        var sql = new CourseSeatLimit("SQL");
        boolean added = java.add(28);
        boolean refused = java.add(3);
        sql.add(3);
        assert added && !refused && java.enrolled == 28 && sql.enrolled == 3;
        System.out.println(java.name + ": " + java.enrolled + "/" + LIMIT);
    }
}
