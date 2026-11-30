/*
 * Medium: Write a triangle classification method and use JUnit to test equal
 * sides and invalid side lengths.
 */
package com.bridgelabz.java_junit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class TriangleClassificationTest {
    static String type(int a, int b, int c) {
        // A valid triangle needs positive sides and a strict triangle inequality.
        if (a < 1 || b < 1 || c < 1 || a + (long) b <= c || a + (long) c <= b || b + (long) c <= a) {
            return "Invalid";
        }
        if (a == b && b == c) {
            return "Equilateral";
        }
        return a == b || b == c || a == c ? "Isosceles" : "Scalene";
    }

    @Test
    void classifiesValidTriangles() {
        // Exercise classifies valid triangles and check the expected outcome.
        Assertions.assertEquals("Equilateral", type(4, 4, 4));
        Assertions.assertEquals("Isosceles", type(5, 5, 3));
        Assertions.assertEquals("Scalene", type(3, 4, 5));
    }

    @Test
    void rejectsSidesThatCannotFormATriangle() {
        // Check that the code rejects sides that cannot form a triangle.
        Assertions.assertEquals("Invalid", type(1, 2, 3));
        Assertions.assertEquals("Invalid", type(-1, 2, 2));
    }
}
