package com.example.Pract4.controller;

import com.example.Pract4.dto.AuthResponse;
import com.example.Pract4.service.AuthService;
import com.example.Pract4.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/notifications")
public class NotificationController {
    
    @Autowired
    private NotificationService notificationService;
    
    @Autowired
    private AuthService authService;
    
    @GetMapping
    public String notifications(Model model, HttpSession session) {
        AuthResponse currentUser = authService.getCurrentUser(session);
        boolean isAuthenticated = currentUser.isSuccess();
        
        if (!isAuthenticated) {
            return "redirect:/auth/login";
        }
        
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("isAuthenticated", true);
        
        // Получаем уведомления пользователя
        List<NotificationService.Notification> notifications = 
            notificationService.getUserNotifications(currentUser.getUsername());
        
        model.addAttribute("notifications", notifications);
        
        return "notifications";
    }
    
    @PostMapping("/mark-read/{notificationId}")
    public String markAsRead(@PathVariable String notificationId, HttpSession session) {
        AuthResponse currentUser = authService.getCurrentUser(session);
        
        if (currentUser.isSuccess()) {
            notificationService.markAsRead(notificationId);
        }
        
        return "redirect:/notifications";
    }
    
    @PostMapping("/send-welcome")
    public String sendWelcomeNotification(@RequestParam String userId, @RequestParam String username) {
        notificationService.sendWelcomeNotification(userId, username);
        return "redirect:/admin";
    }
    
    @PostMapping("/send-new-music")
    public String sendNewMusicNotification(@RequestParam String userId, 
                                         @RequestParam String artistName, 
                                         @RequestParam String trackName) {
        notificationService.sendNewMusicNotification(userId, artistName, trackName);
        return "redirect:/admin";
    }
    
    @PostMapping("/send-playlist-update")
    public String sendPlaylistUpdateNotification(@RequestParam String userId, 
                                                @RequestParam String playlistName) {
        notificationService.sendPlaylistUpdateNotification(userId, playlistName);
        return "redirect:/admin";
    }
    
    @PostMapping("/send-system-maintenance")
    public String sendSystemMaintenanceNotification(@RequestParam String userId) {
        notificationService.sendSystemMaintenanceNotification(userId);
        return "redirect:/admin";
    }
}
