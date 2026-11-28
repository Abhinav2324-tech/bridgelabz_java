/*
 * Medium: Use private and final to protect a path's internal state. Copy
 * caller collections and return a separate path when a point is appended.
 */
package com.bridgelabz.java_keywords;

import java.util.ArrayList;
import java.util.List;

public class ImmutableCoordinatePath {
    record Point(int x, int y) {}

    static final class Path {
        private final List<Point> points;

        Path(List<Point> points) {
            this.points = List.copyOf(points);
        }

        Path append(Point point) {
            // Build a fresh list so aliases to this path keep observing the old state.
            var next = new ArrayList<>(points);
            next.add(point);
            return new Path(next);
        }

        List<Point> points() {
            return points;
        }
    }

    public static void main(String[] args) {
        var inputs = new ArrayList<>(List.of(new Point(0, 0)));
        var first = new Path(inputs);
        var second = first.append(new Point(1, 2));
        inputs.clear();
        assert first.points().equals(List.of(new Point(0, 0))) && second.points().size() == 2;
        System.out.println(second.points());
    }
}
