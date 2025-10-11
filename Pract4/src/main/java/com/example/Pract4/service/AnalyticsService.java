package com.example.Pract4.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {
    
    private final Map<String, List<PlayEvent>> playEvents = new ConcurrentHashMap<>();
    private final Map<String, List<SearchEvent>> searchEvents = new ConcurrentHashMap<>();
    private final Map<String, UserActivity> userActivities = new ConcurrentHashMap<>();
    
    public void recordPlayEvent(String userId, String trackId, String trackName, String artistName) {
        PlayEvent event = new PlayEvent(userId, trackId, trackName, artistName, LocalDateTime.now());
        playEvents.computeIfAbsent(userId, k -> new ArrayList<>()).add(event);
        
        updateUserActivity(userId, "PLAY");
    }
    
    public void recordSearchEvent(String userId, String query, List<String> results) {
        SearchEvent event = new SearchEvent(userId, query, results, LocalDateTime.now());
        searchEvents.computeIfAbsent(userId, k -> new ArrayList<>()).add(event);
        
        updateUserActivity(userId, "SEARCH");
    }
    
    public void recordUserLogin(String userId) {
        updateUserActivity(userId, "LOGIN");
    }
    
    public void recordUserLogout(String userId) {
        updateUserActivity(userId, "LOGOUT");
    }
    
    private void updateUserActivity(String userId, String action) {
        userActivities.computeIfAbsent(userId, k -> new UserActivity(userId))
            .addActivity(action, LocalDateTime.now());
    }
    
    public UserAnalytics getUserAnalytics(String userId) {
        List<PlayEvent> userPlays = playEvents.getOrDefault(userId, new ArrayList<>());
        List<SearchEvent> userSearches = searchEvents.getOrDefault(userId, new ArrayList<>());
        UserActivity activity = userActivities.getOrDefault(userId, new UserActivity(userId));
        
        Map<String, Long> trackCounts = userPlays.stream()
            .collect(Collectors.groupingBy(PlayEvent::getTrackId, Collectors.counting()));
        
        List<TrackStat> topTracks = trackCounts.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .limit(10)
            .map(entry -> {
                PlayEvent firstPlay = userPlays.stream()
                    .filter(p -> p.getTrackId().equals(entry.getKey()))
                    .findFirst()
                    .orElse(null);
                return new TrackStat(
                    entry.getKey(),
                    firstPlay != null ? firstPlay.getTrackName() : "Unknown",
                    firstPlay != null ? firstPlay.getArtistName() : "Unknown",
                    entry.getValue().intValue()
                );
            })
            .collect(Collectors.toList());
        
        Map<String, Long> searchCounts = userSearches.stream()
            .collect(Collectors.groupingBy(SearchEvent::getQuery, Collectors.counting()));
        
        List<SearchStat> topSearches = searchCounts.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .limit(5)
            .map(entry -> new SearchStat(entry.getKey(), entry.getValue().intValue()))
            .collect(Collectors.toList());
        
        return new UserAnalytics(
            userId,
            userPlays.size(),
            userSearches.size(),
            topTracks,
            topSearches,
            activity.getTotalSessions(),
            activity.getLastActivity()
        );
    }
    
    public GlobalAnalytics getGlobalAnalytics() {
        int totalPlays = playEvents.values().stream()
            .mapToInt(List::size)
            .sum();
        
        int totalSearches = searchEvents.values().stream()
            .mapToInt(List::size)
            .sum();
        
        int activeUsers = userActivities.size();
        
        Map<String, Long> globalTrackCounts = playEvents.values().stream()
            .flatMap(List::stream)
            .collect(Collectors.groupingBy(PlayEvent::getTrackId, Collectors.counting()));
        
        List<TrackStat> globalTopTracks = globalTrackCounts.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .limit(20)
            .map(entry -> {
                PlayEvent firstPlay = playEvents.values().stream()
                    .flatMap(List::stream)
                    .filter(p -> p.getTrackId().equals(entry.getKey()))
                    .findFirst()
                    .orElse(null);
                return new TrackStat(
                    entry.getKey(),
                    firstPlay != null ? firstPlay.getTrackName() : "Unknown",
                    firstPlay != null ? firstPlay.getArtistName() : "Unknown",
                    entry.getValue().intValue()
                );
            })
            .collect(Collectors.toList());
        
        return new GlobalAnalytics(
            totalPlays,
            totalSearches,
            activeUsers,
            globalTopTracks
        );
    }
    
    public static class PlayEvent {
        private String userId;
        private String trackId;
        private String trackName;
        private String artistName;
        private LocalDateTime timestamp;
        
        public PlayEvent(String userId, String trackId, String trackName, String artistName, LocalDateTime timestamp) {
            this.userId = userId;
            this.trackId = trackId;
            this.trackName = trackName;
            this.artistName = artistName;
            this.timestamp = timestamp;
        }
        
        public String getUserId() { return userId; }
        public String getTrackId() { return trackId; }
        public String getTrackName() { return trackName; }
        public String getArtistName() { return artistName; }
        public LocalDateTime getTimestamp() { return timestamp; }
    }
    
    public static class SearchEvent {
        private String userId;
        private String query;
        private List<String> results;
        private LocalDateTime timestamp;
        
        public SearchEvent(String userId, String query, List<String> results, LocalDateTime timestamp) {
            this.userId = userId;
            this.query = query;
            this.results = results;
            this.timestamp = timestamp;
        }
        
        public String getUserId() { return userId; }
        public String getQuery() { return query; }
        public List<String> getResults() { return results; }
        public LocalDateTime getTimestamp() { return timestamp; }
    }
    
    public static class UserActivity {
        private String userId;
        private List<ActivityEvent> activities;
        private LocalDateTime lastActivity;
        
        public UserActivity(String userId) {
            this.userId = userId;
            this.activities = new ArrayList<>();
            this.lastActivity = LocalDateTime.now();
        }
        
        public void addActivity(String action, LocalDateTime timestamp) {
            activities.add(new ActivityEvent(action, timestamp));
            this.lastActivity = timestamp;
        }
        
        public int getTotalSessions() {
            return (int) activities.stream()
                .filter(a -> "LOGIN".equals(a.getAction()))
                .count();
        }
        
        public String getUserId() { return userId; }
        public List<ActivityEvent> getActivities() { return activities; }
        public LocalDateTime getLastActivity() { return lastActivity; }
    }
    
    public static class ActivityEvent {
        private String action;
        private LocalDateTime timestamp;
        
        public ActivityEvent(String action, LocalDateTime timestamp) {
            this.action = action;
            this.timestamp = timestamp;
        }
        
        public String getAction() { return action; }
        public LocalDateTime getTimestamp() { return timestamp; }
    }
    
    public static class UserAnalytics {
        private String userId;
        private int totalPlays;
        private int totalSearches;
        private List<TrackStat> topTracks;
        private List<SearchStat> topSearches;
        private int totalSessions;
        private LocalDateTime lastActivity;
        
        public UserAnalytics(String userId, int totalPlays, int totalSearches, 
                           List<TrackStat> topTracks, List<SearchStat> topSearches,
                           int totalSessions, LocalDateTime lastActivity) {
            this.userId = userId;
            this.totalPlays = totalPlays;
            this.totalSearches = totalSearches;
            this.topTracks = topTracks;
            this.topSearches = topSearches;
            this.totalSessions = totalSessions;
            this.lastActivity = lastActivity;
        }
        
        public String getUserId() { return userId; }
        public int getTotalPlays() { return totalPlays; }
        public int getTotalSearches() { return totalSearches; }
        public List<TrackStat> getTopTracks() { return topTracks; }
        public List<SearchStat> getTopSearches() { return topSearches; }
        public int getTotalSessions() { return totalSessions; }
        public LocalDateTime getLastActivity() { return lastActivity; }
    }
    
    public static class GlobalAnalytics {
        private int totalPlays;
        private int totalSearches;
        private int activeUsers;
        private List<TrackStat> topTracks;
        
        public GlobalAnalytics(int totalPlays, int totalSearches, int activeUsers, List<TrackStat> topTracks) {
            this.totalPlays = totalPlays;
            this.totalSearches = totalSearches;
            this.activeUsers = activeUsers;
            this.topTracks = topTracks;
        }
        
        public int getTotalPlays() { return totalPlays; }
        public int getTotalSearches() { return totalSearches; }
        public int getActiveUsers() { return activeUsers; }
        public List<TrackStat> getTopTracks() { return topTracks; }
    }
    
    public static class TrackStat {
        private String trackId;
        private String trackName;
        private String artistName;
        private int playCount;
        
        public TrackStat(String trackId, String trackName, String artistName, int playCount) {
            this.trackId = trackId;
            this.trackName = trackName;
            this.artistName = artistName;
            this.playCount = playCount;
        }
        
        public String getTrackId() { return trackId; }
        public String getTrackName() { return trackName; }
        public String getArtistName() { return artistName; }
        public int getPlayCount() { return playCount; }
    }
    
    public static class SearchStat {
        private String query;
        private int searchCount;
        
        public SearchStat(String query, int searchCount) {
            this.query = query;
            this.searchCount = searchCount;
        }
        
        public String getQuery() { return query; }
        public int getSearchCount() { return searchCount; }
    }
}
