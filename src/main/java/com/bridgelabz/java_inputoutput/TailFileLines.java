/*
 * Medium: Return the last k lines of a UTF-8 file while storing at most k
 * complete lines. Reject negative k.
 */
package com.bridgelabz.java_inputoutput;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.List;

public class TailFileLines {
    static List<String> tail(Path source, int limit) throws IOException {
        if (limit < 0) {
            throw new IllegalArgumentException("Line count must be nonnegative");
        }
        if (limit == 0) {
            return List.of();
        }
        var recent = new ArrayDeque<String>();
        try (var input = Files.newBufferedReader(source)) {
            String line;
            // Evict the oldest line before appending a new one to a full buffer.
            while ((line = input.readLine()) != null) {
                if (recent.size() == limit) {
                    recent.removeFirst();
                }
                recent.addLast(line);
            }
        }
        return List.copyOf(recent);
    }

    public static void main(String[] args) throws IOException {
        Path sample = Files.createTempFile("tail", ".txt");
        try {
            Files.writeString(sample, "one\ntwo\nthree\n");
            var result = tail(sample, 2);
            assert result.equals(List.of("two", "three"));
            assert tail(sample, 0).isEmpty();
            System.out.println(result);
        } finally {
            Files.deleteIfExists(sample);
        }
    }
}
