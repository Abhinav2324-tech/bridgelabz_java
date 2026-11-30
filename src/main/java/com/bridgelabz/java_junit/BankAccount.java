/*
 * Represents an account balance and the banking operations offered by the
 * exercise.
 */
package com.bridgelabz.java_junit;

public class BankAccount {
    private double balance;
    public BankAccount(double balance){
        // Store the values needed by the bank account.
        this.balance=balance;
    }
   public void deposit(double amount){
        // Reject the invalid input before it reaches the calculation.
        if(amount<=0){
            throw new IllegalArgumentException("Invalid deposit amount");
        }
        balance=amount+balance;
   }
   public void withdraw(double amount){
        // Reject the invalid input before it reaches the calculation.
        if(amount<=0){
            throw new IllegalArgumentException("Invalid withdraw amount");
        }
        if(amount>balance){
            throw new IllegalArgumentException("Insufficient balance");
        }
        balance=balance-amount;
   }
   public double getBalance(){
        return balance;
   }
}
