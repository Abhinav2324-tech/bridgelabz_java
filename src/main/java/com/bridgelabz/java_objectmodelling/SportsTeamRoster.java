/*
 * Medium: Model teams that hold references to independent players. Add the
 * same player to two teams, then remove it from one.
 */
package com.bridgelabz.java_objectmodelling;

import java.util.ArrayList;
import java.util.List;

public class SportsTeamRoster {
    static class Player {
        final String name;

        Player(String name) {
            // Store the values needed by the player.
            this.name = name;
        }
    }

    static class Team {
        final String name;
        private final List<Player> players = new ArrayList<>();

        Team(String name) {
            // Store the values needed by the team.
            this.name = name;
        }

        void add(Player item) {
            if (!players.contains(item)) {
                players.add(item);
            }
        }

        void remove(Player item) {
            // Remove only the current object's association with the shared item.
            players.remove(item);
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Player first = new Player("Anu");
        Team a = new Team("Blue");
        Team b = new Team("Red");
        a.add(first);
        a.add(new Player("Ravi"));
        b.add(first);
        a.remove(first);
        assert !a.players.contains(first) && b.players.contains(first);
        System.out.println(b.name + ": " + b.players.get(0).name);
    }
}
