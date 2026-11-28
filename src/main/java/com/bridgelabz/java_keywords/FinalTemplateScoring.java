/*
 * Medium: Use final to lock down a shared scoring algorithm and protected
 * hooks to customize category bonuses. Reject negative scores before subclass
 * logic runs.
 */
package com.bridgelabz.java_keywords;

public class FinalTemplateScoring {
    abstract static class Scorer {
        final long score(int correct, int total) {
            if (correct < 0 || total < 1 || correct > total) {
                throw new IllegalArgumentException("Invalid score inputs");
            }
            // All subclasses use the same floor-percentage calculation.
            return correct * 100L / total + bonus(correct, total);
        }

        protected abstract int bonus(int correct, int total);
    }

    static final class BonusForPerfect extends Scorer {
        @Override
        protected int bonus(int correct, int total) {
            return correct == total ? 10 : 0;
        }
    }

    static final class Participation extends Scorer {
        @Override
        protected int bonus(int correct, int total) {
            return 5;
        }
    }

    public static void main(String[] args) {
        Scorer perfect = new BonusForPerfect();
        Scorer participation = new Participation();
        assert perfect.score(5, 5) == 110 && perfect.score(4, 5) == 80;
        assert participation.score(4, 5) == 85;
        System.out.println(participation.score(4, 5));
    }
}
