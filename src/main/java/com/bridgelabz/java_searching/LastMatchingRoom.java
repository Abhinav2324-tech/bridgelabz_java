/*
 * Medium: Use binary search to find the final occurrence of a room number in
 * an ordered array. Return -1 if the room is absent.
 */
package com.bridgelabz.java_searching;

public class LastMatchingRoom {
    static int last(int[] rooms, int target) {
        int low = 0;
        int high = rooms.length - 1;
        int found = -1;
        // A matching midpoint is a candidate, but the right half may contain another.
        while (low <= high) {
            int middle = low + (high - low) / 2;
            if (rooms[middle] <= target) {
                if (rooms[middle] == target) {
                    found = middle;
                }
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return found;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        int[] rooms = {10, 12, 12, 20, 20, 20};
        assert last(rooms, 20) == 5 && last(rooms, 9) == -1;
        System.out.println("Last position: " + last(rooms, 20));
    }
}
