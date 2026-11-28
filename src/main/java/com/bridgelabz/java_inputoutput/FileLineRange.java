/*
 * Medium: Copy a one-based inclusive line range between distinct UTF-8 files
 * using bounded memory.
 */
package com.bridgelabz.java_inputoutput;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileLineRange {
    static void copy(Path source, Path target, int first, int last) throws IOException {
        if (first < 1 || last < first) {
            throw new IllegalArgumentException("Invalid line range");
        }
        try (var input = Files.newBufferedReader(source); var output = Files.newBufferedWriter(target)) {
            // Stop as soon as the requested final line has been processed.
            for (long position = 1; position <= last; position++) {
                String line = input.readLine();
                if (line == null) {
                    break;
                }
                if (position >= first) {
                    output.write(line);
                    output.newLine();
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        Path source = Files.createTempFile("range-source", ".txt");
        Path target = Files.createTempFile("range-target", ".txt");
        try {
            Files.writeString(source, "zero\none\ntwo\nthree\n");
            copy(source, target, 2, 3);
            var result = Files.readAllLines(target);
            assert result.equals(java.util.List.of("one", "two"));
            System.out.println(result);
        } finally {
            Files.deleteIfExists(source);
            Files.deleteIfExists(target);
        }
    }
}
