package com.example.Pract4.controller;

import com.example.Pract4.entity.Track;
import com.example.Pract4.entity.User;
import com.example.Pract4.repository.TrackRepository;
import com.example.Pract4.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/test")
public class TestController {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private TrackRepository trackRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    @GetMapping("/tracks")
    public List<Track> getAllTracks() {
        return trackRepository.findAll();
    }
    
    @GetMapping("/tracks-count")
    public String getTracksCount() {
        long count = trackRepository.count();
        return "Количество треков в базе: " + count;
    }
    
    @GetMapping("/check-password")
    public String checkPassword(@RequestParam String username, @RequestParam String password) {
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) {
            return "Пользователь не найден";
        }
        
        boolean matches = passwordEncoder.matches(password, user.getPassword());
        return String.format("Пользователь: %s, Пароль совпадает: %s, Хеш в БД: %s", 
                           user.getUsername(), matches, user.getPassword());
    }
    
    @GetMapping("/hash-password")
    public String hashPassword(@RequestParam String password) {
        String hashed = passwordEncoder.encode(password);
        return String.format("Исходный пароль: %s, Хеш: %s", password, hashed);
    }
}

