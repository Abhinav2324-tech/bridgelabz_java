/*
 * Medium: Create an abstract cleaning service with a shared quote method. Let
 * standard and deep cleaning supply their own rate and equipment charge.
 */
package com.bridgelabz.java_abstraction;

public class RoomCleaningService {
    abstract static class Cleaning {
        abstract int roomRate();
        abstract int equipmentFee();

        final long quote(int rooms) {
            if (rooms < 1) {
                throw new IllegalArgumentException("Room count must be positive");
            }
            // Use the same calculation while subclasses provide their rates.
            return rooms * (long) roomRate() + equipmentFee();
        }
    }

    static class Standard extends Cleaning {
        int roomRate() {
            return 200;
        }

        int equipmentFee() {
            return 0;
        }
    }

    static class DeepCleaning extends Cleaning {
        int roomRate() {
            return 350;
        }

        int equipmentFee() {
            return 100;
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Cleaning basic = new Standard();
        Cleaning deep = new DeepCleaning();
        assert basic.quote(2) == 400 && deep.quote(2) == 800;
        System.out.println("Standard: " + basic.quote(2) + ", deep cleaning: " + deep.quote(2));
    }
}
