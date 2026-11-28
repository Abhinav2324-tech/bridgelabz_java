/*
 * Medium: Represent a thermostat's day schedule with a default setpoint and
 * time-specific overrides. Query the last override at or before any clock
 * time.
 */
package com.bridgelabz.class_and_objects.Level_1;

import java.time.LocalTime;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.TreeMap;

public class ThermostatSchedule {
    private final int defaultTemperature;
    private final NavigableMap<LocalTime, Integer> setpoints = new TreeMap<>();

    ThermostatSchedule(int defaultTemperature) {
        this.defaultTemperature = defaultTemperature;
    }

    void schedule(LocalTime time, int temperature) {
        setpoints.put(Objects.requireNonNull(time), temperature);
    }

    int at(LocalTime time) {
        // An override takes effect at its exact scheduled time.
        var active = setpoints.floorEntry(time);
        return active == null ? defaultTemperature : active.getValue();
    }

    public static void main(String[] args) {
        var thermostat = new ThermostatSchedule(18);
        thermostat.schedule(LocalTime.of(7, 30), 21);
        thermostat.schedule(LocalTime.of(21, 0), 17);
        assert thermostat.at(LocalTime.of(7, 29)) == 18;
        assert thermostat.at(LocalTime.of(7, 30)) == 21;
        assert thermostat.at(LocalTime.MAX) == 17;
        System.out.println(thermostat.at(LocalTime.NOON));
    }
}
