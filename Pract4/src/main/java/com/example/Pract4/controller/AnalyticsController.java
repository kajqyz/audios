package com.example.Pract4.controller;

import com.example.Pract4.dto.AuthResponse;
import com.example.Pract4.service.AuthService;
import com.example.Pract4.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/analytics")
public class AnalyticsController {
    
    @Autowired
    private AnalyticsService analyticsService;
    
    @Autowired
    private AuthService authService;
    
    @GetMapping
    public String analytics(Model model, HttpSession session) {
        AuthResponse currentUser = authService.getCurrentUser(session);
        boolean isAuthenticated = currentUser.isSuccess();
        
        if (!isAuthenticated) {
            return "redirect:/auth/login";
        }
        
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("isAuthenticated", true);
        
        // Получаем аналитику пользователя
        AnalyticsService.UserAnalytics userAnalytics = 
            analyticsService.getUserAnalytics(currentUser.getUsername());
        
        model.addAttribute("userAnalytics", userAnalytics);
        
        return "analytics";
    }
    
    @GetMapping("/global")
    public String globalAnalytics(Model model, HttpSession session) {
        AuthResponse currentUser = authService.getCurrentUser(session);
        boolean isAuthenticated = currentUser.isSuccess();
        
        if (!isAuthenticated) {
            return "redirect:/auth/login";
        }
        
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("isAuthenticated", true);
        
        // Получаем глобальную аналитику
        AnalyticsService.GlobalAnalytics globalAnalytics = 
            analyticsService.getGlobalAnalytics();
        
        model.addAttribute("globalAnalytics", globalAnalytics);
        
        return "global-analytics";
    }
    
    @PostMapping("/record-play")
    public String recordPlayEvent(@RequestParam String trackId, 
                                 @RequestParam String trackName, 
                                 @RequestParam String artistName,
                                 HttpSession session) {
        AuthResponse currentUser = authService.getCurrentUser(session);
        
        if (currentUser.isSuccess()) {
            analyticsService.recordPlayEvent(
                currentUser.getUsername(), 
                trackId, 
                trackName, 
                artistName
            );
        }
        
        return "redirect:/music";
    }
    
    @PostMapping("/record-search")
    public String recordSearchEvent(@RequestParam String query, 
                                   @RequestParam List<String> results,
                                   HttpSession session) {
        AuthResponse currentUser = authService.getCurrentUser(session);
        
        if (currentUser.isSuccess()) {
            analyticsService.recordSearchEvent(
                currentUser.getUsername(), 
                query, 
                results
            );
        }
        
        return "redirect:/music";
    }
    
    @PostMapping("/record-login")
    public String recordUserLogin(HttpSession session) {
        AuthResponse currentUser = authService.getCurrentUser(session);
        
        if (currentUser.isSuccess()) {
            analyticsService.recordUserLogin(currentUser.getUsername());
        }
        
        return "redirect:/";
    }
    
    @PostMapping("/record-logout")
    public String recordUserLogout(HttpSession session) {
        AuthResponse currentUser = authService.getCurrentUser(session);
        
        if (currentUser.isSuccess()) {
            analyticsService.recordUserLogout(currentUser.getUsername());
        }
        
        return "redirect:/auth/login";
    }
}
