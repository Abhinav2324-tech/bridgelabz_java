/*
 * Medium: Model rides on a prepaid card with bounded top-ups and atomic
 * refusal when a ride would overdraw the balance.
 */
package com.bridgelabz.class_and_objects.Level_1;

public class PrepaidTransitCard {
    private final int maximumCents;
    private int balance;

    PrepaidTransitCard(int maximumCents) {
        if (maximumCents < 1) {
            throw new IllegalArgumentException("Maximum must be positive");
        }
        this.maximumCents = maximumCents;
    }

    boolean topUp(int cents) {
        requirePositive(cents);
        // Compare against remaining room before addition to avoid integer overflow.
        if (cents > maximumCents - balance) {
            return false;
        }
        balance += cents;
        return true;
    }

    boolean tap(int fare) {
        requirePositive(fare);
        if (fare > balance) {
            return false;
        }
        balance -= fare;
        return true;
    }

    private static void requirePositive(int cents) {
        if (cents < 1) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    public static void main(String[] args) {
        var card = new PrepaidTransitCard(1000);
        boolean funded = card.topUp(900);
        boolean overCap = card.topUp(101);
        boolean rode = card.tap(400);
        boolean overdraw = card.tap(501);
        assert funded && !overCap && rode && !overdraw && card.balance == 500;
        System.out.println(card.balance);
    }
}
