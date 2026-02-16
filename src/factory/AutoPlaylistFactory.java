package factory;

import model.Playlist;
import model.Song;
import model.User;

import java.util.List;

public class AutoPlaylistFactory implements PlaylistFactory {
    private final String playlistType;
    private final List<Song> catalog;

    public AutoPlaylistFactory(String playlistType, List<Song> catalog) {
        this.playlistType = playlistType;
        this.catalog = catalog;
    }

    @Override
    public Playlist createPlaylist(String name, User creator) {
        Playlist playlist = new UserPlaylistFactory().createPlaylist(name, creator);

        int limit = switch (playlistType) {
            case "top-hits" -> 5;
            case "recently-played" -> Math.min(creator.getListeningHistory().size(), 5);
            default -> 3;
        };

        List<Song> source = "recently-played".equals(playlistType) ? creator.getListeningHistory() : catalog;
        for (int i = 0; i < Math.min(limit, source.size()); i++) {
            playlist.addSong(source.get(i));
        }
        return playlist;
    }
}
