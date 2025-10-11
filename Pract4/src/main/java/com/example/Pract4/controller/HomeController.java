package com.example.Pract4.controller;

import com.example.Pract4.dto.AuthResponse;
import com.example.Pract4.service.AuthService;
import com.example.Pract4.service.LocalMusicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
    
    @Autowired
    private LocalMusicService localMusicService;
    
    @Autowired
    private AuthService authService;
    
    @GetMapping("/")
    public String home(Model model, HttpSession session) {
        model.addAttribute("popularTracks", localMusicService.getAllLocalTracks());
        
        AuthResponse currentUser = authService.getCurrentUser(session);
        boolean isAuthenticated = currentUser.isSuccess();
        
        System.out.println("DEBUG: currentUser = " + currentUser);
        System.out.println("DEBUG: isAuthenticated = " + isAuthenticated);
        
        model.addAttribute("isAuthenticated", isAuthenticated);
        
        if (isAuthenticated) {
            model.addAttribute("currentUser", currentUser);
        }
        
        return "index";
    }
    
    @GetMapping("/music")
    public String music(@RequestParam(required = false) String search,
                       @RequestParam(required = false) String filter,
                       Model model,
                       HttpSession session) {
        model.addAttribute("searchQuery", search);
        model.addAttribute("currentFilter", filter);
        
        if (search != null && !search.trim().isEmpty()) {
            model.addAttribute("tracks", localMusicService.searchTracks(search));
        } else {
            model.addAttribute("tracks", localMusicService.getAllLocalTracks());
        }
        
        AuthResponse currentUser = authService.getCurrentUser(session);
        boolean isAuthenticated = currentUser.isSuccess();
        
        model.addAttribute("isAuthenticated", isAuthenticated);
        
        if (isAuthenticated) {
            model.addAttribute("currentUser", currentUser);
        }
        
        return "music";
    }
    
}
