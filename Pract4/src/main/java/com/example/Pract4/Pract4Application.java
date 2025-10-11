package com.example.Pract4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@SpringBootApplication
public class Pract4Application {
    public static void main(String[] args) {
        SpringApplication.run(Pract4Application.class, args);
    }
    
    @Configuration
    @EnableConfigServer
    @Profile("config")
    @ComponentScan(basePackages = "com.example.Pract4.config")
    static class ConfigServerConfiguration {}
}