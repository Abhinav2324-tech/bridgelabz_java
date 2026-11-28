/*
 * Medium: Compute the CRC32 checksum of a file using a fixed-size byte
 * buffer. Return the checksum as eight hexadecimal digits.
 */
package com.bridgelabz.java_inputoutput;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.CRC32;

public class BinaryFileChecksum {
    static String checksum(Path source) throws IOException {
        CRC32 checksum = new CRC32();
        try (var input = Files.newInputStream(source)) {
            byte[] buffer = new byte[4096];
            int length;
            // The final read can be short, so update only with the bytes read.
            while ((length = input.read(buffer)) != -1) {
                checksum.update(buffer, 0, length);
            }
        }
        return "%08x".formatted(checksum.getValue());
    }

    public static void main(String[] args) throws IOException {
        Path sample = Files.createTempFile("checksum", ".txt");
        try {
            Files.writeString(sample, "123456789");
            String result = checksum(sample);
            assert result.equals("cbf43926");
            System.out.println(result);
        } finally {
            Files.deleteIfExists(sample);
        }
    }
}
