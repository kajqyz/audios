-- Скрипт для инициализации базы данных PostgreSQL
-- Подключение к базе данных Java

-- Создание таблиц (если не существуют)
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    subscription_type VARCHAR(20) NOT NULL DEFAULT 'FREE',
    is_active BOOLEAN DEFAULT true,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS user_roles (
    user_id BIGINT REFERENCES users(id),
    role VARCHAR(20) NOT NULL,
    PRIMARY KEY (user_id, role)
);

CREATE TABLE IF NOT EXISTS track (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    artist VARCHAR(255) NOT NULL,
    album VARCHAR(255),
    genre VARCHAR(50),
    duration INTEGER,
    play_count INTEGER DEFAULT 0,
    like_count INTEGER DEFAULT 0,
    repost_count INTEGER DEFAULT 0,
    is_public BOOLEAN DEFAULT true,
    is_explicit BOOLEAN DEFAULT false,
    audius_id VARCHAR(100),
    vk_id VARCHAR(100),
    cover_art_url VARCHAR(500),
    audio_url VARCHAR(500),
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS playlist (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    user_id BIGINT REFERENCES users(id),
    is_public BOOLEAN DEFAULT true,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS user_track_interaction (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT REFERENCES users(id),
    track_id BIGINT REFERENCES track(id),
    interaction_type VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS news_articles (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    content TEXT NOT NULL,
    detailed_content TEXT,
    link VARCHAR(500),
    author_id BIGINT REFERENCES users(id),
    is_published BOOLEAN DEFAULT true,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Очистка существующих данных
DELETE FROM user_track_interaction;
DELETE FROM playlist;
DELETE FROM track;
DELETE FROM user_roles;
DELETE FROM users;
DELETE FROM news_articles;

-- Тестовые данные для пользователей
INSERT INTO users (id, username, email, password, subscription_type, is_active, created_at) VALUES
(1, 'musiclover', 'music@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'PREMIUM', true, NOW()),
(2, 'djpro', 'dj@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'PREMIUM', true, NOW()),
(3, 'listener', 'listener@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'FREE', true, NOW()),
(4, 'manager', 'manager@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'PREMIUM', true, NOW());

-- Тестовые данные для ролей пользователей
INSERT INTO user_roles (user_id, role) VALUES
(1, 'USER'),
(2, 'USER'),
(3, 'USER'),
(4, 'MANAGER');

-- Тестовые данные для треков
INSERT INTO track (id, title, artist, album, genre, duration, play_count, like_count, repost_count, is_public, is_explicit, audius_id, created_at) VALUES
(1, 'Summer Vibes', 'DJ Sunshine', 'Beach Party', 'Electronic', 180, 1250, 89, 12, true, false, 'audius_001', NOW()),
(2, 'Rock Anthem', 'Thunder Band', 'Power Rock', 'Rock', 240, 2100, 156, 23, true, false, 'audius_002', NOW()),
(3, 'Pop Sensation', 'Star Singer', 'Hit Collection', 'Pop', 200, 3200, 234, 45, true, false, 'audius_003', NOW()),
(4, 'Jazz Night', 'Smooth Sax', 'Midnight Blues', 'Jazz', 300, 890, 67, 8, true, false, 'audius_004', NOW()),
(5, 'Electronic Dreams', 'Synth Master', 'Digital World', 'Electronic', 220, 1800, 145, 19, true, false, 'audius_005', NOW()),
(6, 'Classical Beauty', 'Orchestra Pro', 'Symphony No.1', 'Classical', 450, 650, 45, 5, true, false, 'audius_006', NOW()),
(7, 'Hip Hop Flow', 'MC Rapper', 'Street Stories', 'Hip Hop', 190, 2800, 198, 34, true, true, 'audius_007', NOW()),
(8, 'Country Roads', 'Guitar Hero', 'Rural Life', 'Country', 210, 1200, 78, 9, true, false, 'audius_008', NOW()),
(9, 'Reggae Rhythm', 'Island Sound', 'Tropical Vibes', 'Reggae', 250, 950, 56, 7, true, false, 'audius_009', NOW()),
(10, 'Blues Soul', 'Deep Voice', 'Heart & Soul', 'Blues', 280, 1100, 89, 11, true, false, 'audius_010', NOW()),
(11, 'Techno Beat', 'Cyber DJ', 'Future Sound', 'Techno', 200, 1500, 112, 15, true, false, 'audius_011', NOW()),
(12, 'Folk Tales', 'Storyteller', 'Ancient Wisdom', 'Folk', 320, 800, 34, 4, true, false, 'audius_012', NOW()),
(13, 'R&B Groove', 'Soul Singer', 'Love Songs', 'R&B', 230, 2200, 167, 28, true, false, 'audius_013', NOW()),
(14, 'Metal Thunder', 'Heavy Metal', 'Power & Glory', 'Metal', 280, 1900, 134, 22, true, true, 'audius_014', NOW()),
(15, 'Ambient Space', 'Cosmic Sound', 'Universe', 'Ambient', 400, 600, 23, 3, true, false, 'audius_015', NOW()),
(16, 'Dance Floor', 'Party DJ', 'Night Club', 'Dance', 180, 3500, 289, 56, true, false, 'audius_016', NOW()),
(17, 'Acoustic Melody', 'Guitar Solo', 'Pure Sound', 'Acoustic', 260, 1300, 98, 13, true, false, 'audius_017', NOW()),
(18, 'Indie Vibes', 'Alternative Band', 'Underground', 'Indie', 220, 1100, 76, 10, true, false, 'audius_018', NOW()),
(19, 'Latin Fire', 'Salsa King', 'Hot Rhythm', 'Latin', 200, 1600, 123, 18, true, false, 'audius_019', NOW()),
(20, 'World Music', 'Global Sounds', 'Cultural Mix', 'World', 350, 900, 45, 6, true, false, 'audius_020', NOW());

-- Тестовые данные для плейлистов
INSERT INTO playlist (id, name, description, user_id, is_public, created_at) VALUES
(1, 'My Favorites', 'Collection of my favorite tracks', 1, true, NOW()),
(2, 'Workout Mix', 'High energy tracks for workouts', 1, true, NOW()),
(3, 'Chill Vibes', 'Relaxing music for evening', 2, true, NOW()),
(4, 'Party Hits', 'Best tracks for parties', 2, true, NOW());

-- Тестовые данные для взаимодействий пользователей с треками
INSERT INTO user_track_interaction (id, user_id, track_id, interaction_type, created_at) VALUES
(1, 1, 1, 'LIKE', NOW()),
(2, 1, 2, 'LIKE', NOW()),
(3, 1, 3, 'LIKE', NOW()),
(4, 2, 4, 'LIKE', NOW()),
(5, 2, 5, 'LIKE', NOW()),
(6, 3, 6, 'LIKE', NOW()),
(7, 3, 7, 'LIKE', NOW()),
(8, 1, 8, 'PLAY', NOW()),
(9, 1, 9, 'PLAY', NOW()),
(10, 2, 10, 'PLAY', NOW());

-- Тестовые данные для новостей
INSERT INTO news_articles (id, title, content, detailed_content, link, author_id, is_published, created_at) VALUES
(1, 'Taylor Swift анонсировала новый альбом', 
 'Поп-звезда Тейлор Свифт объявила о выходе своего нового альбома ''The Tortured Poets Department'' на церемонии ''Грэмми''. Альбом содержит 16 треков и уже получил восторженные отзывы критиков.',
 'Поп-звезда Тейлор Свифт объявила о выходе своего нового альбома ''The Tortured Poets Department'' на церемонии ''Грэмми''. Альбом содержит 16 треков и уже получил восторженные отзывы критиков.\n\nАльбом представляет собой концептуальную работу, в которой Свифт исследует темы любви, потери и самопознания. Каждый трек рассказывает уникальную историю, создавая целостное повествование о человеческих эмоциях.\n\nПродюсерская работа над альбомом велась совместно с Джеком Антоноффом и Аароном Десснером, что обеспечило разнообразие звучания от интимных баллад до энергичных поп-композиций.\n\nФанаты уже начали анализировать тексты песен, находя скрытые отсылки к предыдущим работам артистки и личным переживаниям. Альбом стал одним из самых ожидаемых релизов года.',
 'https://example.com/taylor-swift-news', 4, true, NOW()),
(2, 'Billie Eilish выпустила новый сингл',
 'Билли Айлиш представила свой последний сингл ''What Was I Made For?'' из саундтрека к фильму ''Барби''. Трек уже стал вирусным в социальных сетях.',
 'Билли Айлиш представила свой последний сингл ''What Was I Made For?'' из саундтрека к фильму ''Барби''. Трек уже стал вирусным в социальных сетях.\n\nПесня отражает глубокие философские размышления о предназначении и смысле существования, что идеально подходит к концепции фильма ''Барби''. Айлиш написала трек специально для саундтрека, вдохновившись сценарием фильма.\n\nМузыкальное сопровождение отличается минималистичным подходом с акцентом на вокал артистки и эмоциональную глубину текста. Продюсерская работа Финеаса О''Коннелла создает атмосферу интроспекции и меланхолии.\n\nТрек получил высокие оценки критиков и стал одним из самых обсуждаемых музыкальных релизов года, демонстрируя зрелость и художественную глубину молодой артистки.',
 'https://example.com/billie-eilish-news', 4, true, NOW()),
(3, 'Spotify запускает новую функцию AI DJ',
 'Spotify представил новую функцию AI DJ, которая предлагает персонализированные плейлисты и комментарии. Новая система анализирует музыкальные предпочтения пользователя.',
 'Spotify представил новую функцию AI DJ, которая предлагает персонализированные плейлисты и комментарии. Новая система анализирует музыкальные предпочтения пользователя.\n\nИскусственный интеллект использует машинное обучение для анализа истории прослушивания, времени суток и настроения пользователя. Система создает уникальные плейлисты и добавляет комментарии в стиле радио-диджея.\n\nФункция доступна для премиум-подписчиков и использует голосовые технологии для создания персонализированного опыта прослушивания музыки.',
 'https://example.com/spotify-ai-news', 4, true, NOW());

-- Сброс последовательностей
SELECT setval('users_id_seq', (SELECT MAX(id) FROM users));
SELECT setval('track_id_seq', (SELECT MAX(id) FROM track));
SELECT setval('playlist_id_seq', (SELECT MAX(id) FROM playlist));
SELECT setval('user_track_interaction_id_seq', (SELECT MAX(id) FROM user_track_interaction));
SELECT setval('news_articles_id_seq', (SELECT MAX(id) FROM news_articles));

-- Проверка данных
SELECT 'Users count: ' || COUNT(*) FROM users;
SELECT 'Tracks count: ' || COUNT(*) FROM track;
SELECT 'Playlists count: ' || COUNT(*) FROM playlist;
SELECT 'Interactions count: ' || COUNT(*) FROM user_track_interaction;
SELECT 'News articles count: ' || COUNT(*) FROM news_articles;


