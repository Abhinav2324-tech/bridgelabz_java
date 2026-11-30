/*
 * Difficult: Sort timestamped events and find the first event in each
 * burst whose trailing window crosses an error-count threshold.
 */
package com.bridgelabz.java_streamapi;

import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

public class DetectRollingErrorSpikes {
    record Request(long second, boolean error) {}

    static List<Long> spikes(List<Request> requests, long windowSeconds, int limit) {
        if (windowSeconds <= 0 || limit <= 0 || requests.stream().anyMatch(request -> request.second() < 0)) {
            throw new IllegalArgumentException("Expected nonnegative timestamps and positive window and threshold");
        }

        // Collect the processed values into the list returned by this operation.
        var ordered = requests.stream().sorted(Comparator.comparingLong(Request::second)).toList();
        int[] prefix = new int[ordered.size() + 1];
        boolean[] crossesThreshold = new boolean[ordered.size()];
        int left = 0;

        // Advance the left edge only forward and use prefix counts for constant-time window totals.
        for (int right = 0; right < ordered.size(); right++) {
            Request current = ordered.get(right);
            prefix[right + 1] = prefix[right] + (current.error() ? 1 : 0);
            while (current.second() - ordered.get(left).second() >= windowSeconds) {
                left++;
            }
            int previousErrors = prefix[right] - prefix[left];
            int currentErrors = prefix[right + 1] - prefix[left];
            crossesThreshold[right] = previousErrors < limit && currentErrors >= limit;
        }

        // Collect the processed values into the list returned by this operation.
        return IntStream.range(0, ordered.size())
                .filter(index -> crossesThreshold[index])
                .mapToObj(index -> ordered.get(index).second()).toList();
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var requests = List.of(new Request(21, true), new Request(1, true), new Request(2, true),
                new Request(11, false), new Request(20, true), new Request(22, true));
        var result = spikes(requests, 5, 2);
        assert result.equals(List.of(2L, 21L));
        assert spikes(List.of(new Request(1, true), new Request(6, true)), 5, 2).isEmpty();
        assert spikes(List.of(new Request(1, true), new Request(20, true)), 5, 1)
                .equals(List.of(1L, 20L));
        System.out.println(result);
    }
}
