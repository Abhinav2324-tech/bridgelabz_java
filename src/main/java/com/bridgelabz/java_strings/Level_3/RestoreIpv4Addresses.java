/*
 * Medium: Enumerate every valid IPv4 address that can be formed by inserting
 * three dots into a string of ASCII digits.
 */
package com.bridgelabz.java_strings.Level_3;

import java.util.ArrayList;
import java.util.List;

public class RestoreIpv4Addresses {
    static List<String> restore(String digits) {
        if (!digits.matches("[0-9]*")) {
            throw new IllegalArgumentException("Expected ASCII digits");
        }
        var results = new ArrayList<String>();
        build(digits, 0, new ArrayList<>(), results);
        return results;
    }

    private static void build(String digits, int offset, List<String> parts, List<String> results) {
        int remaining = 4 - parts.size();
        int left = digits.length() - offset;
        // Prune choices that cannot fit the required number of remaining octets.
        if (left < remaining || left > 3 * remaining) {
            return;
        }
        if (remaining == 0) {
            results.add(String.join(".", parts));
            return;
        }
        int value = 0;
        for (int end = offset; end < digits.length() && end < offset + 3; end++) {
            value = value * 10 + digits.charAt(end) - '0';
            if (value > 255 || end > offset && digits.charAt(offset) == '0') {
                break;
            }
            parts.add(digits.substring(offset, end + 1));
            build(digits, end + 1, parts, results);
            parts.removeLast();
        }
    }

    public static void main(String[] args) {
        var result = restore("25525511135");
        assert result.equals(List.of("255.255.11.135", "255.255.111.35"));
        assert restore("0000").equals(List.of("0.0.0.0"));
        System.out.println(result);
    }
}
