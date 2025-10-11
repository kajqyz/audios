package com.example.Pract4.service;

import com.example.Pract4.entity.Track;
import com.example.Pract4.model.TrackModel;
import com.example.Pract4.repository.TrackRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class LocalMusicService {
    
    private static final Logger logger = LoggerFactory.getLogger(LocalMusicService.class);
    
    @Autowired
    public TrackRepository trackRepository;
    
    @Autowired
    private ResourceLoader resourceLoader;
    
    @Value("${music.files.path:classpath:static/music/}")
    private String musicFilesPath;
    
    private static final String[] SUPPORTED_AUDIO_FORMATS = {".mp3", ".wav", ".ogg", ".m4a", ".flac"};
    
    /**
     * Получить все локальные музыкальные файлы
     */
    public List<TrackModel> getAllLocalTracks() {
        return trackRepository.findAll().stream()
                .filter(track -> track.getAudioUrl() != null && track.getAudioUrl().startsWith("/music/"))
                .map(TrackModel::new)
                .collect(Collectors.toList());
    }
    
    /**
     * Поиск треков по названию, исполнителю или альбому
     */
    public List<TrackModel> searchTracks(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllLocalTracks();
        }
        
        String searchQuery = query.trim().toLowerCase();
        
        return trackRepository.findAll().stream()
                .filter(track -> track.getAudioUrl() != null && track.getAudioUrl().startsWith("/music/"))
                .filter(track -> {
                    String title = track.getTitle() != null ? track.getTitle().toLowerCase() : "";
                    String artist = track.getArtist() != null ? track.getArtist().toLowerCase() : "";
                    String album = track.getAlbum() != null ? track.getAlbum().toLowerCase() : "";
                    
                    return title.contains(searchQuery) || 
                           artist.contains(searchQuery) || 
                           album.contains(searchQuery);
                })
                .map(TrackModel::new)
                .collect(Collectors.toList());
    }
    
    /**
     * Загрузить музыкальный файл
     */
    public TrackModel uploadMusicFile(MultipartFile file, String title, String artist, String album, String genre) {
        try {
            // Проверяем формат файла
            if (!isValidAudioFormat(file.getOriginalFilename())) {
                throw new IllegalArgumentException("Неподдерживаемый формат аудиофайла");
            }
            
            // Создаем уникальное имя файла
            String fileName = generateUniqueFileName(file.getOriginalFilename());
            String filePath = "/music/" + fileName;
            
            // Сохраняем файл
            saveFileToMusicDirectory(file, fileName);
            
            // Создаем трек в базе данных
            Track track = new Track();
            track.setTitle(title != null ? title : extractTitleFromFileName(file.getOriginalFilename()));
            track.setArtist(artist != null ? artist : "Unknown Artist");
            track.setAlbum(album);
            track.setGenre(genre);
            track.setAudioUrl(filePath);
            track.setIsPublic(true);
            track.setIsExplicit(false);
            track.setDuration(0); // Будет обновлено при анализе файла
            
            Track savedTrack = trackRepository.save(track);
            logger.info("Uploaded music file: {} for track: {}", fileName, savedTrack.getId());
            
            return new TrackModel(savedTrack);
            
        } catch (IOException e) {
            logger.error("Error uploading music file: {}", e.getMessage());
            throw new RuntimeException("Ошибка при загрузке файла", e);
        }
    }
    
    /**
     * Получить музыкальный файл как ресурс
     */
    public Resource getMusicFileResource(String fileName) {
        try {
            return resourceLoader.getResource("classpath:static/music/" + fileName);
        } catch (Exception e) {
            logger.error("Error loading music file resource: {}", e.getMessage());
            return null;
        }
    }
    
    /**
     * Удалить музыкальный файл
     */
    public boolean deleteMusicFile(Long trackId) {
        Optional<Track> trackOpt = trackRepository.findById(trackId);
        if (trackOpt.isPresent()) {
            Track track = trackOpt.get();
            String audioUrl = track.getAudioUrl();
            
            if (audioUrl != null && audioUrl.startsWith("/music/")) {
                String fileName = audioUrl.substring("/music/".length());
                
                try {
                    // Удаляем файл из файловой системы
                    Resource resource = resourceLoader.getResource("classpath:static/music/" + fileName);
                    if (resource.exists()) {
                        resource.getFile().delete();
                    }
                    
                    // Удаляем запись из базы данных
                    trackRepository.delete(track);
                    
                    logger.info("Deleted music file: {} for track: {}", fileName, trackId);
                    return true;
                    
                } catch (IOException e) {
                    logger.error("Error deleting music file: {}", e.getMessage());
                    return false;
                }
            }
        }
        return false;
    }
    
    /**
     * Получить список доступных музыкальных файлов
     */
    public List<String> getAvailableMusicFiles() {
        try {
            Resource musicDir = resourceLoader.getResource("classpath:static/music/");
            logger.info("Music directory resource: {}", musicDir);
            logger.info("Music directory exists: {}", musicDir.exists());
            
            if (musicDir.exists()) {
                File directory = musicDir.getFile();
                logger.info("Music directory path: {}", directory.getAbsolutePath());
                logger.info("Music directory files: {}", java.util.Arrays.toString(directory.list()));
                
                return Stream.of(directory.listFiles())
                        .filter(file -> file.isFile() && isValidAudioFormat(file.getName()))
                        .map(File::getName)
                        .peek(fileName -> logger.info("Found audio file: {}", fileName))
                        .collect(Collectors.toList());
            }
        } catch (IOException e) {
            logger.error("Error reading music directory: {}", e.getMessage());
        }
        return List.of();
    }
    
    /**
     * Синхронизировать локальные файлы с базой данных
     */
    public List<TrackModel> syncLocalFilesWithDatabase() {
        logger.info("Starting sync of local music files...");
        List<String> availableFiles = getAvailableMusicFiles();
        logger.info("Found {} available music files", availableFiles.size());
        
        List<TrackModel> syncedTracks = new java.util.ArrayList<>();
        
        for (String fileName : availableFiles) {
            String audioUrl = "/music/" + fileName;
            logger.info("Processing file: {} with URL: {}", fileName, audioUrl);
            
            // Проверяем, есть ли уже такой трек в базе
            Optional<Track> existingTrack = trackRepository.findAll().stream()
                    .filter(track -> audioUrl.equals(track.getAudioUrl()))
                    .findFirst();
            
            if (existingTrack.isEmpty()) {
                logger.info("Creating new track for file: {}", fileName);
                // Создаем новый трек для файла
                Track track = new Track();
                track.setTitle(extractTitleFromFileName(fileName));
                track.setArtist("Unknown Artist");
                track.setAudioUrl(audioUrl);
                track.setIsPublic(true);
                track.setIsExplicit(false);
                track.setDuration(0);
                
                Track savedTrack = trackRepository.save(track);
                syncedTracks.add(new TrackModel(savedTrack));
                logger.info("Synced new music file: {} with track ID: {}", fileName, savedTrack.getId());
            } else {
                logger.info("Track already exists for file: {}", fileName);
            }
        }
        
        logger.info("Sync completed. Synced {} new tracks", syncedTracks.size());
        return syncedTracks;
    }
    
    /**
     * Проверить, является ли файл поддерживаемым аудиоформатом
     */
    private boolean isValidAudioFormat(String fileName) {
        if (fileName == null) return false;
        
        String lowerCaseFileName = fileName.toLowerCase();
        for (String format : SUPPORTED_AUDIO_FORMATS) {
            if (lowerCaseFileName.endsWith(format)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Сгенерировать уникальное имя файла
     */
    private String generateUniqueFileName(String originalFileName) {
        String extension = "";
        String nameWithoutExtension = originalFileName;
        
        int lastDotIndex = originalFileName.lastIndexOf('.');
        if (lastDotIndex > 0) {
            extension = originalFileName.substring(lastDotIndex);
            nameWithoutExtension = originalFileName.substring(0, lastDotIndex);
        }
        
        // Очищаем имя файла от недопустимых символов
        String cleanName = nameWithoutExtension.replaceAll("[^a-zA-Z0-9\\-_]", "_");
        
        // Добавляем timestamp для уникальности
        long timestamp = System.currentTimeMillis();
        
        return cleanName + "_" + timestamp + extension;
    }
    
    /**
     * Извлечь название трека из имени файла
     */
    private String extractTitleFromFileName(String fileName) {
        String nameWithoutExtension = fileName;
        
        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex > 0) {
            nameWithoutExtension = fileName.substring(0, lastDotIndex);
        }
        
        // Заменяем подчеркивания и дефисы на пробелы
        return nameWithoutExtension.replaceAll("[_\\-]", " ").trim();
    }
    
    /**
     * Сохранить файл в директорию музыки
     */
    private void saveFileToMusicDirectory(MultipartFile file, String fileName) throws IOException {
        Resource musicDir = resourceLoader.getResource("classpath:static/music/");
        Path targetPath = Paths.get(musicDir.getURI()).resolve(fileName);
        
        Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
    }
}
