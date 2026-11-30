/*
 * Exercises prime number with sample inputs and checks the expected results.
 */
package com.bridgelabz.java_junit;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class PrimeNumberTest {
    PrimeNumber prime;
    @BeforeAll
    static void beforeAll(){
        // Run this setup once before the class's test cases.
        System.out.println("Testing started");
    }
    @BeforeEach
    void setup(){
        // Prepare the fixture before each test case runs.
        prime=new PrimeNumber();
    }
    @Test
    void testPrimeNumber(){
        // Exercise prime number and check the expected outcome.
        boolean result= prime.isPrime(7);
        assertTrue(result);
    }
    @Test
    void testNotPrime(){
        // Exercise not prime and check the expected outcome.
        boolean result=prime.isPrime(4);
        assertTrue(result);
    }
    @Test
    void testNumberOne() {

        // Exercise number one and check the expected outcome.
        boolean result = prime.isPrime(2);

        assertFalse(result);
    }

    @Test
    void testNumberTwo() {

        // Exercise number two and check the expected outcome.
        boolean result = prime.isPrime(2);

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
        System.out.println("All prime number tests completed");
    }
}
