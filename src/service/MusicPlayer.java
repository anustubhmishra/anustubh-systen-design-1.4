package service;

import model.Song;
import model.User;
import observer.PlayerObserver;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class MusicPlayer {
    private static MusicPlayer instance;
    private Song currentSong;
    private int volume;
    private boolean isPlaying;
    private final Queue<Song> playQueue;
    private final List<PlayerObserver> observers;

    private MusicPlayer() {
        this.volume = 50;
        this.playQueue = new LinkedList<>();
        this.observers = new ArrayList<>();
    }

    public static synchronized MusicPlayer getInstance() {
        if (instance == null) {
            instance = new MusicPlayer();
        }
        return instance;
    }

    public void play(Song song, User listener) {
        if (song == null) {
            return;
        }
        currentSong = song;
        isPlaying = true;
        song.incrementPlayCount();
        if (listener != null) {
            listener.addToHistory(song);
        }
        notifyObservers("Now playing: " + song.getTitle());
    }

    public void pause() {
        isPlaying = false;
        notifyObservers("Playback paused");
    }

    public void addToQueue(Song song) {
        if (song != null) {
            playQueue.add(song);
            notifyObservers("Added to queue: " + song.getTitle());
        }
    }

    public void next(User listener) {
        if (!playQueue.isEmpty()) {
            play(playQueue.poll(), listener);
        }
    }

    public void addObserver(PlayerObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(String message) {
        for (PlayerObserver observer : observers) {
            observer.update(message);
        }
    }

    public Song getCurrentSong() {
        return currentSong;
    }

    public int getVolume() {
        return volume;
    }

    public boolean isPlaying() {
        return isPlaying;
    }
}
