package com.example.Pract4.service;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class NotificationService {
    
    public CompletableFuture<Void> sendNewTrackNotification(String trackTitle, String artistName, List<String> userIds) {
        return CompletableFuture.runAsync(() -> {
            NotificationRequest request = new NotificationRequest(
                "Новый трек от " + artistName,
                "Доступен новый трек: " + trackTitle,
                "TRACK_UPDATE",
                userIds,
                LocalDateTime.now()
            );
            
            try {
                System.out.println("Отправка уведомления: " + request.getTitle());
                
                Thread.sleep(100);
                
            } catch (Exception e) {
                System.err.println("Ошибка отправки уведомления: " + e.getMessage());
            }
        });
    }
    
    public CompletableFuture<Void> sendPlaylistNotification(String playlistName, String creatorName, List<String> userIds) {
        return CompletableFuture.runAsync(() -> {
            NotificationRequest request = new NotificationRequest(
                "Новый плейлист от " + creatorName,
                "Создан новый плейлист: " + playlistName,
                "PLAYLIST_UPDATE",
                userIds,
                LocalDateTime.now()
            );
            
            try {
                System.out.println("Отправка уведомления о плейлисте: " + request.getTitle());
                Thread.sleep(100);
            } catch (Exception e) {
                System.err.println("Ошибка отправки уведомления о плейлисте: " + e.getMessage());
            }
        });
    }
    
    public CompletableFuture<Void> sendConcertNotification(String artistName, String venue, String date, List<String> userIds) {
        return CompletableFuture.runAsync(() -> {
            NotificationRequest request = new NotificationRequest(
                "Концерт " + artistName,
                artistName + " выступит в " + venue + " " + date,
                "CONCERT_ANNOUNCEMENT",
                userIds,
                LocalDateTime.now()
            );
            
            try {
                System.out.println("Отправка уведомления о концерте: " + request.getTitle());
                Thread.sleep(100);
            } catch (Exception e) {
                System.err.println("Ошибка отправки уведомления о концерте: " + e.getMessage());
            }
        });
    }
    
    public List<Notification> getUserNotifications(String userId) {
        List<Notification> notifications = new ArrayList<>();
        
        notifications.add(new Notification(
            "Новый трек от Taylor Swift",
            "Доступен новый трек: Anti-Hero",
            "TRACK_UPDATE",
            LocalDateTime.now().minusHours(2),
            false
        ));
        
        notifications.add(new Notification(
            "Концерт Billie Eilish",
            "Billie Eilish выступит в Madison Square Garden 15.03.2024",
            "CONCERT_ANNOUNCEMENT",
            LocalDateTime.now().minusDays(1),
            true
        ));
        
        notifications.add(new Notification(
            "Новый плейлист от вашего друга",
            "Создан новый плейлист: Моя любимая музыка",
            "PLAYLIST_UPDATE",
            LocalDateTime.now().minusDays(2),
            false
        ));
        
        return notifications;
    }
    
    public void markAsRead(String notificationId) {
        System.out.println("Уведомление " + notificationId + " отмечено как прочитанное");
    }
    
    public void sendWelcomeNotification(String userId, String username) {
        System.out.println("Отправка приветственного уведомления пользователю: " + username);
    }
    
    public void sendNewMusicNotification(String userId, String artistName, String trackName) {
        System.out.println("Отправка уведомления о новой музыке: " + trackName + " от " + artistName);
    }
    
    public void sendPlaylistUpdateNotification(String userId, String playlistName) {
        System.out.println("Отправка уведомления об обновлении плейлиста: " + playlistName);
    }
    
    public void sendSystemMaintenanceNotification(String userId) {
        System.out.println("Отправка уведомления о техническом обслуживании пользователю: " + userId);
    }
    
    public static class NotificationRequest {
        private String title;
        private String message;
        private String type;
        private List<String> userIds;
        private LocalDateTime timestamp;
        
        public NotificationRequest(String title, String message, String type, List<String> userIds, LocalDateTime timestamp) {
            this.title = title;
            this.message = message;
            this.type = type;
            this.userIds = userIds;
            this.timestamp = timestamp;
        }
        
        public String getTitle() { return title; }
        public String getMessage() { return message; }
        public String getType() { return type; }
        public List<String> getUserIds() { return userIds; }
        public LocalDateTime getTimestamp() { return timestamp; }
    }
    
    public static class Notification {
        private String title;
        private String message;
        private String type;
        private LocalDateTime timestamp;
        private boolean isRead;
        
        public Notification(String title, String message, String type, LocalDateTime timestamp, boolean isRead) {
            this.title = title;
            this.message = message;
            this.type = type;
            this.timestamp = timestamp;
            this.isRead = isRead;
        }
        
        public String getTitle() { return title; }
        public String getMessage() { return message; }
        public String getType() { return type; }
        public LocalDateTime getTimestamp() { return timestamp; }
        public boolean isRead() { return isRead; }
    }
}