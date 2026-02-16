package strategy;

import model.Song;
import model.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CollaborativeFilteringStrategy implements RecommendationStrategy {
    @Override
    public List<Song> recommendSongs(User user, List<Song> catalog) {
        List<Song> unseen = new ArrayList<>();
        for (Song song : catalog) {
            if (!user.getListeningHistory().contains(song)) {
                unseen.add(song);
            }
        }
        unseen.sort(Comparator.comparingInt(Song::getPlayCount).reversed());
        return unseen.stream().limit(10).toList();
    }

    @Override
    public String getStrategyName() {
        return "Collaborative Filtering";
    }
}
