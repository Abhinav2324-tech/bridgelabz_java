/*
 * Demonstrates validating a banking operation and reporting invalid
 * requests.
 */
package com.bridgelabz.java_exceptions;

class InsufficientBalanceException extends Exception {

    public InsufficientBalanceException(String message) {
        // Store the values needed by the insufficient balance exception.
        super(message);
    }
}

class BankAccount {

    double balance;

    BankAccount(double balance) {
        // Store the values needed by the bank account.
        this.balance = balance;
    }

    public void withdraw(double amount)
            throws InsufficientBalanceException {

        // Reject the invalid input before it reaches the calculation.
        if (amount < 0) {
            throw new IllegalArgumentException("Invalid amount!");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance!");
        }

        balance = balance - amount;

        System.out.println(
                "Withdrawal successful, new balance: " + balance
        );
    }
}

public class Bank {

    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        BankAccount account = new BankAccount(5000);

        try {

            account.withdraw(2000);

        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}