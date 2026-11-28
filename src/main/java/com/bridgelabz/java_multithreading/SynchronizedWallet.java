/*
 * Medium: Implement a synchronized balance with atomic deposits and
 * withdrawals. Prevent competing withdrawals from overdrawing the balance.
 */
package com.bridgelabz.java_multithreading;

import java.util.concurrent.Executors;

public class SynchronizedWallet {
    private long balance;

    synchronized void deposit(long amount) {
        requirePositive(amount);
        balance = Math.addExact(balance, amount);
    }

    synchronized boolean withdraw(long amount) {
        requirePositive(amount);
        // Keep the balance check and update in the same critical section.
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    synchronized long balance() {
        return balance;
    }

    private static void requirePositive(long amount) {
        if (amount < 1) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    public static void main(String[] args) throws Exception {
        var wallet = new SynchronizedWallet();
        wallet.deposit(100);
        try (var pool = Executors.newFixedThreadPool(2)) {
            var first = pool.submit(() -> wallet.withdraw(80));
            var second = pool.submit(() -> wallet.withdraw(80));
            boolean firstWon = first.get();
            boolean secondWon = second.get();
            assert firstWon != secondWon && wallet.balance() == 20;
        }
        System.out.println(wallet.balance());
    }
}
