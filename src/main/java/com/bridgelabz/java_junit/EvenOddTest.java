/*
 * Exercises even odd with sample inputs and checks the expected results.
 */
package com.bridgelabz.java_junit;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class EvenOddTest {

    EvenOdd evenOdd;

    @BeforeAll
    static void beforeAll() {
        // Run this setup once before the class's test cases.
        System.out.println("Even/Odd testing started");
    }

    @BeforeEach
    void beforeEach() {
        // Prepare the fixture before each test case runs.
        evenOdd = new EvenOdd();
        System.out.println("EvenOdd object created");
    }

    @Test
    void testEvenNumber() {

        // Exercise even number and check the expected outcome.
        boolean result = evenOdd.isEven(10);

        assertTrue(result);
    }

    @Test
    void testOddNumber() {

        // Exercise odd number and check the expected outcome.
        boolean result = evenOdd.isOdd(7);

        assertTrue(result);
    }

    @Test
    void testZeroIsEven() {

        // Exercise zero is even and check the expected outcome.
        boolean result = evenOdd.isEven(0);

        assertTrue(result);
    }

    @Test
    void testNegativeOddNumber() {

        // Exercise negative odd number and check the expected outcome.
        boolean result = evenOdd.isOdd(-5);

        assertTrue(result);
    }

    @AfterEach
    void afterEach() {
        // Run this cleanup or reporting step after each test case.
        System.out.println("Test completed");
    }

    @AfterAll
    static void afterAll() {
        // Run the final reporting or cleanup after the test class completes.
        System.out.println("All Even/Odd tests completed");
    }
}