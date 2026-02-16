package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class User {
    private final String userId;
    private final String name;
    private final String email;
    private final List<Artist> followedArtists = new ArrayList<>();
    private final List<Song> listeningHistory = new ArrayList<>();

    public User(String userId, String name, String email) {
        this.userId = Objects.requireNonNull(userId, "userId cannot be null");
        this.name = Objects.requireNonNull(name, "name cannot be null");
        this.email = Objects.requireNonNull(email, "email cannot be null");
    }

    public void followArtist(Artist artist) {
        if (artist != null && !followedArtists.contains(artist)) {
            followedArtists.add(artist);
            artist.addFollower(this);
        }
    }

    public void addToHistory(Song song) {
        if (song != null) {
            listeningHistory.add(song);
        }
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<Artist> getFollowedArtists() {
        return Collections.unmodifiableList(followedArtists);
    }

    public List<Song> getListeningHistory() {
        return Collections.unmodifiableList(listeningHistory);
    }
}
