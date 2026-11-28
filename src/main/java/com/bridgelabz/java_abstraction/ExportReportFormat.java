/*
 * Medium: Use an abstract report exporter to share a render workflow.
 * Implement text and Markdown renderers that customize title and each row.
 */
package com.bridgelabz.java_abstraction;

import java.util.List;

public class ExportReportFormat {
    abstract static class Exporter {
        final String export(String title, List<String> entries) {
            StringBuilder output = new StringBuilder(title(title));
            // Keep rendering order common while delegating each format decision.
            for (int index = 0; index < entries.size(); index++) {
                output.append('\n').append(row(index + 1, entries.get(index)));
            }
            return output.toString();
        }

        abstract String title(String name);
        abstract String row(int number, String item);
    }

    static final class PlainText extends Exporter {
        String title(String name) { return name; }
        String row(int number, String item) { return number + ") " + item; }
    }

    static final class Markdown extends Exporter {
        String title(String name) { return "# " + name; }
        String row(int number, String item) { return "- " + item; }
    }

    public static void main(String[] args) {
        String plain = new PlainText().export("Tasks", List.of("Review", "Ship"));
        String markdown = new Markdown().export("Tasks", List.of("Review", "Ship"));
        assert plain.equals("Tasks\n1) Review\n2) Ship") && markdown.equals("# Tasks\n- Review\n- Ship");
        System.out.println(markdown);
    }
}
