/*
 * Exercises calculator with sample inputs and checks the expected results.
 */
package com.bridgelabz.java_junit;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calculator;

    @BeforeAll
    static void beforeAll() {
        // Run this setup once before the class's test cases.
        System.out.println("Testing started");
    }

    @BeforeEach
    void beforeEach() {
        // Prepare the fixture before each test case runs.
        calculator = new Calculator();
        System.out.println("Calculator object created");
    }

    @Test
    void testAddition() {

        // Exercise addition and check the expected outcome.
        int result = calculator.add(10, 5);

        assertEquals(15, result);
    }

    @Test
    void testSubtraction() {

        // Exercise subtraction and check the expected outcome.
        int result = calculator.subtract(10, 5);

        assertEquals(5, result);
    }

    @Test
    void testMultiplication() {

        // Exercise multiplication and check the expected outcome.
        int result = calculator.multiply(10, 5);

        assertEquals(50, result);
    }

    @Test
    void testDivision() {

        // Exercise division and check the expected outcome.
        int result = calculator.divide(10, 5);

        assertEquals(2, result);
    }

    @Test
    void testDivisionByZero() {

        // Check that dividing by zero raises an arithmetic exception.
        assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(10, 0)
        );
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