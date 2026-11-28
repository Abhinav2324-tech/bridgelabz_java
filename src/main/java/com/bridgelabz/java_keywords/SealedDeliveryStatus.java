/*
 * Medium: Use sealed and record to restrict valid delivery states. Produce a
 * display message through an exhaustive pattern switch.
 */
package com.bridgelabz.java_keywords;

public class SealedDeliveryStatus {
    sealed interface Status permits Queued, InTransit, Delivered {}
    record Queued(int position) implements Status {}
    record InTransit(String trackingId) implements Status {}
    record Delivered(String recipient) implements Status {}

    static String display(Status status) {
        // The sealed hierarchy makes the switch exhaustive at compile time.
        return switch (status) {
            case Queued queued -> "Queue position " + queued.position();
            case InTransit active -> "Tracking " + active.trackingId();
            case Delivered done -> "Received by " + done.recipient();
        };
    }

    public static void main(String[] args) {
        assert display(new Queued(3)).equals("Queue position 3");
        assert display(new InTransit("A1")).equals("Tracking A1");
        String result = display(new Delivered("Ira"));
        assert result.equals("Received by Ira");
        System.out.println(result);
    }
}
