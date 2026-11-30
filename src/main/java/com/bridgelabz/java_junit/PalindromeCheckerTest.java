/*
 * Exercises palindrome checker with sample inputs and checks the expected
 * results.
 */
package com.bridgelabz.java_junit;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeCheckerTest {

    PalindromeChecker palindromeChecker;

    @BeforeAll
    static void beforeAll() {
        // Run this setup once before the class's test cases.
        System.out.println("Palindrome testing started");
    }

    @BeforeEach
    void beforeEach() {
        // Prepare the fixture before each test case runs.
        palindromeChecker = new PalindromeChecker();
        System.out.println("PalindromeChecker object created");
    }

    @Test
    void testPalindromeWord() {

        // Exercise palindrome word and check the expected outcome.
        boolean result = palindromeChecker.isPalindrome("madam");

        assertTrue(result);
    }

    @Test
    void testNonPalindromeWord() {

        // Exercise non palindrome word and check the expected outcome.
        boolean result = palindromeChecker.isPalindrome("hello");

        assertFalse(result);
    }

    @Test
    void testSingleCharacter() {

        // Exercise single character and check the expected outcome.
        boolean result = palindromeChecker.isPalindrome("a");

        assertTrue(result);
    }

    @Test
    void testAnotherPalindrome() {

        // Exercise another palindrome and check the expected outcome.
        boolean result = palindromeChecker.isPalindrome("level");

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
        System.out.println("All palindrome tests completed");
    }
}