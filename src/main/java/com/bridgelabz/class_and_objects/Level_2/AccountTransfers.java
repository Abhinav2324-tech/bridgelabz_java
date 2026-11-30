/*
 * Medium: Deposit, withdraw and transfer whole currency units between two
 * account objects. Keep balances unchanged when there are insufficient funds.
 */
package com.bridgelabz.class_and_objects.Level_2;

public class AccountTransfers {
    private final String holder;
    private long balance;

    AccountTransfers(String holder, long balance) {
        // Store the values needed by the account transfers.
        if (balance < 0) {
            throw new IllegalArgumentException("Invalid opening balance");
        }
        this.holder = holder;
        this.balance = balance;
    }

    void deposit(long amount) {
        // Require a positive deposit before adding the amount to the balance.
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        balance = Math.addExact(balance, amount);
    }

    boolean withdraw(long amount) {
        // Check the amount and available balance before subtracting the withdrawal.
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    boolean transferTo(AccountTransfers recipient, long amount) {
        // Check the source before crediting the recipient.
        if (recipient == this || amount <= 0 || amount > balance) {
            return false;
        }
        recipient.deposit(amount);
        return withdraw(amount);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var first = new AccountTransfers("Anu", 1000);
        var second = new AccountTransfers("Ravi", 400);
        boolean moved = first.transferTo(second, 350);
        boolean refused = first.transferTo(second, 900);
        assert moved && !refused && first.balance == 650 && second.balance == 750;
        System.out.println(first.holder + ": " + first.balance);
        System.out.println(second.holder + ": " + second.balance);
    }
}
