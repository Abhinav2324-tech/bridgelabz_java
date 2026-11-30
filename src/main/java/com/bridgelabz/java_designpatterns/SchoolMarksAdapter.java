/*
 * Medium: Use an Adapter to convert a legacy score out of 50 into an
 * interface that provides a percentage out of 100.
 */
package com.bridgelabz.java_designpatterns;

public class SchoolMarksAdapter {
    interface ReportCard {
        int percentage();
    }

    static class LegacyMarks {
        private final int score;

        LegacyMarks(int score) {
            // Store the values needed by the legacy marks.
            if (score < 0 || score > 50) {
                throw new IllegalArgumentException("Score must be between 0 and 50");
            }
            this.score = score;
        }
    }

    static class MarksAdapter implements ReportCard {
        private final LegacyMarks oldFormat;

        MarksAdapter(LegacyMarks oldFormat) {
            // Store the values needed by the marks adapter.
            this.oldFormat = oldFormat;
        }

        public int percentage() {
            // Convert the old scale at the boundary to the new interface.
            return oldFormat.score * 2;
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        ReportCard report = new MarksAdapter(new LegacyMarks(42));
        assert report.percentage() == 84;
        System.out.println("Percentage: " + report.percentage());
    }
}
