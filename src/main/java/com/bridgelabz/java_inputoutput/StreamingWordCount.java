/*
 * Medium: Count letter-only words in a UTF-8 file without loading all lines.
 * Treat punctuation and whitespace as separators.
 */
package com.bridgelabz.java_inputoutput;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Pattern;

public class StreamingWordCount {
    private static final Pattern WORD = Pattern.compile("\\p{L}+");

    static long count(Path source) throws IOException {
        long total = 0;
        try (var input = Files.newBufferedReader(source)) {
            String line;
            // Count matches from one line at a time.
            while ((line = input.readLine()) != null) {
                var words = WORD.matcher(line);
                while (words.find()) {
                    total++;
                }
            }
        }
        return total;
    }

    public static void main(String[] args) throws IOException {
        Path sample = Files.createTempFile("words", ".txt");
        try {
            Files.writeString(sample, "Hello, world!\n42 café");
            long total = count(sample);
            assert total == 3;
            System.out.println(total);
        } finally {
            Files.deleteIfExists(sample);
        }
    }
}
