package model;

import java.util.Objects;

public class Song {
    private final String songId;
    private final String title;
    private final Artist artist;
    private final String genre;
    private final int duration;
    private int playCount;

    public Song(String songId, String title, Artist artist, String genre, int duration) {
        this.songId = Objects.requireNonNull(songId, "songId cannot be null");
        this.title = Objects.requireNonNull(title, "title cannot be null");
        this.artist = Objects.requireNonNull(artist, "artist cannot be null");
        this.genre = Objects.requireNonNull(genre, "genre cannot be null");
        this.duration = duration;
    }

    public void incrementPlayCount() {
        playCount++;
    }

    public String getSongId() {
        return songId;
    }

    public String getTitle() {
        return title;
    }

    public Artist getArtist() {
        return artist;
    }

    public String getGenre() {
        return genre;
    }

    public int getDuration() {
        return duration;
    }

    public int getPlayCount() {
        return playCount;
    }
}
