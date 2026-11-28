/*
 * Medium: Use helper methods to compute the overlap area of two axis-aligned
 * rectangles with ordered corners. Touching edges have zero area.
 */
package com.bridgelabz.java_methods.Level_1;

public class RectangleOverlapArea {
    record Rectangle(int left, int bottom, int right, int top) {
        Rectangle {
            if (left > right || bottom > top) {
                throw new IllegalArgumentException("Corners must be ordered");
            }
        }
    }

    static long overlap(Rectangle first, Rectangle second) {
        long width = commonLength(first.left(), first.right(), second.left(), second.right());
        long height = commonLength(first.bottom(), first.top(), second.bottom(), second.top());
        return Math.multiplyExact(width, height);
    }

    private static long commonLength(int startA, int endA, int startB, int endB) {
        // Intersect intervals independently on each axis.
        return Math.max(0L, (long) Math.min(endA, endB) - Math.max(startA, startB));
    }

    public static void main(String[] args) {
        var first = new Rectangle(0, 0, 4, 3);
        long result = overlap(first, new Rectangle(2, 1, 6, 4));
        assert result == 4 && overlap(first, new Rectangle(4, 1, 6, 2)) == 0;
        System.out.println(result);
    }
}
