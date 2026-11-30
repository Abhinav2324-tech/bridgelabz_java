/*
 * Medium: Find rupee amounts marked with Rs. followed by whole digits and an
 * optional two-digit decimal part. Extract the amount from each match.
 */
package com.bridgelabz.java_regex;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class ExtractPriceAmounts {
    private static final Pattern PRICE = Pattern.compile("\\bRs\\.\\s*([0-9]+(?:\\.[0-9]{2})?)(?![.0-9])");

    static List<String> amounts(String text) {
        List<String> result = new ArrayList<>();
        var matcher = PRICE.matcher(text);
        // The capturing group omits the currency label.
        while (matcher.find()) {
            result.add(matcher.group(1));
        }
        return result;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = amounts("Pen Rs. 25.50 and notebook Rs. 80");
        assert result.equals(List.of("25.50", "80"));
        System.out.println(result);
    }
}
