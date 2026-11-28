/*
 * Medium: Track a playlist's current song by object state. Allow relative
 * navigation with wraparound and preserve the selected song when another is
 * removed.
 */
package com.bridgelabz.class_and_objects.Level_2;

import java.util.ArrayList;
import java.util.List;

public class PlaylistNavigator {
    private final List<String> tracks;
    private int current;

    PlaylistNavigator(List<String> songs) {
        tracks = new ArrayList<>(List.copyOf(songs));
    }

    String move(int steps) {
        if (tracks.isEmpty()) {
            throw new IllegalStateException("Playlist is empty");
        }
        current = Math.floorMod((long) current + steps, tracks.size());
        return tracks.get(current);
    }

    void remove(int index) {
        tracks.remove(index);
        // A deletion before the selection shifts that song left by one slot.
        if (index < current) {
            current--;
        }
        if (current >= tracks.size()) {
            current = 0;
        }
    }

    public static void main(String[] args) {
        var player = new PlaylistNavigator(List.of("A", "B", "C", "D"));
        String first = player.move(-1);
        player.remove(1);
        String retained = player.move(0);
        String wrapped = player.move(1);
        assert first.equals("D") && retained.equals("D") && wrapped.equals("A");
        System.out.println(wrapped);
    }
}
