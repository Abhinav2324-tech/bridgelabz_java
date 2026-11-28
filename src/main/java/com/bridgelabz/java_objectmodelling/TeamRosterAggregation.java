/*
 * Medium: Represent a team that aggregates independently existing players.
 * Move a player between teams only if the source contains the player and the
 * target has room.
 */
package com.bridgelabz.java_objectmodelling;

import java.util.LinkedHashSet;
import java.util.Set;

public class TeamRosterAggregation {
    record Player(String id) {}

    private final int capacity;
    private final Set<Player> players = new LinkedHashSet<>();

    TeamRosterAggregation(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
    }

    boolean join(Player player) {
        return players.size() < capacity && players.add(player);
    }

    boolean transfer(Player player, TeamRosterAggregation target) {
        // Establish the destination association before dropping the source association.
        if (!players.contains(player) || !target.join(player)) {
            return false;
        }
        players.remove(player);
        return true;
    }

    public static void main(String[] args) {
        var north = new TeamRosterAggregation(2);
        var south = new TeamRosterAggregation(1);
        var player = new Player("P1");
        var other = new Player("P2");
        north.join(player);
        south.join(other);
        boolean refused = north.transfer(player, south);
        assert !refused && north.players.contains(player);
        var west = new TeamRosterAggregation(1);
        boolean moved = north.transfer(player, west);
        assert moved && !north.players.contains(player) && west.players.contains(player);
        System.out.println(west.players);
    }
}
