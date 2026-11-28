/*
 * Medium: Use default, parameterized and copy constructors. Display area,
 * perimeter and square status, then find the largest rectangle.
 */
package com.bridgelabz.class_and_objects.Level_1;

public class RectangleComparison {
    private final int length;
    private final int width;

    RectangleComparison() {
        this(1, 1);
    }

    RectangleComparison(int length, int width) {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Sides must be positive");
        }
        this.length = length;
        this.width = width;
    }

    RectangleComparison(RectangleComparison other) {
        this(other.length, other.width);
    }

    long area() {
        return (long) length * width;
    }

    long perimeter() {
        return 2L * (length + (long) width);
    }

    boolean isSquare() {
        return length == width;
    }

    public static void main(String[] args) {
        RectangleComparison wide = new RectangleComparison(6, 3);
        RectangleComparison[] examples = {new RectangleComparison(), wide,
                new RectangleComparison(wide), new RectangleComparison(4, 4)};
        RectangleComparison largest = examples[0];
        // Compare areas rather than either side on its own.
        for (RectangleComparison rectangle : examples) {
            System.out.println(rectangle.area() + ", " + rectangle.perimeter() + ", square: " + rectangle.isSquare());
            if (rectangle.area() > largest.area()) {
                largest = rectangle;
            }
        }
        assert largest == wide && largest.perimeter() == 18;
        System.out.println("Largest area: " + largest.area());
    }
}
