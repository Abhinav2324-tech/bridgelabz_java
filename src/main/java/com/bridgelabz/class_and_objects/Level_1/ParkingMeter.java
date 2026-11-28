/*
 * Medium: Model a meter with a positive maximum duration. Buying minutes
 * extends an unexpired ticket or starts a new one after expiration.
 */
package com.bridgelabz.class_and_objects.Level_1;

public class ParkingMeter {
    private final int limit;
    private long expiresAt;

    ParkingMeter(int limit) {
        if (limit < 1) {
            throw new IllegalArgumentException("Limit must be positive");
        }
        this.limit = limit;
    }

    long buy(long minute, int purchase) {
        if (minute < 0 || purchase < 1) {
            throw new IllegalArgumentException("Invalid time or purchase");
        }
        long remaining = Math.max(0, expiresAt - minute);
        // Cap the balance from the purchase time, including existing minutes.
        long offered = remaining >= limit ? limit : Math.min(limit, remaining + purchase);
        expiresAt = Math.addExact(minute, offered);
        return expiresAt;
    }

    public static void main(String[] args) {
        var meter = new ParkingMeter(60);
        long initial = meter.buy(10, 30);
        long extended = meter.buy(20, 50);
        assert initial == 40 && extended == 80;
        long restarted = meter.buy(90, 10);
        assert restarted == 100;
        System.out.println(restarted);
    }
}
