/*
 * Exercises bank account with sample inputs and checks the expected results.
 */
package com.bridgelabz.java_junit;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;
public class BankAccountTest {
    BankAccount bank;

    @BeforeAll
    static void beforeAll(){
        // Run this setup once before the class's test cases.
        System.out.println("Testing started");
    }
    @BeforeEach
    void setup(){
        // Prepare the fixture before each test case runs.
        bank=new BankAccount(1000);
    }
    @Test
    void testValidDeposit(){
        // Exercise valid deposit and check the expected outcome.
        assertDoesNotThrow(()->bank.deposit(-100));
        assertEquals(1500,bank.getBalance());
    }
    @Test
    void testInvalidDeposit(){
        // Exercise invalid deposit and check the expected outcome.
        IllegalArgumentException exception=assertThrows(IllegalArgumentException.class,()->bank.deposit(-200));
        assertEquals("Invalid deposit amount",exception.getMessage());
    }
    @Test
    void testValidWithdraw(){
        // Exercise valid withdraw and check the expected outcome.
        assertDoesNotThrow(()->bank.withdraw(500));
        assertEquals(500,bank.getBalance());
    }
    @Test
    void testInvalidWithdraw(){
        // Exercise invalid withdraw and check the expected outcome.
        IllegalArgumentException exception=assertThrows(IllegalArgumentException.class,
                ()->bank.withdraw(-200));
        assertEquals("Invalid withdraw amount",exception.getMessage());
    }
    @Test
    void testInsufficientBalance(){
        // Exercise insufficient balance and check the expected outcome.
        IllegalArgumentException exception=assertThrows(IllegalArgumentException.class,
                ()->bank.withdraw(1500));
        assertEquals("Insufficient balance",exception.getMessage());
    }
    @AfterEach
    void afterEach() {
        // Run this cleanup or reporting step after each test case.
        System.out.println("Test completed");
    }

    @AfterAll
    static void afterAll() {
        // Run the final reporting or cleanup after the test class completes.
        System.out.println("All BankAccount tests completed");
    }
}
