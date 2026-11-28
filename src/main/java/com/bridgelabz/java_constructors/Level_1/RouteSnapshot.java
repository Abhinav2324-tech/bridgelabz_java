/*
 * Medium: Provide normal and copy constructors for a route. Snapshot incoming
 * stops and prevent changes to one route from affecting a copy.
 */
package com.bridgelabz.java_constructors.Level_1;

import java.util.ArrayList;
import java.util.List;

public class RouteSnapshot {
    private final List<String> stops;

    RouteSnapshot(List<String> stops) {
        this.stops = new ArrayList<>(List.copyOf(stops));
    }

    RouteSnapshot(RouteSnapshot source) {
        // Reuse the snapshot constructor rather than assigning the source's mutable list.
        this(source.stops);
    }

    void add(String stop) {
        if (stop.isBlank()) {
            throw new IllegalArgumentException("Stop must not be blank");
        }
        stops.add(stop);
    }

    List<String> stops() {
        return List.copyOf(stops);
    }

    public static void main(String[] args) {
        var initial = new ArrayList<>(List.of("North", "Center"));
        var route = new RouteSnapshot(initial);
        var copy = new RouteSnapshot(route);
        initial.clear();
        route.add("South");
        assert route.stops().size() == 3 && copy.stops().equals(List.of("North", "Center"));
        System.out.println(copy.stops());
    }
}
