package com.example.Pract4.config;

import com.example.Pract4.service.LocalMusicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class LocalMusicInitializer implements CommandLineRunner {

    @Autowired
    private LocalMusicService localMusicService;

    @Override
    public void run(String... args) throws Exception {
        // Автоматически синхронизируем локальные файлы при запуске приложения
        try {
            System.out.println("Инициализация локальных треков...");
            localMusicService.syncLocalFilesWithDatabase();
            System.out.println("Локальные треки успешно инициализированы.");
        } catch (Exception e) {
            System.err.println("Ошибка при инициализации локальных треков: " + e.getMessage());
        }
    }
}


