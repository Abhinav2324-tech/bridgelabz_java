/*
 * Medium: Extract complete order references of the form ORD- plus five
 * digits. Avoid matching a reference inside a longer word or number.
 */
package com.bridgelabz.java_regex;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class FindOrderNumbers {
    private static final Pattern ORDER = Pattern.compile("\\bORD-[0-9]{5}\\b");

    static List<String> find(String text) {
        var result = new ArrayList<String>();
        var matcher = ORDER.matcher(text);
        // Keep each complete match in encounter order.
        while (matcher.find()) {
            result.add(matcher.group());
        }
        return result;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = find("ORD-10004 and ORD-10005; skip ORD-100055");
        assert result.equals(List.of("ORD-10004", "ORD-10005"));
        System.out.println(result);
    }
}
