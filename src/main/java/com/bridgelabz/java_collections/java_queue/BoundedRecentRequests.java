/*
 * Medium: Count requests in the inclusive last n milliseconds of a
 * nondecreasing timestamp stream.
 */
package com.bridgelabz.java_collections.java_queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class BoundedRecentRequests {
    private final long duration;
    private final Queue<Long> timestamps = new ArrayDeque<>();

    BoundedRecentRequests(long duration) {
        if (duration < 0) {
            throw new IllegalArgumentException("Duration must be nonnegative");
        }
        this.duration = duration;
    }

    int record(long timestamp) {
        if (timestamp < 0 || timestamps.peek() != null && timestamp < lastTimestamp) {
            throw new IllegalArgumentException("Timestamps must be nonnegative and ordered");
        }
        // Old requests are always at the front of the FIFO queue.
        while (!timestamps.isEmpty() && timestamp - timestamps.element() > duration) {
            timestamps.remove();
        }
        timestamps.add(timestamp);
        lastTimestamp = timestamp;
        return timestamps.size();
    }

    private long lastTimestamp;

    public static void main(String[] args) {
        var requests = new BoundedRecentRequests(100);
        int first = requests.record(10);
        int second = requests.record(110);
        int third = requests.record(111);
        assert first == 1 && second == 2 && third == 2;
        System.out.println(third);
    }
}
