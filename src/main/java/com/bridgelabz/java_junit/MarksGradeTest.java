/*
 * Medium: Write a grade method for marks from zero to 100 and test grading
 * thresholds and invalid values with JUnit.
 */
package com.bridgelabz.java_junit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MarksGradeTest {
    static String grade(int mark) {
        // Exercise grade and check the expected outcome.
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
        // Exercise checks the grade boundaries and check the expected outcome.
        Assertions.assertEquals("Fail", grade(49));
        Assertions.assertEquals("Pass", grade(50));
        Assertions.assertEquals("A", grade(80));
    }

    @Test
    void rejectsMarksOutsideRange() {
        // Check that the code rejects marks outside range.
        Assertions.assertThrows(IllegalArgumentException.class, () -> grade(101));
    }
}
