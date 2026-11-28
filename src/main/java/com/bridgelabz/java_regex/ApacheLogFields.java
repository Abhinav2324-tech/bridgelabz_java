/*
 * Medium: Use named regex groups to extract an address, request method, path,
 * and status from a simplified HTTP access log line.
 */
package com.bridgelabz.java_regex;

import java.util.regex.Pattern;

public class ApacheLogFields {
    record Request(String address, String method, String path, int status) {}

    private static final Pattern LOG = Pattern.compile(
            "^(?<address>\\S+) \\[[^\\]]+\\] \"(?<method>[A-Z]+) (?<path>\\S+) HTTP/\\d+\\.\\d+\" (?<status>[1-5]\\d{2})$");

    static Request parse(String line) {
        var match = LOG.matcher(line);
        // Require the whole line to match before reading named fields.
        if (!match.matches()) {
            throw new IllegalArgumentException("Malformed access log line");
        }
        return new Request(match.group("address"), match.group("method"), match.group("path"),
                           Integer.parseInt(match.group("status")));
    }

    public static void main(String[] args) {
        var result = parse("127.0.0.1 [28/Nov/2026] \"GET /books HTTP/1.1\" 200");
        assert result.equals(new Request("127.0.0.1", "GET", "/books", 200));
        System.out.println(result);
    }
}
