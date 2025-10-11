package com.example.Pract4.controller;

import com.example.Pract4.dto.AuthResponse;
import com.example.Pract4.dto.CreateNewsRequest;
import com.example.Pract4.entity.NewsArticle;
import com.example.Pract4.entity.User;
import com.example.Pract4.service.AuthService;
import com.example.Pract4.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/news")
public class NewsController {
    
    @Autowired
    private AuthService authService;
    
    @Autowired
    private NewsService newsService;
    
    @GetMapping
    public String news(Model model, HttpSession session) {
        AuthResponse currentUser = authService.getCurrentUser(session);
        boolean isAuthenticated = currentUser.isSuccess();
        model.addAttribute("isAuthenticated", isAuthenticated);
        
        if (isAuthenticated) {
            model.addAttribute("currentUser", currentUser);
            
            // Проверяем, является ли пользователь менеджером
            boolean isManager = currentUser.getRoles().contains(User.Role.MANAGER) || 
                               currentUser.getRoles().contains(User.Role.ADMIN);
            model.addAttribute("isManager", isManager);
        }
        
        List<NewsArticle> newsArticles = newsService.getAllPublishedNews();
        model.addAttribute("newsArticles", newsArticles);
        
        return "news";
    }
    
    @GetMapping("/create")
    public String createNewsPage(Model model, HttpSession session) {
        AuthResponse currentUser = authService.getCurrentUser(session);
        if (!currentUser.isSuccess()) {
            return "redirect:/auth/login";
        }
        
        boolean isManager = currentUser.getRoles().contains(User.Role.MANAGER) || 
                           currentUser.getRoles().contains(User.Role.ADMIN);
        
        if (!isManager) {
            // Перенаправляем обратно на страницу новостей
            return "redirect:/news";
        }
        
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("isManager", true);
        model.addAttribute("createNewsRequest", new CreateNewsRequest());
        
        return "create-news";
    }
    
    @PostMapping("/create")
    public String createNews(@Valid CreateNewsRequest request, 
                            RedirectAttributes redirectAttributes,
                            HttpSession session) {
        AuthResponse currentUser = authService.getCurrentUser(session);
        if (!currentUser.isSuccess()) {
            return "redirect:/auth/login";
        }
        
        boolean isManager = currentUser.getRoles().contains(User.Role.MANAGER) || 
                           currentUser.getRoles().contains(User.Role.ADMIN);
        
        if (!isManager) {
            redirectAttributes.addFlashAttribute("errorMessage", "У вас нет прав для создания новостей");
            return "redirect:/news";
        }
        
        try {
            // Получаем пользователя из базы данных
            User user = authService.getUserById(currentUser.getId());
            if (user == null) {
                redirectAttributes.addFlashAttribute("errorMessage", "Пользователь не найден");
                return "redirect:/news";
            }
            
            NewsArticle newsArticle = newsService.createNews(request, user);
            redirectAttributes.addFlashAttribute("successMessage", "Новость успешно создана!");
            return "redirect:/news/" + newsArticle.getId();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при создании новости: " + e.getMessage());
            return "redirect:/news/create";
        }
    }
    
    @GetMapping("/{id}")
    public String newsDetail(@PathVariable Long id, Model model, HttpSession session) {
        AuthResponse currentUser = authService.getCurrentUser(session);
        boolean isAuthenticated = currentUser.isSuccess();
        model.addAttribute("isAuthenticated", isAuthenticated);
        
        if (isAuthenticated) {
            model.addAttribute("currentUser", currentUser);
            
            boolean isManager = currentUser.getRoles().contains(User.Role.MANAGER) || 
                               currentUser.getRoles().contains(User.Role.ADMIN);
            model.addAttribute("isManager", isManager);
        }
        
        NewsArticle article = newsService.getNewsById(id).orElse(null);
        if (article == null || !article.getIsPublished()) {
            return "redirect:/news";
        }
        
        model.addAttribute("article", article);
        model.addAttribute("articleId", id);
        return "news-detail";
    }
}
