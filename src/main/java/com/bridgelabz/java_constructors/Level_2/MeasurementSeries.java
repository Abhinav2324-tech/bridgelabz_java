/*
 * Medium: Construct a measurement series from an array or a slice. Save an
 * independent copy and reject non-finite data before exposing an average.
 */
package com.bridgelabz.java_constructors.Level_2;

import java.util.Arrays;

public class MeasurementSeries {
    private final double[] values;

    MeasurementSeries(double[] samples) {
        this(samples, 0, samples.length);
    }

    MeasurementSeries(double[] samples, int start, int end) {
        if (start < 0 || end <= start || end > samples.length) {
            throw new IllegalArgumentException("Expected a nonempty slice");
        }
        values = Arrays.copyOfRange(samples, start, end);
        // Validate the retained snapshot rather than the caller's mutable array.
        for (double value : values) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Measurements must be finite");
            }
        }
    }

    double average() {
        return Arrays.stream(values).average().orElseThrow();
    }

    public static void main(String[] args) {
        double[] original = {2, 4, 8};
        var all = new MeasurementSeries(original);
        var slice = new MeasurementSeries(original, 1, 3);
        original[1] = 100;
        assert Math.abs(all.average() - 14.0 / 3) < 1e-9 && slice.average() == 6;
        System.out.println(slice.average());
    }
}
