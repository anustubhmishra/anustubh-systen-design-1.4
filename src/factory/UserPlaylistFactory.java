package factory;

import model.Playlist;
import model.User;

import java.util.Date;
import java.util.UUID;

public class UserPlaylistFactory implements PlaylistFactory {
    @Override
    public Playlist createPlaylist(String name, User creator) {
        Playlist playlist = new Playlist();
        playlist.setPlaylistId("PL-" + UUID.randomUUID().toString().substring(0, 8));
        playlist.setName(name);
        playlist.setCreatedBy(creator);
        playlist.setCreatedAt(new Date());
        return playlist;
    }
}
