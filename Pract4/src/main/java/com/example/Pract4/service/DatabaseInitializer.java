package com.example.Pract4.service;

import com.example.Pract4.entity.Track;
import com.example.Pract4.entity.User;
import com.example.Pract4.repository.TrackRepository;
import com.example.Pract4.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Service
public class DatabaseInitializer implements CommandLineRunner {
    
    @Autowired
    private TrackRepository trackRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // Проверяем, есть ли уже данные
        if (trackRepository.count() > 0) {
            System.out.println("База данных уже содержит данные. Пропускаем инициализацию.");
            return;
        }
        
        System.out.println("Инициализация базы данных...");
        
        // Создаем пользователей
        createUsers();
        
        // Создаем треки
        createTracks();
        
        System.out.println("Инициализация завершена!");
    }
    
    private void createUsers() {
        List<User> users = Arrays.asList(
            createUser(1L, "musiclover", "music@example.com", "password", "USER", "PREMIUM"),
            createUser(2L, "djpro", "dj@example.com", "password", "USER", "PREMIUM"),
            createUser(3L, "listener", "listener@example.com", "password", "USER", "FREE")
        );
        
        userRepository.saveAll(users);
        System.out.println("Создано пользователей: " + users.size());
    }
    
    private User createUser(Long id, String username, String email, String password, String role, String subscriptionType) {
        User user = new User();
        user.setId(id);
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.getRoles().add(User.Role.valueOf(role));
        user.setSubscriptionType(User.SubscriptionType.valueOf(subscriptionType));
        user.setCreatedAt(LocalDateTime.now());
        return user;
    }
    
    private void createTracks() {
        List<Track> tracks = Arrays.asList(
            createTrack(1L, "Summer Vibes", "DJ Sunshine", "Beach Party", "Electronic", 180, 1250, 89, 12),
            createTrack(2L, "Rock Anthem", "Thunder Band", "Power Rock", "Rock", 240, 2100, 156, 23),
            createTrack(3L, "Pop Sensation", "Star Singer", "Hit Collection", "Pop", 200, 3200, 234, 45),
            createTrack(4L, "Jazz Night", "Smooth Sax", "Midnight Blues", "Jazz", 300, 890, 67, 8),
            createTrack(5L, "Electronic Dreams", "Synth Master", "Digital World", "Electronic", 220, 1800, 145, 19),
            createTrack(6L, "Classical Beauty", "Orchestra Pro", "Symphony No.1", "Classical", 450, 650, 45, 5),
            createTrack(7L, "Hip Hop Flow", "MC Rapper", "Street Stories", "Hip Hop", 190, 2800, 198, 34),
            createTrack(8L, "Country Roads", "Guitar Hero", "Rural Life", "Country", 210, 1200, 78, 9),
            createTrack(9L, "Reggae Rhythm", "Island Sound", "Tropical Vibes", "Reggae", 250, 950, 56, 7),
            createTrack(10L, "Blues Soul", "Deep Voice", "Heart & Soul", "Blues", 280, 1100, 89, 11),
            createTrack(11L, "Techno Beat", "Cyber DJ", "Future Sound", "Techno", 200, 1500, 112, 15),
            createTrack(12L, "Folk Tales", "Storyteller", "Ancient Wisdom", "Folk", 320, 800, 34, 4),
            createTrack(13L, "R&B Groove", "Soul Singer", "Love Songs", "R&B", 230, 2200, 167, 28),
            createTrack(14L, "Metal Thunder", "Heavy Metal", "Power & Glory", "Metal", 280, 1900, 134, 22),
            createTrack(15L, "Ambient Space", "Cosmic Sound", "Universe", "Ambient", 400, 600, 23, 3),
            createTrack(16L, "Dance Floor", "Party DJ", "Night Club", "Dance", 180, 3500, 289, 56),
            createTrack(17L, "Acoustic Melody", "Guitar Solo", "Pure Sound", "Acoustic", 260, 1300, 98, 13),
            createTrack(18L, "Indie Vibes", "Alternative Band", "Underground", "Indie", 220, 1100, 76, 10),
            createTrack(19L, "Latin Fire", "Salsa King", "Hot Rhythm", "Latin", 200, 1600, 123, 18),
            createTrack(20L, "World Music", "Global Sounds", "Cultural Mix", "World", 350, 900, 45, 6)
        );
        
        trackRepository.saveAll(tracks);
        System.out.println("Создано треков: " + tracks.size());
    }
    
    private Track createTrack(Long id, String title, String artist, String album, String genre, 
                             int duration, int playCount, int likeCount, int repostCount) {
        Track track = new Track();
        track.setId(id);
        track.setTitle(title);
        track.setArtist(artist);
        track.setAlbum(album);
        track.setGenre(genre);
        track.setDuration(duration);
        track.setPlayCount((long) playCount);
        track.setLikeCount((long) likeCount);
        track.setRepostCount((long) repostCount);
        track.setIsPublic(true);
        track.setIsExplicit(false);
        track.setAudiusId("audius_" + String.format("%03d", id));
        track.setAudioUrl(getDemoAudioUrl(id));
        track.setCoverArtUrl(getDemoCoverArtUrl(id));
        track.setCreatedAt(LocalDateTime.now());
        track.setUpdatedAt(LocalDateTime.now());
        return track;
    }
    
    private String getDemoAudioUrl(Long trackId) {
        // Используем рабочие аудио файлы для тестирования
        String[] demoUrls = {
            "https://www.soundjay.com/misc/sounds/bell-ringing-05.wav",
            "https://www.soundjay.com/misc/sounds/bell-ringing-04.wav", 
            "https://www.soundjay.com/misc/sounds/bell-ringing-03.wav",
            "https://www.soundjay.com/misc/sounds/bell-ringing-02.wav",
            "https://www.soundjay.com/misc/sounds/bell-ringing-01.wav"
        };
        return demoUrls[(int) (trackId % demoUrls.length)];
    }
    
    private String getDemoCoverArtUrl(Long trackId) {
        // Используем демо изображения обложек
        String[] coverUrls = {
            "https://via.placeholder.com/300x300/1db954/ffffff?text=Music+1",
            "https://via.placeholder.com/300x300/1ed760/ffffff?text=Music+2",
            "https://via.placeholder.com/300x300/1aa34a/ffffff?text=Music+3",
            "https://via.placeholder.com/300x300/168f3f/ffffff?text=Music+4",
            "https://via.placeholder.com/300x300/137b34/ffffff?text=Music+5"
        };
        return coverUrls[(int) (trackId % coverUrls.length)];
    }
}
