import factory.AutoPlaylistFactory;
import factory.PlaylistFactory;
import factory.UserPlaylistFactory;
import model.Album;
import model.Artist;
import model.Playlist;
import model.Song;
import model.User;
import observer.PlaybackLoggerObserver;
import observer.UserNotificationObserver;
import service.MusicPlayer;
import service.PerformanceOptimizedMusicService;
import service.RecommendationService;
import strategy.ArtistBasedStrategy;
import strategy.GenreBasedStrategy;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Music Streaming Service LLD ===\n");

        User user1 = new User("U001", "Alice", "alice@email.com");
        Artist artist1 = new Artist("A001", "Taylor Swift", "Pop");

        Song song1 = new Song("S001", "Love Story", artist1, "Pop", 235);
        Song song2 = new Song("S002", "Shake It Off", artist1, "Pop", 219);
        Song song3 = new Song("S003", "Blank Space", artist1, "Pop", 231);
        List<Song> catalog = Arrays.asList(song1, song2, song3);

        Album album = new Album("AL-1", "1989", LocalDate.of(2014, 10, 27));
        album.addSong(song2);
        artist1.releaseAlbum(album);

        MusicPlayer player = MusicPlayer.getInstance();
        player.addObserver(new UserNotificationObserver(user1));
        player.addObserver(new PlaybackLoggerObserver());

        player.play(song1, user1);

        PlaylistFactory factory = new UserPlaylistFactory();
        Playlist myPlaylist = factory.createPlaylist("Workout Mix", user1);
        myPlaylist.addSong(song2);
        myPlaylist.addSong(song3);
        System.out.println("\nCreated playlist: " + myPlaylist.getName() + " (ID: " + myPlaylist.getPlaylistId() + ")");
        System.out.println("Added " + myPlaylist.getSongs().size() + " songs to playlist");

        PlaylistFactory autoFactory = new AutoPlaylistFactory("top-hits", catalog);
        Playlist auto = autoFactory.createPlaylist("Auto Top Hits", user1);
        System.out.println("Auto playlist songs: " + auto.getSongs().size());

        RecommendationService recService = new RecommendationService();
        recService.setStrategy(new GenreBasedStrategy());
        List<Song> recommendations = recService.getRecommendations(user1, catalog);
        System.out.println("\n=== Recommendations ===");
        System.out.println("Strategy: " + recService.getCurrentStrategyName());
        System.out.println("Recommended " + recommendations.size() + " songs based on your listening history");

        recService.setStrategy(new ArtistBasedStrategy());
        user1.followArtist(artist1);
        System.out.println("\n" + user1.getName() + " is now following " + artist1.getName());
        System.out.println("Artist strategy rec count: " + recService.getRecommendations(user1, catalog).size());

        PerformanceOptimizedMusicService perfService = new PerformanceOptimizedMusicService(recService);
        perfService.cacheSong(song1);
        System.out.println("\n=== Performance Test ===");
        long startTime = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) {
            player.addToQueue(song1);
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Time to add 1000 songs to queue: " + (endTime - startTime) + "ms");
        System.out.println("Lazy-load sample size: " + perfService.getPlaylistSongsLazily(myPlaylist.getSongs(), 0, 1).size());

        System.out.println("\n=== Summary ===");
        System.out.println("• Singleton: MusicPlayer has single instance");
        System.out.println("• Factory: Created UserPlaylist and AutoPlaylist successfully");
        System.out.println("• Observer: Notifications sent for playback events");
        System.out.println("• Strategy: Recommendations generated with switchable strategies");
        System.out.println("• SOLID: Responsibilities split across model/service/factory/strategy/observer");
    }
}
