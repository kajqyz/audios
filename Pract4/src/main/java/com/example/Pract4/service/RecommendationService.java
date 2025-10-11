package com.example.Pract4.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationService {
    
    @Autowired
    private AnalyticsService analyticsService;
    
    private final Map<String, List<String>> userPreferences = new HashMap<>();
    private final Map<String, List<String>> trackGenres = new HashMap<>();
    private final Map<String, List<String>> artistGenres = new HashMap<>();
    
    public RecommendationService() {
        initializeData();
    }
    
    private void initializeData() {
        trackGenres.put("track1", Arrays.asList("pop", "dance"));
        trackGenres.put("track2", Arrays.asList("rock", "alternative"));
        trackGenres.put("track3", Arrays.asList("hip-hop", "rap"));
        trackGenres.put("track4", Arrays.asList("electronic", "edm"));
        trackGenres.put("track5", Arrays.asList("jazz", "blues"));
        trackGenres.put("track6", Arrays.asList("classical", "orchestral"));
        trackGenres.put("track7", Arrays.asList("country", "folk"));
        trackGenres.put("track8", Arrays.asList("reggae", "ska"));
        trackGenres.put("track9", Arrays.asList("metal", "heavy"));
        trackGenres.put("track10", Arrays.asList("indie", "alternative"));
        
        artistGenres.put("Taylor Swift", Arrays.asList("pop", "country", "folk"));
        artistGenres.put("Billie Eilish", Arrays.asList("alternative", "indie", "pop"));
        artistGenres.put("Drake", Arrays.asList("hip-hop", "rap", "r&b"));
        artistGenres.put("The Weeknd", Arrays.asList("r&b", "pop", "electronic"));
        artistGenres.put("Adele", Arrays.asList("pop", "soul", "ballad"));
        artistGenres.put("Ed Sheeran", Arrays.asList("pop", "folk", "acoustic"));
        artistGenres.put("Ariana Grande", Arrays.asList("pop", "r&b", "dance"));
        artistGenres.put("Post Malone", Arrays.asList("hip-hop", "pop", "rock"));
        artistGenres.put("Dua Lipa", Arrays.asList("pop", "dance", "disco"));
        artistGenres.put("Harry Styles", Arrays.asList("pop", "rock", "indie"));
    }
    
    public List<Recommendation> getRecommendations(String userId) {
        List<Recommendation> recommendations = new ArrayList<>();
        
        AnalyticsService.UserAnalytics analytics = analyticsService.getUserAnalytics(userId);
        
        List<Recommendation> basedOnHistory = getRecommendationsBasedOnHistory(userId, analytics);
        recommendations.addAll(basedOnHistory);
        
        List<Recommendation> basedOnPopularity = getRecommendationsBasedOnPopularity();
        recommendations.addAll(basedOnPopularity);
        
        List<Recommendation> basedOnTime = getRecommendationsBasedOnTime();
        recommendations.addAll(basedOnTime);
        
        List<Recommendation> newReleases = getNewReleasesRecommendations();
        recommendations.addAll(newReleases);
        return recommendations.stream()
            .distinct()
            .sorted((r1, r2) -> Double.compare(r2.getRelevanceScore(), r1.getRelevanceScore()))
            .limit(20)
            .collect(Collectors.toList());
    }
    
    private List<Recommendation> getRecommendationsBasedOnHistory(String userId, AnalyticsService.UserAnalytics analytics) {
        List<Recommendation> recommendations = new ArrayList<>();
        
        for (AnalyticsService.TrackStat trackStat : analytics.getTopTracks()) {
            String trackId = trackStat.getTrackId();
            List<String> genres = trackGenres.getOrDefault(trackId, new ArrayList<>());
            for (Map.Entry<String, List<String>> entry : trackGenres.entrySet()) {
                if (!entry.getKey().equals(trackId)) {
                    List<String> otherGenres = entry.getValue();
                    double similarity = calculateGenreSimilarity(genres, otherGenres);
                    
                    if (similarity > 0.3) {
                        recommendations.add(new Recommendation(
                            entry.getKey(),
                            "Похожая музыка",
                            "Рекомендуем на основе ваших предпочтений",
                            RecommendationType.SIMILAR_MUSIC,
                            similarity
                        ));
                    }
                }
            }
        }
        
        return recommendations;
    }
    
    private List<Recommendation> getRecommendationsBasedOnPopularity() {
        List<Recommendation> recommendations = new ArrayList<>();
        
        AnalyticsService.GlobalAnalytics globalAnalytics = analyticsService.getGlobalAnalytics();
        
        for (AnalyticsService.TrackStat trackStat : globalAnalytics.getTopTracks()) {
            if (trackStat.getPlayCount() > 100) {
                recommendations.add(new Recommendation(
                    trackStat.getTrackId(),
                    "Популярная музыка",
                    "Топ трек среди всех пользователей",
                    RecommendationType.POPULAR,
                    0.8
                ));
            }
        }
        
        return recommendations;
    }
    
    private List<Recommendation> getRecommendationsBasedOnTime() {
        List<Recommendation> recommendations = new ArrayList<>();
        
        int hour = java.time.LocalTime.now().getHour();
        
        if (hour >= 6 && hour < 12) {
            recommendations.add(new Recommendation(
                "morning_track1",
                "Утренняя музыка",
                "Энергичная музыка для начала дня",
                RecommendationType.MORNING,
                0.7
            ));
        } else if (hour >= 12 && hour < 18) {
            recommendations.add(new Recommendation(
                "day_track1",
                "Дневная музыка",
                "Идеальная музыка для работы",
                RecommendationType.DAYTIME,
                0.7
            ));
        } else if (hour >= 18 && hour < 22) {
            recommendations.add(new Recommendation(
                "evening_track1",
                "Вечерняя музыка",
                "Расслабляющая музыка для вечера",
                RecommendationType.EVENING,
                0.7
            ));
        } else {
            recommendations.add(new Recommendation(
                "night_track1",
                "Ночная музыка",
                "Спокойная музыка для ночи",
                RecommendationType.NIGHT,
                0.7
            ));
        }
        
        return recommendations;
    }
    
    private List<Recommendation> getNewReleasesRecommendations() {
        List<Recommendation> recommendations = new ArrayList<>();
        
        recommendations.add(new Recommendation(
            "new_release1",
            "Новый релиз",
            "Только что вышедший трек",
            RecommendationType.NEW_RELEASE,
            0.9
        ));
        
        recommendations.add(new Recommendation(
            "new_release2",
            "Новый альбом",
            "Свежий альбом от популярного артиста",
            RecommendationType.NEW_RELEASE,
            0.85
        ));
        
        return recommendations;
    }
    
    private double calculateGenreSimilarity(List<String> genres1, List<String> genres2) {
        if (genres1.isEmpty() || genres2.isEmpty()) {
            return 0.0;
        }
        
        Set<String> set1 = new HashSet<>(genres1);
        Set<String> set2 = new HashSet<>(genres2);
        
        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        
        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);
        
        return (double) intersection.size() / union.size();
    }
    
    public void updateUserPreferences(String userId, String trackId, boolean liked) {
        List<String> preferences = userPreferences.computeIfAbsent(userId, k -> new ArrayList<>());
        
        if (liked) {
            List<String> genres = trackGenres.getOrDefault(trackId, new ArrayList<>());
            preferences.addAll(genres);
        }
        
        if (preferences.size() > 50) {
            preferences = preferences.subList(preferences.size() - 50, preferences.size());
            userPreferences.put(userId, preferences);
        }
    }
    
    public List<Recommendation> getTrendingRecommendations() {
        List<Recommendation> recommendations = new ArrayList<>();
        
        recommendations.add(new Recommendation(
            "trending1",
            "Тренд #1",
            "Самая популярная музыка на этой неделе",
            RecommendationType.TRENDING,
            0.95
        ));
        
        recommendations.add(new Recommendation(
            "trending2",
            "Тренд #2",
            "Быстро набирающая популярность музыка",
            RecommendationType.TRENDING,
            0.9
        ));
        
        return recommendations;
    }
    
    public static class Recommendation {
        private String trackId;
        private String title;
        private String description;
        private RecommendationType type;
        private double relevanceScore;
        
        public Recommendation(String trackId, String title, String description, RecommendationType type, double relevanceScore) {
            this.trackId = trackId;
            this.title = title;
            this.description = description;
            this.type = type;
            this.relevanceScore = relevanceScore;
        }
        
        public String getTrackId() { return trackId; }
        public String getTitle() { return title; }
        public String getDescription() { return description; }
        public RecommendationType getType() { return type; }
        public double getRelevanceScore() { return relevanceScore; }
        
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Recommendation that = (Recommendation) o;
            return Objects.equals(trackId, that.trackId);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(trackId);
        }
    }
    
    public enum RecommendationType {
        SIMILAR_MUSIC,
        POPULAR,
        MORNING,
        DAYTIME,
        EVENING,
        NIGHT,
        NEW_RELEASE,
        TRENDING,
        ARTIST_BASED,
        GENRE_BASED
    }
}
