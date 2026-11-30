/*
 * Exercises string service with sample inputs and checks the expected
 * results.
 */
package com.bridgelabz.java_junit;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class StringServiceTest {

    StringService stringService;

    @BeforeAll
    static void beforeAll() {
        // Run this setup once before the class's test cases.
        System.out.println("StringService testing started");
    }

    @BeforeEach
    void beforeEach() {
        // Prepare the fixture before each test case runs.
        stringService = new StringService();
        System.out.println("StringService object created");
    }

    @Test
    void testToUpperCase() {

        // Exercise to upper case and check the expected outcome.
        String result = stringService.toUpperCase("hello");

        assertEquals("HELLO", result);
    }

    @Test
    void testStringLength() {

        // Exercise string length and check the expected outcome.
        int result = stringService.getLength("hello");

        assertEquals(5, result);
    }

    @Test
    void testReverseString() {

        // Exercise reverse string and check the expected outcome.
        String result = stringService.reverse("java");

        assertEquals("avaj", result);
    }

    @Test
    void testNullInput() {

        // Exercise null input and check the expected outcome.
        assertThrows(
                IllegalArgumentException.class,
                () -> stringService.toUpperCase(null)
        );
    }

    @Test
    void testEmptyString() {

        // Exercise empty string and check the expected outcome.
        int result = stringService.getLength("");

        assertEquals(0, result);
    }

    @AfterEach
    void afterEach() {
        // Run this cleanup or reporting step after each test case.
        System.out.println("Test completed");
    }

    @AfterAll
    static void afterAll() {
        // Run the final reporting or cleanup after the test class completes.
        System.out.println("All StringService tests completed");
    }
}