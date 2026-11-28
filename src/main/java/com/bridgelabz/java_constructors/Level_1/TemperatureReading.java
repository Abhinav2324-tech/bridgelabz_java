/*
 * Medium: Offer overloaded constructors for Celsius and Fahrenheit readings.
 * Store one canonical value and reject non-finite or below-absolute-zero
 * temperatures.
 */
package com.bridgelabz.java_constructors.Level_1;

public class TemperatureReading {
    enum Scale { CELSIUS, FAHRENHEIT }

    private final double celsius;

    TemperatureReading(double value) {
        this(value, Scale.CELSIUS);
    }

    TemperatureReading(double value, Scale unit) {
        // Normalize the supplied scale before enforcing the physical lower limit.
        double normalized = switch (unit) {
            case CELSIUS -> value;
            case FAHRENHEIT -> (value - 32.0) / 1.8;
        };
        if (!Double.isFinite(normalized) || normalized < -273.15) {
            throw new IllegalArgumentException("Invalid temperature");
        }
        celsius = normalized;
    }

    public static void main(String[] args) {
        var fahrenheit = new TemperatureReading(68, Scale.FAHRENHEIT);
        var celsius = new TemperatureReading(20);
        assert Math.abs(fahrenheit.celsius - celsius.celsius) < 1e-9;
        System.out.println(fahrenheit.celsius);
    }
}
