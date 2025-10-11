package com.example.Pract4.service;

import com.example.Pract4.dto.AuthResponse;
import com.example.Pract4.dto.LoginRequest;
import com.example.Pract4.dto.RegisterRequest;
import com.example.Pract4.entity.User;
import com.example.Pract4.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashSet;
import jakarta.servlet.http.HttpSession;

@Service
@Transactional
public class AuthService {
    
    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public AuthResponse register(RegisterRequest registerRequest) {
        if (!registerRequest.getPassword().equals(registerRequest.getConfirmPassword())) {
            return new AuthResponse("Пароли не совпадают", false);
        }
        
        if (userRepository.existsByUsername(registerRequest.getUsername())) {
            return new AuthResponse("Пользователь с таким именем уже существует", false);
        }
        
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            return new AuthResponse("Пользователь с таким email уже существует", false);
        }
        
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setFirstName(registerRequest.getFirstName());
        user.setLastName(registerRequest.getLastName());
        user.setSubscriptionType(User.SubscriptionType.FREE);
        user.setIsActive(true);
        user.setRoles(new HashSet<>());
        
        // Устанавливаем роль на основе выбора пользователя
        try {
            User.Role selectedRole = User.Role.valueOf(registerRequest.getRole().toUpperCase());
            user.getRoles().add(selectedRole);
        } catch (IllegalArgumentException e) {
            // Если роль неверная, устанавливаем USER по умолчанию
            user.getRoles().add(User.Role.USER);
        }
        
        User savedUser = userRepository.save(user);
        
        return new AuthResponse(savedUser, "Регистрация прошла успешно", true);
    }
    
    public AuthResponse login(LoginRequest loginRequest, HttpSession session) {
        logger.info("Попытка входа для пользователя: {}", loginRequest.getUsernameOrEmail());
        
        try {
            User user = userRepository.findByUsernameOrEmail(
                loginRequest.getUsernameOrEmail(), 
                loginRequest.getUsernameOrEmail()
            ).orElse(null);
            
            logger.info("Найденный пользователь: {}", user != null ? user.getUsername() : "null");
            
            if (user == null) {
                logger.warn("Пользователь не найден: {}", loginRequest.getUsernameOrEmail());
                return new AuthResponse("Пользователь не найден", false);
            }
            
            logger.info("Проверка пароля для пользователя: {}", user.getUsername());
            logger.info("Введенный пароль: {}", loginRequest.getPassword());
            logger.info("Хеш пароля в БД: {}", user.getPassword());
            
            boolean passwordMatches = passwordEncoder.matches(loginRequest.getPassword(), user.getPassword());
            logger.info("Пароль совпадает: {}", passwordMatches);
            
            if (!passwordMatches) {
                logger.warn("Неверный пароль для пользователя: {}", user.getUsername());
                return new AuthResponse("Неверное имя пользователя или пароль", false);
            }
            
            if (!user.getIsActive()) {
                logger.warn("Аккаунт заблокирован для пользователя: {}", user.getUsername());
                return new AuthResponse("Аккаунт заблокирован", false);
            }
            
            logger.info("Создание аутентификации для пользователя: {}", user.getUsername());
            
            Authentication authentication = new UsernamePasswordAuthenticationToken(
                user.getUsername(),
                null, // Не передаем пароль в аутентификацию
                user.getRoles().stream()
                    .map(role -> new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_" + role.name()))
                    .collect(java.util.stream.Collectors.toList())
            );
            
            SecurityContextHolder.getContext().setAuthentication(authentication);
            
            session.setAttribute("currentUser", user);
            session.setAttribute("isAuthenticated", true);
            
            logger.info("Успешный вход для пользователя: {}", user.getUsername());
            logger.info("DEBUG: Authentication установлен в SecurityContext: {}", SecurityContextHolder.getContext().getAuthentication());
            logger.info("DEBUG: Пользователь сохранен в сессии: {}", session.getAttribute("currentUser"));
            return new AuthResponse(user, "Вход выполнен успешно", true);
            
        } catch (Exception e) {
            logger.error("Ошибка при входе для пользователя: {}", loginRequest.getUsernameOrEmail(), e);
            return new AuthResponse("Неверное имя пользователя или пароль", false);
        }
    }
    
    public AuthResponse getCurrentUser(HttpSession session) {
        User sessionUser = (User) session.getAttribute("currentUser");
        Boolean sessionAuthenticated = (Boolean) session.getAttribute("isAuthenticated");
        
        System.out.println("DEBUG AuthService.getCurrentUser(): Session user = " + sessionUser);
        System.out.println("DEBUG AuthService.getCurrentUser(): Session authenticated = " + sessionAuthenticated);
        
        if (sessionAuthenticated != null && sessionAuthenticated && sessionUser != null) {
            System.out.println("DEBUG: Пользователь найден в сессии: " + sessionUser.getUsername());
            return new AuthResponse(sessionUser, "Пользователь найден в сессии", true);
        }
        
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("DEBUG AuthService.getCurrentUser(): Authentication = " + authentication);
        System.out.println("DEBUG AuthService.getCurrentUser(): Authentication name = " + (authentication != null ? authentication.getName() : "null"));
        
        if (authentication != null && authentication.isAuthenticated() && 
            !(authentication.getPrincipal() instanceof String)) {
            
            User user = userRepository.findByUsername(authentication.getName()).orElse(null);
            System.out.println("DEBUG AuthService.getCurrentUser(): Found user = " + user);
            if (user != null) {
                return new AuthResponse(user, "Пользователь найден", true);
            }
        }
        
        System.out.println("DEBUG: SecurityContext не содержит аутентификацию, возвращаем false");
        return new AuthResponse("Пользователь не аутентифицирован", false);
    }
    
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    
    public void logout() {
        SecurityContextHolder.clearContext();
    }
}
