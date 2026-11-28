/*
 * Medium: Save and restore UTF-8 messages in a binary file using a count and
 * a byte length before each message. Reject truncated or oversized records.
 */
package com.bridgelabz.java_inputoutput;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class LengthPrefixedMessages {
    private static final int MAX_RECORDS = 10_000;
    private static final int MAX_BYTES = 65_536;

    static void save(Path target, List<String> messages) throws IOException {
        if (messages.size() > MAX_RECORDS) {
            throw new IOException("Too many records");
        }
        try (var output = new DataOutputStream(Files.newOutputStream(target))) {
            output.writeInt(messages.size());
            // Measure the encoded bytes because a character may occupy multiple bytes.
            for (String message : messages) {
                byte[] bytes = message.getBytes(StandardCharsets.UTF_8);
                if (bytes.length > MAX_BYTES) {
                    throw new IOException("Record is too large");
                }
                output.writeInt(bytes.length);
                output.write(bytes);
            }
        }
    }

    static List<String> load(Path source) throws IOException {
        try (var input = new DataInputStream(Files.newInputStream(source))) {
            int count = input.readInt();
            if (count < 0 || count > MAX_RECORDS) {
                throw new IOException("Invalid record count");
            }
            List<String> messages = new ArrayList<>();
            for (int index = 0; index < count; index++) {
                int length = input.readInt();
                if (length < 0 || length > MAX_BYTES) {
                    throw new IOException("Invalid record length");
                }
                byte[] bytes = input.readNBytes(length);
                if (bytes.length != length) {
                    throw new EOFException("Truncated record");
                }
                messages.add(new String(bytes, StandardCharsets.UTF_8));
            }
            return messages;
        }
    }

    public static void main(String[] args) throws IOException {
        Path sample = Files.createTempFile("messages", ".bin");
        try {
            var messages = List.of("hello", "", "café");
            save(sample, messages);
            var result = load(sample);
            assert result.equals(messages);
            System.out.println(result);
        } finally {
            Files.deleteIfExists(sample);
        }
    }
}
