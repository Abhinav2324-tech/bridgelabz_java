/*
 * Medium: Coordinate book availability through a catalog of copy IDs and
 * borrower names. Only the current borrower can return a copy.
 */
package com.bridgelabz.class_and_objects.Level_2;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LendingDesk {
    private final Set<String> catalog = new HashSet<>();
    private final Map<String, String> loans = new HashMap<>();

    void register(String copyId) {
        if (copyId.isBlank() || !catalog.add(copyId)) {
            throw new IllegalArgumentException("Blank or duplicate copy ID");
        }
    }

    boolean borrow(String copyId, String borrower) {
        if (borrower.isBlank() || !catalog.contains(copyId)) {
            throw new IllegalArgumentException("Unknown copy ID or blank borrower");
        }
        // putIfAbsent preserves the active borrower when another request arrives.
        return loans.putIfAbsent(copyId, borrower) == null;
    }

    boolean returnCopy(String copyId, String borrower) {
        return loans.remove(copyId, borrower);
    }

    int available() {
        return catalog.size() - loans.size();
    }

    public static void main(String[] args) {
        var desk = new LendingDesk();
        desk.register("X");
        desk.register("Y");
        boolean first = desk.borrow("X", "Ira");
        boolean duplicate = desk.borrow("X", "Mira");
        boolean wrongReturn = desk.returnCopy("X", "Mira");
        boolean returned = desk.returnCopy("X", "Ira");
        assert first && !duplicate && !wrongReturn && returned && desk.available() == 2;
        System.out.println(desk.available());
    }
}
