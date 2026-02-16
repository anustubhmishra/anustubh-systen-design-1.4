package strategy;

import model.Artist;
import model.Song;
import model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ArtistBasedStrategy implements RecommendationStrategy {
    @Override
    public List<Song> recommendSongs(User user, List<Song> catalog) {
        Set<Artist> followed = user.getFollowedArtists().stream().collect(Collectors.toSet());
        List<Song> recommendations = new ArrayList<>();
        for (Song song : catalog) {
            if (followed.contains(song.getArtist())) {
                recommendations.add(song);
            }
        }
        return recommendations.stream().limit(10).toList();
    }

    @Override
    public String getStrategyName() {
        return "Artist-Based Recommendations";
    }
}
