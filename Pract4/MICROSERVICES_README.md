# 🎵 MusicCloud - Микросервисное музыкальное приложение

## 🚀 Быстрый запуск

### 1. Сборка проекта
```bash
# Используйте Maven wrapper
.\mvnw.cmd clean package -DskipTests

# Или используйте скрипт
build.bat
```

### 2. Запуск всех микросервисов (рекомендуется)
```bash
start-all-services.bat
```

### 3. Ручной запуск по порядку

#### Шаг 1: Eureka Server (Порт 8761)
```bash
start-eureka.bat
```
**Проверка**: http://localhost:8761

#### Шаг 2: Config Server (Порт 8888)
```bash
start-config.bat
```
**Проверка**: http://localhost:8888/actuator/health

#### Шаг 3: API Gateway (Порт 8080)
```bash
start-gateway.bat
```
**Проверка**: http://localhost:8080

#### Шаг 4: User Service (Порт 8082)
```bash
start-user-service.bat
```
**Проверка**: http://localhost:8082/api/users/stats

#### Шаг 5: Catalog Service (Порт 8083)
```bash
start-catalog-service.bat
```
**Проверка**: http://localhost:8083/api/catalog/stats

#### Шаг 6: Music Cloud Service (Порт 8081)
```bash
start-microservice.bat
```
**Проверка**: http://localhost:8081

## 🌐 Доступ к приложению

- **Основное приложение**: http://localhost:8080
- **Eureka Dashboard**: http://localhost:8761
- **API Gateway**: http://localhost:8080

## 📊 API Endpoints

### User Service (Port 8082)
- `POST /api/users/register` - Регистрация пользователя
- `POST /api/users/login` - Вход в систему
- `POST /api/users/logout` - Выход из системы
- `GET /api/users/profile/{userId}` - Получить профиль
- `PUT /api/users/profile/{userId}` - Обновить профиль
- `GET /api/users/all` - Все пользователи
- `GET /api/users/search?query=` - Поиск пользователей
- `GET /api/users/stats` - Статистика сервиса

### Catalog Service (Port 8083)
- `GET /api/catalog/tracks` - Все треки
- `GET /api/catalog/tracks/search?query=` - Поиск треков
- `GET /api/catalog/tracks/{trackId}` - Трек по ID
- `GET /api/catalog/artists` - Все артисты
- `GET /api/catalog/artists/{artistId}` - Артист по ID
- `GET /api/catalog/news` - Все новости
- `GET /api/catalog/news/{newsId}` - Новость по ID
- `GET /api/catalog/genres` - Все жанры
- `GET /api/catalog/stats` - Статистика каталога

## 🔧 Технологии

- **Spring Boot 3.3.4**
- **Spring Cloud 2023.0.3**
- **Spring Cloud Config** - централизованная конфигурация
- **Eureka Server** - сервис обнаружения
- **Spring Cloud Gateway** - API Gateway
- **Resilience4j** - Circuit Breaker и Retry
- **PostgreSQL** - база данных
- **Thymeleaf** - шаблонизатор
- **Spring Security** - аутентификация и авторизация

## 📁 Структура проекта

```
Pract4/
├── src/main/java/com/example/Pract4/
│   ├── Pract4Application.java          # Главный класс с профилями
│   ├── controller/
│   │   ├── UserServiceController.java  # User Service API
│   │   ├── CatalogServiceController.java # Catalog Service API
│   │   ├── NewsController.java         # Контроллер новостей
│   │   └── ...                        # Другие контроллеры
│   ├── service/                        # Бизнес-логика
│   ├── entity/                         # JPA сущности
│   ├── dto/                           # Data Transfer Objects
│   └── config/                        # Конфигурации
├── src/main/resources/
│   ├── application.yml                 # Config Server
│   ├── application-eureka.yml          # Eureka Server
│   ├── application-gateway.yml         # API Gateway
│   ├── application-microservice.yml    # Music Cloud Service
│   ├── application-user-service.yml    # User Service
│   ├── application-catalog-service.yml # Catalog Service
│   └── templates/                      # HTML шаблоны
├── start-all-services.bat              # Запуск всех сервисов
├── start-eureka.bat                    # Запуск Eureka
├── start-config.bat                    # Запуск Config Server
├── start-gateway.bat                   # Запуск API Gateway
├── start-user-service.bat              # Запуск User Service
├── start-catalog-service.bat           # Запуск Catalog Service
├── start-microservice.bat              # Запуск Music Cloud Service
└── MICROSERVICES_ARCHITECTURE.md       # Документация архитектуры
```

## 🎯 Функциональность

### ✅ Реализованные микросервисы:
1. **User Service** - управление пользователями, аутентификация, профили
2. **Catalog Service** - управление музыкой, артистами, новостями
3. **Music Cloud Service** - веб-интерфейс, плейлисты, интеграция с Audius API

### ✅ Spring Cloud компоненты:
1. **Config Server** - централизованная конфигурация
2. **Eureka Server** - сервис обнаружения
3. **API Gateway** - маршрутизация запросов

### ✅ Дополнительные возможности:
1. **Circuit Breaker** - устойчивость к сбоям
2. **Actuator** - мониторинг и метрики
3. **Swagger/OpenAPI** - документация API
4. **Security** - аутентификация и авторизация

## 🐛 Устранение неполадок

### Проблема: Сервис не запускается
**Решение**: Убедитесь, что все предыдущие сервисы запущены и работают

### Проблема: Ошибка подключения к базе данных
**Решение**: Проверьте, что PostgreSQL запущен на localhost:5432

### Проблема: Сервис не регистрируется в Eureka
**Решение**: Проверьте, что Eureka Server запущен первым

## 📞 Поддержка

При возникновении проблем проверьте:
1. Логи в консоли каждого сервиса
2. Eureka Dashboard: http://localhost:8761
3. Health checks: `/actuator/health` для каждого сервиса
