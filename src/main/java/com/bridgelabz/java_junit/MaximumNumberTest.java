/*
 * Exercises maximum number with sample inputs and checks the expected
 * results.
 */
package com.bridgelabz.java_junit;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class MaximumNumberTest {

    MaximumNumber maximumNumber;

    @BeforeAll
    static void beforeAll() {
        // Run this setup once before the class's test cases.
        System.out.println("Maximum number testing started");
    }

    @BeforeEach
    void beforeEach() {
        // Prepare the fixture before each test case runs.
        maximumNumber = new MaximumNumber();
        System.out.println("MaximumNumber object created");
    }

    @Test
    void testFirstNumberIsMaximum() {

        // Exercise first number is maximum and check the expected outcome.
        int result = maximumNumber.findMaximum(30, 20, 10);

        assertEquals(30, result);
    }

    @Test
    void testSecondNumberIsMaximum() {

        // Exercise second number is maximum and check the expected outcome.
        int result = maximumNumber.findMaximum(10, 40, 20);

        assertEquals(40, result);
    }

    @Test
    void testThirdNumberIsMaximum() {

        // Exercise third number is maximum and check the expected outcome.
        int result = maximumNumber.findMaximum(10, 20, 50);

        assertEquals(50, result);
    }

    @Test
    void testEqualMaximumNumbers() {

        // Exercise equal maximum numbers and check the expected outcome.
        int result = maximumNumber.findMaximum(25, 25, 10);

        assertEquals(25, result);
    }

    @AfterEach
    void afterEach() {
        // Run this cleanup or reporting step after each test case.
        System.out.println("Test completed");
    }

    @AfterAll
    static void afterAll() {
        // Run the final reporting or cleanup after the test class completes.
        System.out.println("All tests completed");
    }
}