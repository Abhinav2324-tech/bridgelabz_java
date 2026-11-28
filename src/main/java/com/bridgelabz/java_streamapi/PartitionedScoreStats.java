/*
 * Medium: Partition scores at a passing threshold and summarize count, sum,
 * min, max, and average independently for each group.
 */
package com.bridgelabz.java_streamapi;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitionedScoreStats {
    static Map<Boolean, IntSummaryStatistics> summarize(List<Integer> scores, int passMark) {
        // partitioningBy supplies both groups even when one has no observations.
        return scores.stream().collect(Collectors.partitioningBy(score -> score >= passMark,
                Collectors.summarizingInt(Integer::intValue)));
    }

    public static void main(String[] args) {
        var result = summarize(List.of(59, 60, 80, 40), 60);
        assert result.get(true).getAverage() == 70 && result.get(false).getSum() == 99;
        assert summarize(List.of(99), 60).get(false).getCount() == 0;
        System.out.println(result);
    }
}
