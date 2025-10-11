package com.example.Pract4.controller;

import com.example.Pract4.model.TrackModel;
import com.example.Pract4.service.LocalMusicService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/music/local")
@Tag(name = "Local Music Management", description = "API для управления локальными музыкальными файлами")
public class LocalMusicController {
    
    @Autowired
    private LocalMusicService localMusicService;
    
    @GetMapping("/tracks")
    @Operation(summary = "Получить все локальные треки", description = "Возвращает список всех локальных музыкальных файлов")
    public ResponseEntity<List<TrackModel>> getAllLocalTracks() {
        List<TrackModel> tracks = localMusicService.getAllLocalTracks();
        return ResponseEntity.ok(tracks);
    }
    
    @GetMapping("/files")
    @Operation(summary = "Получить список доступных файлов", description = "Возвращает список всех доступных музыкальных файлов")
    public ResponseEntity<List<String>> getAvailableMusicFiles() {
        List<String> files = localMusicService.getAvailableMusicFiles();
        return ResponseEntity.ok(files);
    }
    
    @GetMapping("/file/{fileName}")
    @Operation(summary = "Получить музыкальный файл", description = "Возвращает музыкальный файл для воспроизведения")
    public ResponseEntity<Resource> getMusicFile(
            @Parameter(description = "Имя файла") @PathVariable String fileName) {
        
        Resource resource = localMusicService.getMusicFileResource(fileName);
        
        if (resource != null && resource.exists()) {
            // Определяем правильный MIME тип для аудио файлов
            MediaType mediaType = MediaType.APPLICATION_OCTET_STREAM;
            if (fileName.toLowerCase().endsWith(".mp3")) {
                mediaType = MediaType.valueOf("audio/mpeg");
            } else if (fileName.toLowerCase().endsWith(".wav")) {
                mediaType = MediaType.valueOf("audio/wav");
            } else if (fileName.toLowerCase().endsWith(".ogg")) {
                mediaType = MediaType.valueOf("audio/ogg");
            } else if (fileName.toLowerCase().endsWith(".m4a")) {
                mediaType = MediaType.valueOf("audio/mp4");
            } else if (fileName.toLowerCase().endsWith(".flac")) {
                mediaType = MediaType.valueOf("audio/flac");
            }
            
            return ResponseEntity.ok()
                    .contentType(mediaType)
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + fileName + "\"")
                    .header(HttpHeaders.ACCEPT_RANGES, "bytes")
                    .body(resource);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping("/upload")
    @Operation(summary = "Загрузить музыкальный файл", description = "Загружает новый музыкальный файл")
    public ResponseEntity<TrackModel> uploadMusicFile(
            @Parameter(description = "Музыкальный файл") @RequestParam("file") MultipartFile file,
            @Parameter(description = "Название трека") @RequestParam(value = "title", required = false) String title,
            @Parameter(description = "Исполнитель") @RequestParam(value = "artist", required = false) String artist,
            @Parameter(description = "Альбом") @RequestParam(value = "album", required = false) String album,
            @Parameter(description = "Жанр") @RequestParam(value = "genre", required = false) String genre) {
        
        try {
            TrackModel track = localMusicService.uploadMusicFile(file, title, artist, album, genre);
            return ResponseEntity.status(HttpStatus.CREATED).body(track);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @DeleteMapping("/track/{trackId}")
    @Operation(summary = "Удалить музыкальный файл", description = "Удаляет музыкальный файл и запись из базы данных")
    public ResponseEntity<Void> deleteMusicFile(
            @Parameter(description = "ID трека") @PathVariable Long trackId) {
        
        boolean deleted = localMusicService.deleteMusicFile(trackId);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping("/sync")
    @Operation(summary = "Синхронизировать файлы", description = "Синхронизирует локальные файлы с базой данных")
    public ResponseEntity<List<TrackModel>> syncLocalFiles() {
        List<TrackModel> syncedTracks = localMusicService.syncLocalFilesWithDatabase();
        return ResponseEntity.ok(syncedTracks);
    }
    
    @GetMapping("/stream/{fileName}")
    @Operation(summary = "Стрим музыкального файла", description = "Возвращает музыкальный файл для потокового воспроизведения")
    public ResponseEntity<Resource> streamMusicFile(
            @Parameter(description = "Имя файла") @PathVariable String fileName) {
        
        Resource resource = localMusicService.getMusicFileResource(fileName);
        
        if (resource != null && resource.exists()) {
            // Определяем MIME тип на основе расширения файла
            String contentType = getContentType(fileName);
            
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.ACCEPT_RANGES, "bytes")
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + fileName + "\"")
                    .body(resource);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Определить MIME тип файла на основе расширения
     */
    private String getContentType(String fileName) {
        String extension = fileName.toLowerCase();
        
        if (extension.endsWith(".mp3")) {
            return "audio/mpeg";
        } else if (extension.endsWith(".wav")) {
            return "audio/wav";
        } else if (extension.endsWith(".ogg")) {
            return "audio/ogg";
        } else if (extension.endsWith(".m4a")) {
            return "audio/mp4";
        } else if (extension.endsWith(".flac")) {
            return "audio/flac";
        } else {
            return "application/octet-stream";
        }
    }
}
