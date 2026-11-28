/*
 * Medium: Capitalize each whitespace-delimited word and lowercase its
 * remainder while preserving whitespace exactly.
 */
package com.bridgelabz.java_strings.Level_2;

import java.util.Locale;
import java.util.regex.Pattern;

public class TitleCaseWords {
    static String convert(String text) {
        var words = Pattern.compile("\\S+", Pattern.UNICODE_CHARACTER_CLASS).matcher(text);
        // Replace only word spans so delimiters keep their original form.
        return words.replaceAll(match -> {
            String word = match.group();
            int first = word.codePointAt(0);
            String leading = new String(Character.toChars(Character.toTitleCase(first)));
            String replacement = leading + word.substring(Character.charCount(first)).toLowerCase(Locale.ROOT);
            return java.util.regex.Matcher.quoteReplacement(replacement);
        });
    }

    public static void main(String[] args) {
        String result = convert("hELLO\tWoRLD  fOO$");
        assert result.equals("Hello\tWorld  Foo$");
        System.out.println(result);
    }
}
