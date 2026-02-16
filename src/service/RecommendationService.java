package service;

import model.Song;
import model.User;
import strategy.GenreBasedStrategy;
import strategy.RecommendationStrategy;

import java.util.List;

public class RecommendationService {
    private RecommendationStrategy strategy;

    public void setStrategy(RecommendationStrategy strategy) {
        this.strategy = strategy;
    }

    public List<Song> getRecommendations(User user, List<Song> catalog) {
        if (strategy == null) {
            strategy = new GenreBasedStrategy();
        }
        return strategy.recommendSongs(user, catalog);
    }

    public String getCurrentStrategyName() {
        return strategy == null ? "Genre-Based Recommendations" : strategy.getStrategyName();
    }
}
