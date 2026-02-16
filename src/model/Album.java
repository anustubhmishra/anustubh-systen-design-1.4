package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Album {
    private final String albumId;
    private final String title;
    private final LocalDate releaseDate;
    private final List<Song> songs = new ArrayList<>();

    public Album(String albumId, String title, LocalDate releaseDate) {
        this.albumId = Objects.requireNonNull(albumId, "albumId cannot be null");
        this.title = Objects.requireNonNull(title, "title cannot be null");
        this.releaseDate = Objects.requireNonNull(releaseDate, "releaseDate cannot be null");
    }

    public void addSong(Song song) {
        if (song != null && !songs.contains(song)) {
            songs.add(song);
        }
    }

    public String getAlbumId() {
        return albumId;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public List<Song> getSongs() {
        return Collections.unmodifiableList(songs);
    }
}
