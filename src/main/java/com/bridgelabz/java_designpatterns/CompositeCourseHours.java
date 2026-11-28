/*
 * Medium: Use the Composite pattern to sum lesson durations through
 * arbitrarily nested course modules. Store each module's children as a
 * snapshot.
 */
package com.bridgelabz.java_designpatterns;

import java.util.List;

public class CompositeCourseHours {
    interface CoursePart {
        long minutes();
    }

    record Lesson(int duration) implements CoursePart {
        Lesson {
            if (duration < 0) {
                throw new IllegalArgumentException("Duration must be nonnegative");
            }
        }

        public long minutes() {
            return duration;
        }
    }

    record Module(List<CoursePart> parts) implements CoursePart {
        Module {
            parts = List.copyOf(parts);
        }

        public long minutes() {
            long total = 0;
            // Leaves and nested modules share the same duration operation.
            for (CoursePart part : parts) {
                total = Math.addExact(total, part.minutes());
            }
            return total;
        }
    }

    public static void main(String[] args) {
        CoursePart course = new Module(List.of(new Lesson(25),
                new Module(List.of(new Lesson(10), new Lesson(15)))));
        assert course.minutes() == 50 && new Module(List.of()).minutes() == 0;
        System.out.println(course.minutes());
    }
}
