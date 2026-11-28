/*
 * Medium: Serialize session records as a JSON array with ISO-8601 instant
 * strings. Verify that the output round-trips with special characters intact.
 * Use Jackson Databind 2.x.
 */
package com.bridgelabz.java_json;

import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;

public class JsonSessionSerialization {
    record Session(String user, Instant openedAt) {}

    static String serialize(List<Session> sessions, ObjectMapper mapper) throws IOException {
        var records = mapper.createArrayNode();
        // Let the JSON library escape values such as quotes, backslashes, and newlines.
        for (Session session : sessions) {
            records.addObject().put("user", session.user()).put("openedAt", session.openedAt().toString());
        }
        return mapper.writeValueAsString(records);
    }

    static List<Session> deserialize(String document, ObjectMapper mapper) throws IOException {
        JsonNode records = mapper.readTree(document);
        if (!records.isArray()) {
            throw new IllegalArgumentException("Expected an array of sessions");
        }
        var sessions = new ArrayList<Session>();
        for (JsonNode record : records) {
            JsonNode user = record.path("user");
            JsonNode openedAt = record.path("openedAt");
            if (!user.isTextual() || !openedAt.isTextual()) {
                throw new IllegalArgumentException("Expected text user and openedAt fields");
            }
            sessions.add(new Session(user.textValue(), Instant.parse(openedAt.textValue())));
        }
        return sessions;
    }

    public static void main(String[] args) throws IOException {
        var original = List.of(new Session("Mira \"M\"\n", Instant.parse("2026-01-01T08:30:00Z")));
        var mapper = new ObjectMapper();
        String json = serialize(original, mapper);
        var result = deserialize(json, mapper);
        assert result.equals(original);
        System.out.println(json);
    }
}
