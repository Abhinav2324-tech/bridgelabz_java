/*
 * Medium: Replace a UTF-8 file with complete new content using a temporary
 * sibling and an atomic move on supported file systems.
 */
package com.bridgelabz.java_inputoutput;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class ReplaceFileSafely {
    static void replace(Path target, String content) throws IOException {
        Path destination = target.toAbsolutePath();
        Path temporary = Files.createTempFile(destination.getParent(), "replace-", ".tmp");
        try {
            // Finish writing the sibling before publishing it under the target path.
            Files.writeString(temporary, content);
            Files.move(temporary, destination, StandardCopyOption.ATOMIC_MOVE,
                       StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporary);
        }
    }

    public static void main(String[] args) throws IOException {
        Path sample = Files.createTempFile("replace", ".txt");
        try {
            Files.writeString(sample, "old");
            replace(sample, "new\nversion");
            String result = Files.readString(sample);
            assert result.equals("new\nversion");
            System.out.println(result);
        } finally {
            Files.deleteIfExists(sample);
        }
    }
}
