/*
 * Medium: Merge two distinct sorted UTF-8 files into a third file while
 * holding only the next line from each input.
 */
package com.bridgelabz.java_inputoutput;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MergeSortedTextFiles {
    static void merge(Path first, Path second, Path output) throws IOException {
        try (var left = Files.newBufferedReader(first);
             var right = Files.newBufferedReader(second);
             var writer = Files.newBufferedWriter(output)) {
            String a = left.readLine();
            String b = right.readLine();
            // Advance only the input that supplied the smaller current line.
            while (a != null || b != null) {
                if (b == null || a != null && a.compareTo(b) <= 0) {
                    writer.write(a);
                    a = left.readLine();
                } else {
                    writer.write(b);
                    b = right.readLine();
                }
                writer.newLine();
            }
        }
    }

    public static void main(String[] args) throws IOException {
        Path first = Files.createTempFile("merge-first", ".txt");
        Path second = Files.createTempFile("merge-second", ".txt");
        Path output = Files.createTempFile("merge-output", ".txt");
        try {
            Files.writeString(first, "ant\ncat\n");
            Files.writeString(second, "bee\ncat\ndog\n");
            merge(first, second, output);
            var result = Files.readAllLines(output);
            assert result.equals(java.util.List.of("ant", "bee", "cat", "cat", "dog"));
            System.out.println(result);
        } finally {
            Files.deleteIfExists(first);
            Files.deleteIfExists(second);
            Files.deleteIfExists(output);
        }
    }
}
