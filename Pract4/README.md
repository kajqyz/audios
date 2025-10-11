# MusicCloud - Микросервисное аудио приложение

## Описание проекта

MusicCloud - это микросервисное приложение для аудио сервиса, созданное с использованием Spring Cloud. Приложение предоставляет функциональность, аналогичную Spotify, с интеграцией VK API для получения музыки.

## Архитектура

Приложение построено на основе микросервисной архитектуры с использованием следующих технологий:

- **Spring Boot 3.4.3**
- **Spring Cloud 2023.0.3**
- **Spring Cloud Config** - централизованная конфигурация
- **Eureka Server** - сервис обнаружения и регистрации
- **Spring Cloud Gateway** - API Gateway
- **Resilience4j** - Circuit Breaker и Retry
- **Spring Boot Actuator** - мониторинг и метрики
- **Swagger/OpenAPI** - документация API
- **PostgreSQL** - база данных
- **Thymeleaf** - шаблонизатор для UI

## Микросервисы

### 1. Config Server (Порт 8888)
- Централизованное управление конфигурацией
- Интеграция с Eureka Server

### 2. Eureka Server (Порт 8761)
- Регистрация и обнаружение сервисов
- Мониторинг состояния сервисов

### 3. API Gateway (Порт 8080)
- Маршрутизация запросов к микросервисам
- Балансировка нагрузки
- Аутентификация и авторизация

### 4. User Service
- Управление пользователями
- Аутентификация и авторизация
- Профили пользователей

### 5. Music Service
- Работа с музыкой через VK API
- Поиск треков
- Статистика прослушиваний

### 6. Playlist Service
- Создание и управление плейлистами
- Добавление/удаление треков
- Совместные плейлисты

## Функциональность

### Основные возможности:
- 🔍 **Поиск музыки** - поиск треков в локальной базе и через Audius API
- 📝 **Управление плейлистами** - создание, редактирование, удаление плейлистов
- 👥 **Управление пользователями** - регистрация, аутентификация, профили
- ❤️ **Лайки и репосты** - взаимодействие с контентом
- 📊 **Статистика** - отслеживание прослушиваний и популярности
- 🔄 **Circuit Breaker** - устойчивость к сбоям внешних сервисов
- 📈 **Мониторинг** - метрики и логирование через Actuator

### Дополнительные возможности:
- 🎨 **Современный UI** - адаптивный интерфейс в стиле Spotify
- 📱 **Responsive Design** - поддержка мобильных устройств
- 🔒 **Безопасность** - Spring Security с BCrypt
- 📚 **API Документация** - Swagger/OpenAPI
- 🏥 **Health Checks** - проверка состояния сервисов

## Требования

- Java 17+
- Maven 3.6+
- PostgreSQL 12+
- Node.js (для фронтенд зависимостей)

## Установка и запуск

### 1. Клонирование репозитория
```bash
git clone <repository-url>
cd RPM5_Java/Pract4
```

### 2. Настройка базы данных
```sql
CREATE DATABASE music_cloud;
CREATE USER music_user WITH PASSWORD 'music_password';
GRANT ALL PRIVILEGES ON DATABASE music_cloud TO music_user;
```

### 3. Обновление конфигурации
Отредактируйте `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/music_cloud
spring.datasource.username=music_user
spring.datasource.password=music_password
```

### 4. Запуск приложения

#### Вариант 1: Запуск через Maven
```bash
mvn spring-boot:run
```

#### Вариант 2: Сборка и запуск JAR
```bash
mvn clean package
java -jar target/pr3-0.0.1-SNAPSHOT.jar
```

### 5. Доступ к приложению
- **Главная страница**: http://localhost:8080
- **API Документация**: http://localhost:8080/swagger-ui.html
- **Мониторинг**: http://localhost:8080/actuator
- **Eureka Dashboard**: http://localhost:8761

## API Endpoints

### User Service
- `GET /api/users` - получить всех пользователей
- `POST /api/users` - создать пользователя
- `GET /api/users/{id}` - получить пользователя по ID
- `PUT /api/users/{id}` - обновить пользователя
- `DELETE /api/users/{id}` - удалить пользователя

### Music Service
- `GET /api/music/tracks` - получить все треки
- `GET /api/music/search` - поиск треков
- `GET /api/music/search/audius` - поиск в Audius API
- `POST /api/music/tracks/{id}/play` - воспроизвести трек
- `POST /api/music/tracks/{id}/like` - лайкнуть трек

### Playlist Service
- `GET /api/playlists` - получить все плейлисты
- `POST /api/playlists` - создать плейлист
- `GET /api/playlists/{id}` - получить плейлист по ID
- `POST /api/playlists/{playlistId}/tracks/{trackId}` - добавить трек в плейлист

## Мониторинг и логирование

### Actuator Endpoints
- `/actuator/health` - состояние здоровья приложения
- `/actuator/info` - информация о приложении
- `/actuator/metrics` - метрики приложения
- `/actuator/loggers` - управление логгерами

### Circuit Breaker
- Настроен для VK API
- Автоматическое переключение на fallback при сбоях
- Метрики доступны через Actuator

## Настройка VK API

Для работы с VK API необходимо настроить токен доступа. Подробная инструкция доступна в файле [VK_API_SETUP.md](VK_API_SETUP.md).

### Быстрая настройка:

1. Получите токен доступа VK API (см. [VK_API_SETUP.md](VK_API_SETUP.md))
2. Установите переменную окружения:
   ```bash
   set VK_API_TOKEN=your_vk_token_here
   ```
3. Перезапустите приложение

### Доступные API endpoints для VK:

- `GET /api/music/search/vk?query=rock` - поиск треков в VK
- `GET /api/music/tracks/popular/vk` - популярные треки из VK
- `GET /api/music/tracks/vk/{vkId}` - получение трека по VK ID

## Разработка

### Структура проекта
```
src/main/java/com/example/Pract4/
├── config/          # Конфигурационные классы
├── controller/      # REST контроллеры
├── entity/          # JPA сущности
├── model/           # DTO модели
├── repository/      # JPA репозитории
└── service/         # Бизнес-логика

src/main/resources/
├── templates/       # Thymeleaf шаблоны
└── application.properties
```

### Добавление новых функций
1. Создайте entity в пакете `entity`
2. Создайте repository в пакете `repository`
3. Создайте service в пакете `service`
4. Создайте controller в пакете `controller`
5. Обновите конфигурацию при необходимости

## Troubleshooting

### Частые проблемы

1. **Ошибка подключения к базе данных**
   - Проверьте настройки в `application.properties`
   - Убедитесь, что PostgreSQL запущен
   - Проверьте права доступа пользователя

2. **Ошибка Eureka Server**
   - Убедитесь, что порт 8761 свободен
   - Проверьте настройки в `application.yml`

3. **Ошибка VK API**
   - Проверьте интернет-соединение
   - Убедитесь, что токен VK API настроен правильно
   - Circuit Breaker автоматически переключится на fallback

## Лицензия

MIT License

## Контакты

Для вопросов и предложений обращайтесь к команде разработки.
