package service;

import model.Song;
import model.User;
import util.LRUCache;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

public class PerformanceOptimizedMusicService {
    private final Map<String, Song> songCache = new LRUCache<>(1000);
    private final Map<String, User> userMap = new ConcurrentHashMap<>();
    private final Map<String, List<Song>> artistSongsMap = new ConcurrentHashMap<>();
    private final RecommendationService recommendationService;

    public PerformanceOptimizedMusicService(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    public void cacheSong(Song song) {
        songCache.put(song.getSongId(), song);
    }

    public Song getCachedSong(String songId) {
        return songCache.get(songId);
    }

    public List<Song> getPlaylistSongsLazily(List<Song> songs, int start, int limit) {
        int safeStart = Math.max(start, 0);
        int end = Math.min(safeStart + limit, songs.size());
        if (safeStart >= end) {
            return List.of();
        }
        return new ArrayList<>(songs.subList(safeStart, end));
    }

    public CompletableFuture<List<Song>> getRecommendationsAsync(User user, List<Song> catalog) {
        return CompletableFuture.supplyAsync(() -> recommendationService.getRecommendations(user, catalog));
    }

    public void indexUser(User user) {
        userMap.put(user.getUserId(), user);
    }

    public void indexArtistSongs(String artistId, List<Song> songs) {
        artistSongsMap.put(artistId, songs);
    }
}
