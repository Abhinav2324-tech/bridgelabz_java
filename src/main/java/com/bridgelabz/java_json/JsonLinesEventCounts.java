/*
 * Medium: Stream a UTF-8 JSON Lines file and count events by type. Ignore
 * blank lines and report the line number of malformed or incomplete events.
 * Use Jackson Databind 2.x.
 */
package com.bridgelabz.java_json;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonLinesEventCounts {
    static Map<String, Long> count(Path file) throws IOException {
        var mapper = new ObjectMapper().enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS);
        var counts = new LinkedHashMap<String, Long>();
        try (var reader = Files.newBufferedReader(file)) {
            String line;
            long number = 0;
            // Each physical line is independently parsed and validated.
            while ((line = reader.readLine()) != null) {
                number++;
                if (line.isBlank()) {
                    continue;
                }
                try {
                    var type = mapper.readTree(line).path("type");
                    if (!type.isTextual() || type.textValue().isBlank()) {
                        throw new IllegalArgumentException("Expected a nonblank type");
                    }
                    counts.merge(type.textValue(), 1L, Long::sum);
                } catch (IOException | IllegalArgumentException failure) {
                    throw new IOException("Invalid event at line " + number, failure);
                }
            }
        }
        return counts;
    }

    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("events", ".jsonl");
        try {
            Files.writeString(file, "{\"type\":\"open\"}\n\n{\"type\":\"close\"}\n{\"type\":\"open\"}\n");
            var result = count(file);
            assert result.equals(Map.of("open", 2L, "close", 1L));
            System.out.println(result);
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
