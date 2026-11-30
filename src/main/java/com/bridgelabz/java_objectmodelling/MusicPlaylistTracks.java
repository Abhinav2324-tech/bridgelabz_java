/*
 * Medium: Model playlists that hold references to independent tracks. Add the
 * same track to two playlists, then remove it from one.
 */
package com.bridgelabz.java_objectmodelling;

import java.util.ArrayList;
import java.util.List;

public class MusicPlaylistTracks {
    static class Track {
        final String name;

        Track(String name) {
            // Store the values needed by the track.
            this.name = name;
        }
    }

    static class Playlist {
        final String name;
        private final List<Track> tracks = new ArrayList<>();

        Playlist(String name) {
            // Store the values needed by the playlist.
            this.name = name;
        }

        void add(Track item) {
            if (!tracks.contains(item)) {
                tracks.add(item);
            }
        }

        void remove(Track item) {
            // Remove only the current object's association with the shared item.
            tracks.remove(item);
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Track first = new Track("Warmup");
        Playlist a = new Playlist("Morning");
        Playlist b = new Playlist("Evening");
        a.add(first);
        a.add(new Track("Finale"));
        b.add(first);
        a.remove(first);
        assert !a.tracks.contains(first) && b.tracks.contains(first);
        System.out.println(b.name + ": " + b.tracks.get(0).name);
    }
}
