/*
 * Medium: Mask all but the final four digits in a 12-digit identifier
 * formatted as three groups, keeping the original separators.
 */
package com.bridgelabz.java_regex;

import java.util.regex.Pattern;

public class SensitiveTextMask {
    private static final Pattern IDENTIFIER = Pattern.compile(
            "(?<!\\d)\\d{4}([ -])\\d{4}([ -])(\\d{4})(?!\\d)");

    static String mask(String text) {
        // Capture only the separators and the final group to keep in the output.
        return IDENTIFIER.matcher(text).replaceAll("****$1****$2$3");
    }

    public static void main(String[] args) {
        String result = mask("IDs: 1234-5678-9012 and 9999 8888 7777");
        assert result.equals("IDs: ****-****-9012 and **** **** 7777");
        System.out.println(result);
    }
}
