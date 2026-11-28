/*
 * Medium: Write a grade method for marks from zero to 100 and test grading
 * thresholds and invalid values with JUnit.
 */
package com.bridgelabz.java_junit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MarksGradeTest {
    static String grade(int mark) {
        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException("Mark is outside the allowed range");
        }
        // Check the highest grade threshold first.
        if (mark >= 80) {
            return "A";
        }
        return mark >= 50 ? "Pass" : "Fail";
    }

    @Test
    void checksTheGradeBoundaries() {
        Assertions.assertEquals("Fail", grade(49));
        Assertions.assertEquals("Pass", grade(50));
        Assertions.assertEquals("A", grade(80));
    }

    @Test
    void rejectsMarksOutsideRange() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> grade(101));
    }
}
