/*
 * Medium: Model a many-to-many course enrollment with an association record.
 * Enforce seat limits and rank waitlisted students in arrival order.
 */
package com.bridgelabz.java_objectmodelling;

import java.util.ArrayDeque;
import java.util.LinkedHashSet;
import java.util.Queue;
import java.util.Set;

public class CourseEnrollmentAssociation {
    record Student(String id) {}
    record Enrollment(Student student, String course) {}

    private final String course;
    private final int seats;
    private final Set<Enrollment> active = new LinkedHashSet<>();
    private final Queue<Enrollment> waitlist = new ArrayDeque<>();

    CourseEnrollmentAssociation(String course, int seats) {
        if (course.isBlank() || seats < 1) {
            throw new IllegalArgumentException("Expected a course and positive capacity");
        }
        this.course = course;
        this.seats = seats;
    }

    void request(Student student) {
        var enrollment = new Enrollment(student, course);
        if (active.contains(enrollment) || waitlist.contains(enrollment)) {
            return;
        }
        if (active.size() == seats) {
            waitlist.add(enrollment);
        } else {
            active.add(enrollment);
        }
    }

    boolean cancel(Student student) {
        var enrollment = new Enrollment(student, course);
        if (!active.remove(enrollment)) {
            return waitlist.remove(enrollment);
        }
        // An open seat goes to the first remaining waitlist association.
        if (!waitlist.isEmpty()) {
            active.add(waitlist.remove());
        }
        return true;
    }

    public static void main(String[] args) {
        var course = new CourseEnrollmentAssociation("Java", 1);
        var first = new Student("A");
        var second = new Student("B");
        course.request(first);
        course.request(second);
        course.request(second);
        boolean canceled = course.cancel(first);
        assert canceled && course.active.equals(Set.of(new Enrollment(second, "Java"))) && course.waitlist.isEmpty();
        System.out.println(course.active);
    }
}
