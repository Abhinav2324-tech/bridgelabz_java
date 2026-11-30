/*
 * Hard: Join two collections whose elements may have different types by
 * extracting a common key. Emit every matching pair, including duplicates,
 * in left input order and then right input order. Use a hash index to avoid
 * repeatedly scanning the full right collection.
 */
package com.bridgelabz.java_generics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;

public class GenericHashJoin {
    private record Member(int id, String name) {}
    private record Loan(int memberId, String title) {}

    public static <L, R, K, O> List<O> join(
            Iterable<? extends L> left, Iterable<? extends R> right,
            Function<? super L, ? extends K> leftKey, Function<? super R, ? extends K> rightKey,
            BiFunction<? super L, ? super R, ? extends O> project) {
        // Look up the or default used by this operation.
        Map<K, List<R>> rightIndex = new HashMap<>();
        // Keep each key's right-side rows in their original order.
        for (R row : right) {
            rightIndex.computeIfAbsent(rightKey.apply(row), key -> new ArrayList<>()).add(row);
        }

        List<O> result = new ArrayList<>();
        // Each left row pairs with every right row that shares its key.
        for (L leftRow : left) {
            for (R rightRow : rightIndex.getOrDefault(leftKey.apply(leftRow), List.of())) {
                result.add(project.apply(leftRow, rightRow));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        List<Member> members = List.of(new Member(2, "Mira"), new Member(1, "Dev"), new Member(3, "Ira"));
        List<Loan> loans = List.of(new Loan(1, "Networks"), new Loan(2, "Java"), new Loan(2, "Algorithms"));
        List<String> result = join(members, loans, Member::id, Loan::memberId,
                                   (member, loan) -> member.name() + " borrowed " + loan.title());
        assert result.equals(List.of("Mira borrowed Java", "Mira borrowed Algorithms", "Dev borrowed Networks"));
        System.out.println(result);
    }
}
