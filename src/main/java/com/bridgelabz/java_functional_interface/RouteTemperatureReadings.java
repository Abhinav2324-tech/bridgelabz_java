/*
 * Route named temperature readings into per-sensor buckets using a
 * primitive-aware callback, then list the sensors with high readings.
 */
package com.bridgelabz.java_functional_interface;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.function.ObjIntConsumer;

public class RouteTemperatureReadings {
    record Reading(String sensorId, int celsius) {}

    static List<String> hotSensors(List<Reading> readings, int threshold) {
        var hotReadings = new TreeMap<String, List<Integer>>();
        ObjIntConsumer<String> route = (sensor, celsius) -> {
            if (celsius >= threshold) {
                hotReadings.computeIfAbsent(sensor, ignored -> new ArrayList<>()).add(celsius);
            }
        };

        // ObjIntConsumer accepts the sensor object and a primitive temperature in one callback.
        readings.forEach(reading -> route.accept(reading.sensorId(), reading.celsius()));
        return List.copyOf(hotReadings.keySet());
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = hotSensors(List.of(new Reading("C", 41), new Reading("B", 29),
                new Reading("A", 40), new Reading("C", 45)), 40);
        assert result.equals(List.of("A", "C"));
        assert hotSensors(List.of(new Reading("A", 39)), 40).isEmpty();
        System.out.println(result);
    }
}
