/*
 * Medium: Collect the latest record per document key, keeping the first
 * encounter on a timestamp tie and retaining key insertion order.
 */
package com.bridgelabz.java_streamapi;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class LatestRevisionPerDocument {
    record Revision(String id, Instant time, String text) {}

    static Map<String, Revision> latest(List<Revision> revisions) {
        // The collector's merge handler resolves revisions for the same document.
        return revisions.stream().collect(Collectors.toMap(Revision::id, Function.identity(),
                (earlier, later) -> later.time().isAfter(earlier.time()) ? later : earlier,
                LinkedHashMap::new));
    }

    public static void main(String[] args) {
        var now = Instant.parse("2026-02-01T00:00:00Z");
        var result = latest(List.of(new Revision("A", now, "old"), new Revision("B", now, "only"),
                new Revision("A", now.plusSeconds(1), "new"), new Revision("A", now.plusSeconds(1), "tie")));
        assert result.get("A").text().equals("new") && List.copyOf(result.keySet()).equals(List.of("A", "B"));
        System.out.println(result);
    }
}
