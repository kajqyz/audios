# 🎵 MusicCloud - Микросервисная архитектура

## 📋 Обзор микросервисов

Проект MusicCloud теперь включает **6 микросервисов**, каждый с определенной ответственностью:

### 🏗️ **Архитектурная схема:**

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   API Gateway   │────│  Config Server  │────│  Eureka Server  │
│   (Port 8080)   │    │   (Port 8888)   │    │   (Port 8761)   │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │
         │
    ┌────┴────┐
    │         │
    ▼         ▼
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│ Music Cloud     │    │   User Service  │    │ Catalog Service │
│ Service         │    │   (Port 8082)   │    │   (Port 8083)   │
│ (Port 8081)     │    │                 │    │                 │
│                 │    │ • Аутентификация│    │ • Управление    │
│ • Web UI        │    │ • Профили       │    │   музыкой       │
│ • Плейлисты     │    │ • Регистрация   │    │ • Артисты       │
│ • Новости       │    │ • Поиск         │    │ • Новости       │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

## 🚀 **Микросервисы:**

### 1. **Eureka Server** (Порт 8761)
- **Профиль**: `eureka`
- **Назначение**: Сервис обнаружения и регистрации
- **Функции**:
  - Регистрация всех микросервисов
  - Обнаружение сервисов
  - Мониторинг состояния
  - Балансировка нагрузки

### 2. **Config Server** (Порт 8888)
- **Профиль**: `config`
- **Назначение**: Централизованная конфигурация
- **Функции**:
  - Хранение конфигураций
  - Динамическое обновление
  - Интеграция с Eureka

### 3. **API Gateway** (Порт 8080)
- **Профиль**: `gateway`
- **Назначение**: Единая точка входа
- **Маршруты**:
  - `/api/users/**` → User Service
  - `/api/catalog/**` → Catalog Service
  - `/music/**` → Music Cloud Service
  - `/**` → Music Cloud Service (основной)

### 4. **Music Cloud Service** (Порт 8081)
- **Профиль**: `microservice`
- **Назначение**: Основное приложение
- **Функции**:
  - Веб-интерфейс (Thymeleaf)
  - Управление плейлистами
  - Отображение новостей
  - Интеграция с Audius API

### 5. **User Service** (Порт 8082) ⭐ **НОВЫЙ**
- **Профиль**: `user-service`
- **Назначение**: Управление пользователями
- **API Endpoints**:
  - `POST /api/users/register` - Регистрация
  - `POST /api/users/login` - Вход
  - `POST /api/users/logout` - Выход
  - `GET /api/users/profile/{userId}` - Профиль
  - `PUT /api/users/profile/{userId}` - Обновление профиля
  - `GET /api/users/all` - Все пользователи
  - `GET /api/users/search?query=` - Поиск пользователей
  - `GET /api/users/stats` - Статистика

### 6. **Catalog Service** (Порт 8083) ⭐ **НОВЫЙ**
- **Профиль**: `catalog-service`
- **Назначение**: Управление каталогом музыки и новостями
- **API Endpoints**:
  - `GET /api/catalog/tracks` - Все треки
  - `GET /api/catalog/tracks/search?query=` - Поиск треков
  - `GET /api/catalog/tracks/{trackId}` - Трек по ID
  - `GET /api/catalog/artists` - Все артисты
  - `GET /api/catalog/artists/{artistId}` - Артист по ID
  - `GET /api/catalog/news` - Все новости
  - `GET /api/catalog/news/{newsId}` - Новость по ID
  - `GET /api/catalog/genres` - Все жанры
  - `GET /api/catalog/stats` - Статистика каталога

## 🔧 **Запуск микросервисов:**

### **Автоматический запуск всех сервисов:**
```bash
start-all-services.bat
```

### **Ручной запуск по порядку:**
```bash
# 1. Eureka Server
start-eureka.bat

# 2. Config Server  
start-config.bat

# 3. API Gateway
start-gateway.bat

# 4. User Service
start-user-service.bat

# 5. Catalog Service
start-catalog-service.bat

# 6. Music Cloud Service
start-microservice.bat
```

## 🌐 **URL-адреса сервисов:**

- **Eureka Server**: http://localhost:8761
- **Config Server**: http://localhost:8888/actuator/health
- **API Gateway**: http://localhost:8080
- **User Service**: http://localhost:8082
- **Catalog Service**: http://localhost:8083
- **Music Cloud Service**: http://localhost:8081

## 📊 **Мониторинг:**

- **Eureka Dashboard**: http://localhost:8761
- **Health Checks**: `/actuator/health` для каждого сервиса
- **Swagger UI**: `/swagger-ui.html` для API документации

## 🔄 **Взаимодействие сервисов:**

1. **Все сервисы регистрируются в Eureka**
2. **API Gateway маршрутизирует запросы**
3. **Config Server предоставляет конфигурации**
4. **User Service обрабатывает аутентификацию**
5. **Catalog Service управляет музыкой и новостями**
6. **Music Cloud Service предоставляет веб-интерфейс**

## 🎯 **Преимущества новой архитектуры:**

- ✅ **Разделение ответственности**
- ✅ **Масштабируемость**
- ✅ **Независимое развертывание**
- ✅ **Отказоустойчивость**
- ✅ **Централизованная конфигурация**
- ✅ **Автоматическое обнаружение сервисов**
