/*
 * Medium: Count primes up to a limit by marking multiples from each prime's
 * square. Use O(n log log n) time and O(n) space.
 */
package com.bridgelabz.java_complexity;

public class SievePrimeCounter {
    static int count(int limit) {
        if (limit < 2) {
            return 0;
        }
        boolean[] composite = new boolean[Math.addExact(limit, 1)];
        for (int prime = 2; prime <= limit / prime; prime++) {
            if (!composite[prime]) {
                // Smaller multiples were already marked by an earlier factor.
                for (long multiple = (long) prime * prime; multiple <= limit; multiple += prime) {
                    composite[(int) multiple] = true;
                }
            }
        }
        int count = 0;
        for (int value = 2; value <= limit; value++) {
            if (!composite[value]) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int result = count(100);
        assert result == 25 && count(2) == 1 && count(1) == 0;
        System.out.println(result);
    }
}
