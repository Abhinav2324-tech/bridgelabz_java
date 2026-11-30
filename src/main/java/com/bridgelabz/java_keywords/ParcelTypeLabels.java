/*
 * Medium: Use instanceof to display different details for a letter and a box.
 * Keep each parcel's tracking number final.
 */
package com.bridgelabz.java_keywords;

public class ParcelTypeLabels {
    static class Letter {
        final int trackingId;
        final int pages;

        Letter(int trackingId, int pages) {
            // Store the values needed by the letter.
            this.trackingId = trackingId;
            this.pages = pages;
        }
    }

    static class Box {
        final int trackingId;
        final int kilograms;

        Box(int trackingId, int kilograms) {
            // Store the values needed by the box.
            this.trackingId = trackingId;
            this.kilograms = kilograms;
        }
    }

    static String label(Object parcel) {
        // Check the object type before reading the fields unique to it.
        if (parcel instanceof Letter letter) {
            return letter.trackingId + ": " + letter.pages + " pages";
        }
        if (parcel instanceof Box box) {
            return box.trackingId + ": " + box.kilograms + " kg";
        }
        throw new IllegalArgumentException("Unknown parcel type");
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        String letter = label(new Letter(101, 5));
        String box = label(new Box(102, 3));
        assert letter.equals("101: 5 pages") && box.equals("102: 3 kg");
        System.out.println(letter);
        System.out.println(box);
    }
}
