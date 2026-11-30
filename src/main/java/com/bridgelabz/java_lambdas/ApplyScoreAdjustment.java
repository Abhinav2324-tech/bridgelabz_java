/*
 * Medium: Use an integer operator lambda to adjust each student mark. Add
 * bonus marks but cap the result at 100.
 */
package com.bridgelabz.java_lambdas;

import java.util.List;
import java.util.ArrayList;
import java.util.function.IntUnaryOperator;

public class ApplyScoreAdjustment {
    static List<Integer> adjust(List<Integer> marks, IntUnaryOperator rule) {
        List<Integer> adjusted = new ArrayList<>();
        // Apply the same rule to every mark and keep the original list unchanged.
        for (int mark : marks) {
            adjusted.add(rule.applyAsInt(mark));
        }
        return adjusted;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var marks = List.of(48, 75, 99);
        var result = adjust(marks, mark -> Math.min(100, mark + 5));
        assert result.equals(List.of(53, 80, 100));
        System.out.println(result);
    }
}
