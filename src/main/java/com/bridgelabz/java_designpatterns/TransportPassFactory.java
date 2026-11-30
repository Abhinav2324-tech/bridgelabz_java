/*
 * Medium: Use a factory method to create a daily or weekly pass from a name.
 * Each pass supplies its own cost and number of days.
 */
package com.bridgelabz.java_designpatterns;

import java.util.Locale;

public class TransportPassFactory {
    interface Pass {
        int days();
        int cost();
    }

    static class DailyPass implements Pass {
        public int days() {
            return 1;
        }

        public int cost() {
            return 50;
        }
    }

    static class WeeklyPass implements Pass {
        public int days() {
            return 7;
        }

        public int cost() {
            return 250;
        }
    }

    static Pass create(String passName) {
        // Keep construction of the available pass types in one method.
        return switch (passName.trim().toLowerCase(Locale.ROOT)) {
            case "daily" -> new DailyPass();
            case "weekly" -> new WeeklyPass();
            default -> throw new IllegalArgumentException("Unknown pass: " + passName);
        };
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Pass day = create("Daily");
        Pass week = create("weekly");
        assert day.days() == 1 && week.days() == 7 && week.cost() == 250;
        System.out.println(week.days() + " days: " + week.cost());
    }
}
