/*
 * Apply ordered adjustments to integer scores using primitive functional
 * interfaces. Keep final scores within the range from 0 to 100.
 */
package com.bridgelabz.java_functional_interface;

import java.util.Arrays;
import java.util.function.IntUnaryOperator;

public class ApplyScoreAdjustments {
    static int[] adjust(int[] scores, IntUnaryOperator change) {
        IntUnaryOperator clamp = score -> Math.max(0, Math.min(100, score));

        // IntUnaryOperator passes primitive int values through both stages without boxing.
        return Arrays.stream(scores).map(change.andThen(clamp)).toArray();
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        IntUnaryOperator bonus = score -> Math.addExact(score, 8);
        IntUnaryOperator penalty = score -> Math.subtractExact(score, 3);
        var result = adjust(new int[] {-30, 62, 99}, bonus.andThen(penalty));
        assert Arrays.equals(result, new int[] {0, 67, 100});
        System.out.println(Arrays.toString(result));
    }
}
