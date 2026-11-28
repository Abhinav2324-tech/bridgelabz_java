/*
 * Medium: Use transient to omit a session token when serializing an object.
 * Round-trip only a locally created memory buffer and verify persisted state
 * separately.
 */
package com.bridgelabz.java_keywords;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serial;
import java.io.Serializable;

public class TransientSessionToken {
    static final class Session implements Serializable {
        @Serial
        private static final long serialVersionUID = 1L;
        private final String user;
        private final transient String token;

        Session(String user, String token) {
            this.user = user;
            this.token = token;
        }
    }

    static Session roundTrip(Session session) throws IOException, ClassNotFoundException {
        var bytes = new ByteArrayOutputStream();
        try (var output = new ObjectOutputStream(bytes)) {
            // Default serialization writes the user but skips the transient token.
            output.writeObject(session);
        }
        try (var input = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            return (Session) input.readObject();
        }
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        var original = new Session("Ira", "demo-token");
        var restored = roundTrip(original);
        assert restored.user.equals("Ira") && restored.token == null && original.token.equals("demo-token");
        System.out.println(restored.user);
    }
}
