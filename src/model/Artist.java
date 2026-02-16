package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Artist {
    private final String artistId;
    private final String name;
    private final String genre;
    private final List<User> followers = new ArrayList<>();
    private final List<Album> albums = new ArrayList<>();

    public Artist(String artistId, String name, String genre) {
        this.artistId = Objects.requireNonNull(artistId, "artistId cannot be null");
        this.name = Objects.requireNonNull(name, "name cannot be null");
        this.genre = Objects.requireNonNull(genre, "genre cannot be null");
    }

    public void addFollower(User user) {
        if (user != null && !followers.contains(user)) {
            followers.add(user);
        }
    }

    public void releaseAlbum(Album album) {
        if (album != null && !albums.contains(album)) {
            albums.add(album);
            notifyFollowers("New album released: " + album.getTitle());
        }
    }

    private void notifyFollowers(String message) {
        for (User follower : followers) {
            System.out.println("Notification to " + follower.getName() + ": " + name + " - " + message);
        }
    }

    public String getArtistId() {
        return artistId;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public List<User> getFollowers() {
        return Collections.unmodifiableList(followers);
    }

    public List<Album> getAlbums() {
        return Collections.unmodifiableList(albums);
    }
}
