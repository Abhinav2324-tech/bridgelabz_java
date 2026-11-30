/*
 * Medium: Maintain a queue of parcel IDs. Cancel the first matching ID
 * without changing the order of parcels still waiting.
 */
package com.bridgelabz.java_collections.java_queue;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.List;

public class ParcelPickupQueue {
    static boolean cancel(Queue<String> parcels, String id) {
        // Evaluate the conditions together before returning the decision.
        boolean removed = false;
        int originalSize = parcels.size();
        // Examine each original parcel once and requeue those that stay.
        for (int index = 0; index < originalSize; index++) {
            String parcel = parcels.remove();
            if (!removed && parcel.equals(id)) {
                removed = true;
            } else {
                parcels.add(parcel);
            }
        }
        return removed;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Queue<String> parcels = new ArrayDeque<>(List.of("P1", "P2", "P3", "P2"));
        boolean canceled = cancel(parcels, "P2");
        assert canceled && List.copyOf(parcels).equals(List.of("P1", "P3", "P2"));
        System.out.println(parcels);
    }
}
