package com.example.Pract4.controller;

import com.example.Pract4.dto.AuthResponse;
import com.example.Pract4.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/profile")
public class ProfileController {
    
    @Autowired
    private AuthService authService;
    
    @GetMapping
    public String profile(Model model, HttpSession session) {
        // Проверяем аутентификацию через AuthService
        AuthResponse currentUser = authService.getCurrentUser(session);
        boolean isAuthenticated = currentUser.isSuccess();
        
        // Временно разрешаем доступ всем пользователям
        if (!isAuthenticated) {
            // Создаем фиктивного пользователя для демонстрации
            model.addAttribute("currentUser", null);
            model.addAttribute("isAuthenticated", false);
            model.addAttribute("message", "Для полного доступа к профилю необходимо войти в систему");
        } else {
            // Получаем данные текущего пользователя
            model.addAttribute("currentUser", currentUser);
            model.addAttribute("isAuthenticated", true);
        }
        
        return "profile";
    }
}
