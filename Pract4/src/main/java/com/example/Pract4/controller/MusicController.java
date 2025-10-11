package com.example.Pract4.controller;

import com.example.Pract4.model.TrackModel;
import com.example.Pract4.service.MusicService;
import com.example.Pract4.service.LocalMusicService;
import com.example.Pract4.entity.Track;
import com.example.Pract4.repository.TrackRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/music")
@Tag(name = "Local Music Management", description = "API для управления локальной музыкой")
public class MusicController {
    
    @Autowired
    private MusicService musicService;
    
    @Autowired
    private LocalMusicService localMusicService;
    
    @Autowired
    private TrackRepository trackRepository;
    
    @GetMapping("/tracks")
    @Operation(summary = "Получить все треки", description = "Возвращает список локальных треков")
    public ResponseEntity<List<TrackModel>> getAllTracks() {
        List<TrackModel> tracks = localMusicService.getAllLocalTracks();
        return ResponseEntity.ok(tracks);
    }
    
    @GetMapping("/tracks/search")
    @Operation(summary = "Поиск треков", description = "Ищет треки по названию, исполнителю или альбому")
    public ResponseEntity<List<TrackModel>> searchTracks(
            @Parameter(description = "Поисковый запрос") @RequestParam String query) {
        List<TrackModel> tracks = localMusicService.searchTracks(query);
        return ResponseEntity.ok(tracks);
    }
    
    @GetMapping("/tracks/{id}")
    @Operation(summary = "Получить трек по ID", description = "Возвращает трек по указанному ID")
    public ResponseEntity<TrackModel> getTrackById(
            @Parameter(description = "ID трека") @PathVariable Long id) {
        return musicService.getTrackById(id)
                .map(track -> ResponseEntity.ok(track))
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/tracks/{id}/play")
    @Operation(summary = "Воспроизвести трек", description = "Увеличивает счетчик прослушиваний трека")
    public ResponseEntity<TrackModel> playTrack(
            @Parameter(description = "ID трека") @PathVariable Long id) {
        TrackModel track = musicService.playTrack(id);
        if (track != null) {
            return ResponseEntity.ok(track);
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping("/sync")
    @Operation(summary = "Синхронизировать локальные файлы", description = "Синхронизирует файлы из папки music с базой данных")
    public ResponseEntity<List<TrackModel>> syncLocalFiles() {
        List<TrackModel> syncedTracks = localMusicService.syncLocalFilesWithDatabase();
        return ResponseEntity.ok(syncedTracks);
    }
    
    @GetMapping("/create-local-tracks")
    @Operation(summary = "Создать локальные треки", description = "Создает треки для существующих файлов")
    public ResponseEntity<String> createLocalTracks() {
        try {
            // Проверяем, есть ли уже трек для этого файла
            Optional<Track> existingTrack = trackRepository.findAll().stream()
                    .filter(track -> "/music/Ваня Дмитриенко - Шёлк (zaycev.net).mp3".equals(track.getAudioUrl()))
                    .findFirst();
            
            if (existingTrack.isPresent()) {
                return ResponseEntity.ok("Трек уже существует: " + existingTrack.get().getTitle());
            }
            
            // Создаем трек для файла "Ваня Дмитриенко - Шёлк (zaycev.net).mp3"
            Track track1 = new Track();
            track1.setTitle("Шёлк");
            track1.setArtist("Ваня Дмитриенко");
            track1.setAudioUrl("/music/Ваня Дмитриенко - Шёлк (zaycev.net).mp3");
            track1.setDuration(240);
            track1.setPlayCount(0L);
            track1.setRepostCount(0L);
            track1.setIsPublic(true);
            track1.setIsExplicit(false);
            Track savedTrack = trackRepository.save(track1);
            
            return ResponseEntity.ok("Создан локальный трек: " + savedTrack.getTitle() + " (ID: " + savedTrack.getId() + ")");
        } catch (Exception e) {
            return ResponseEntity.ok("Ошибка: " + e.getMessage());
        }
    }
    
}
