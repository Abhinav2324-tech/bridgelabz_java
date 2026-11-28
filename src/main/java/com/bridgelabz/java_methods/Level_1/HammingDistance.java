/*
 * Medium: Compute the number of differing bit positions between two 32-bit
 * integers and reuse the bit counter in a separate helper.
 */
package com.bridgelabz.java_methods.Level_1;

public class HammingDistance {
    static int distance(int left, int right) {
        return countOnes(left ^ right);
    }

    private static int countOnes(int bits) {
        int count = 0;
        // Subtracting one and applying AND clears the lowest set bit.
        while (bits != 0) {
            bits &= bits - 1;
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        assert distance(0, -1) == 32 && distance(7, 7) == 0;
        int result = distance(1, 4);
        assert result == 2;
        System.out.println(result);
    }
}
