/*
 * Medium: Create a lowercase ASCII slug, folding common Latin accents and
 * collapsing runs of separators into a single hyphen.
 */
package com.bridgelabz.java_strings.Level_2;

import java.text.Normalizer;
import java.util.Locale;

public class UrlSlugBuilder {
    static String slug(String title) {
        // Decomposition separates accents from the base Latin letters.
        String normalized = Normalizer.normalize(title, Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "").toLowerCase(Locale.ROOT);
        return normalized.replaceAll("[^a-z0-9]+", "-").replaceAll("^-|-$", "");
    }

    public static void main(String[] args) {
        String result = slug("  Crème brûlée & Java 21!");
        assert result.equals("creme-brulee-java-21") && slug("!?").isEmpty();
        System.out.println(result);
    }
}
