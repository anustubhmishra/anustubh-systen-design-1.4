package strategy;

import model.Song;
import model.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GenreBasedStrategy implements RecommendationStrategy {
    @Override
    public List<Song> recommendSongs(User user, List<Song> catalog) {
        Map<String, Integer> genreCount = new HashMap<>();
        for (Song song : user.getListeningHistory()) {
            genreCount.merge(song.getGenre(), 1, Integer::sum);
        }

        String favoriteGenre = genreCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("");

        List<Song> recommendations = new ArrayList<>();
        for (Song song : catalog) {
            if (song.getGenre().equalsIgnoreCase(favoriteGenre)) {
                recommendations.add(song);
            }
        }
        recommendations.sort(Comparator.comparingInt(Song::getPlayCount).reversed());
        return recommendations.stream().limit(10).toList();
    }

    @Override
    public String getStrategyName() {
        return "Genre-Based Recommendations";
    }
}
