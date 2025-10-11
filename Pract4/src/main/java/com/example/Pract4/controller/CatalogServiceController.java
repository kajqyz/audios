package com.example.Pract4.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/catalog")
public class CatalogServiceController {
    
    @GetMapping("/tracks")
    public ResponseEntity<List<Object>> getAllTracks() {
        try {
            List<Object> tracks = new ArrayList<>();
            return ResponseEntity.ok(tracks);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/tracks/search")
    public ResponseEntity<List<Object>> searchTracks(@RequestParam String query) {
        try {
            List<Object> tracks = new ArrayList<>();
            return ResponseEntity.ok(tracks);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/tracks/{trackId}")
    public ResponseEntity<Object> getTrackById(@PathVariable String trackId) {
        try {
            Map<String, Object> track = new HashMap<>();
            track.put("id", trackId);
            track.put("title", "Track " + trackId);
            track.put("artist", "Unknown Artist");
            track.put("duration", "3:45");
            track.put("genre", "Pop");
            return ResponseEntity.ok(track);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/artists")
    public ResponseEntity<List<Object>> getAllArtists() {
        try {
            List<Object> artists = new ArrayList<>();
            
            Map<String, Object> artist1 = new HashMap<>();
            artist1.put("id", "1");
            artist1.put("name", "Taylor Swift");
            artist1.put("genre", "Pop");
            artist1.put("followers", 50000000);
            artists.add(artist1);
            
            Map<String, Object> artist2 = new HashMap<>();
            artist2.put("id", "2");
            artist2.put("name", "Billie Eilish");
            artist2.put("genre", "Alternative");
            artist2.put("followers", 25000000);
            artists.add(artist2);
            
            Map<String, Object> artist3 = new HashMap<>();
            artist3.put("id", "3");
            artist3.put("name", "Drake");
            artist3.put("genre", "Hip-Hop");
            artist3.put("followers", 75000000);
            artists.add(artist3);
            
            return ResponseEntity.ok(artists);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/artists/{artistId}")
    public ResponseEntity<Object> getArtistById(@PathVariable String artistId) {
        try {
            Map<String, Object> artist = new HashMap<>();
            artist.put("id", artistId);
            artist.put("name", "Artist " + artistId);
            artist.put("genre", "Unknown");
            artist.put("followers", 1000000);
            artist.put("albums", List.of("Album 1", "Album 2"));
            artist.put("tracks", List.of("Track 1", "Track 2"));
            return ResponseEntity.ok(artist);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/news")
    public ResponseEntity<List<Object>> getAllNews() {
        try {
            List<Object> news = createMusicNews();
            return ResponseEntity.ok(news);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/news/{newsId}")
    public ResponseEntity<Object> getNewsById(@PathVariable String newsId) {
        try {
            Map<String, Object> news = new HashMap<>();
            news.put("id", newsId);
            news.put("title", "Music News " + newsId);
            news.put("content", "This is a sample music news article.");
            news.put("publishedAt", LocalDateTime.now());
            news.put("category", "Music");
            return ResponseEntity.ok(news);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/genres")
    public ResponseEntity<List<Object>> getAllGenres() {
        try {
            List<Object> genres = new ArrayList<>();
            
            Map<String, Object> genre1 = new HashMap<>();
            genre1.put("id", "1");
            genre1.put("name", "Pop");
            genre1.put("description", "Popular music");
            genre1.put("trackCount", 1500);
            genres.add(genre1);
            
            Map<String, Object> genre2 = new HashMap<>();
            genre2.put("id", "2");
            genre2.put("name", "Rock");
            genre2.put("description", "Rock music");
            genre2.put("trackCount", 2000);
            genres.add(genre2);
            
            Map<String, Object> genre3 = new HashMap<>();
            genre3.put("id", "3");
            genre3.put("name", "Hip-Hop");
            genre3.put("description", "Hip-hop music");
            genre3.put("trackCount", 1200);
            genres.add(genre3);
            
            return ResponseEntity.ok(genres);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/stats")
    public ResponseEntity<Object> getCatalogStats() {
        try {
            Map<String, Object> stats = new HashMap<>();
            stats.put("totalTracks", 10000);
            stats.put("totalArtists", 500);
            stats.put("totalGenres", 20);
            stats.put("totalNews", 100);
            stats.put("serviceName", "Catalog Service");
            stats.put("status", "ACTIVE");
            stats.put("lastUpdated", LocalDateTime.now());
            
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    private List<Object> createMusicNews() {
        List<Object> news = new ArrayList<>();
        
        Map<String, Object> news1 = new HashMap<>();
        news1.put("id", "1");
        news1.put("title", "Taylor Swift анонсировала новый альбом");
        news1.put("content", "Поп-звезда Тейлор Свифт объявила о выходе своего нового альбома 'The Tortured Poets Department' на церемонии 'Грэмми'.");
        news1.put("publishedAt", LocalDateTime.of(2024, 2, 5, 10, 0));
        news1.put("category", "Pop");
        news1.put("link", "https://example.com/taylor-swift-news");
        news.add(news1);
        
        Map<String, Object> news2 = new HashMap<>();
        news2.put("id", "2");
        news2.put("title", "Billie Eilish выпустила новый сингл");
        news2.put("content", "Билли Айлиш представила свой последний сингл 'What Was I Made For?' из саундтрека к фильму 'Барби'.");
        news2.put("publishedAt", LocalDateTime.of(2023, 7, 13, 14, 30));
        news2.put("category", "Alternative");
        news2.put("link", "https://example.com/billie-eilish-news");
        news.add(news2);
        
        Map<String, Object> news3 = new HashMap<>();
        news3.put("id", "3");
        news3.put("title", "Spotify запускает новую функцию AI DJ");
        news3.put("content", "Spotify представил новую функцию AI DJ, которая предлагает персонализированные плейлисты и комментарии.");
        news3.put("publishedAt", LocalDateTime.of(2023, 2, 22, 9, 0));
        news3.put("category", "Technology");
        news3.put("link", "https://example.com/spotify-ai-news");
        news.add(news3);
        
        return news;
    }
}
