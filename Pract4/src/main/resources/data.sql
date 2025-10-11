-- Тестовые данные для треков
INSERT INTO track (id, title, artist, album, genre, duration, play_count, like_count, is_public, is_explicit, audius_id, created_at) VALUES
(1, 'Summer Vibes', 'DJ Sunshine', 'Beach Party', 'Electronic', 180, 1250, 89, true, false, 'audius_001', NOW()),
(2, 'Rock Anthem', 'Thunder Band', 'Power Rock', 'Rock', 240, 2100, 156, true, false, 'audius_002', NOW()),
(3, 'Pop Sensation', 'Star Singer', 'Hit Collection', 'Pop', 200, 3200, 234, true, false, 'audius_003', NOW()),
(4, 'Jazz Night', 'Smooth Sax', 'Midnight Blues', 'Jazz', 300, 890, 67, true, false, 'audius_004', NOW()),
(5, 'Electronic Dreams', 'Synth Master', 'Digital World', 'Electronic', 220, 1800, 145, true, false, 'audius_005', NOW()),
(6, 'Classical Beauty', 'Orchestra Pro', 'Symphony No.1', 'Classical', 450, 650, 45, true, false, 'audius_006', NOW()),
(7, 'Hip Hop Flow', 'MC Rapper', 'Street Stories', 'Hip Hop', 190, 2800, 198, true, true, 'audius_007', NOW()),
(8, 'Country Roads', 'Guitar Hero', 'Rural Life', 'Country', 210, 1200, 78, true, false, 'audius_008', NOW()),
(9, 'Reggae Rhythm', 'Island Sound', 'Tropical Vibes', 'Reggae', 250, 950, 56, true, false, 'audius_009', NOW()),
(10, 'Blues Soul', 'Deep Voice', 'Heart & Soul', 'Blues', 280, 1100, 89, true, false, 'audius_010', NOW()),
(11, 'Techno Beat', 'Cyber DJ', 'Future Sound', 'Techno', 200, 1500, 112, true, false, 'audius_011', NOW()),
(12, 'Folk Tales', 'Storyteller', 'Ancient Wisdom', 'Folk', 320, 800, 34, true, false, 'audius_012', NOW()),
(13, 'R&B Groove', 'Soul Singer', 'Love Songs', 'R&B', 230, 2200, 167, true, false, 'audius_013', NOW()),
(14, 'Metal Thunder', 'Heavy Metal', 'Power & Glory', 'Metal', 280, 1900, 134, true, true, 'audius_014', NOW()),
(15, 'Ambient Space', 'Cosmic Sound', 'Universe', 'Ambient', 400, 600, 23, true, false, 'audius_015', NOW()),
(16, 'Dance Floor', 'Party DJ', 'Night Club', 'Dance', 180, 3500, 289, true, false, 'audius_016', NOW()),
(17, 'Acoustic Melody', 'Guitar Solo', 'Pure Sound', 'Acoustic', 260, 1300, 98, true, false, 'audius_017', NOW()),
(18, 'Indie Vibes', 'Alternative Band', 'Underground', 'Indie', 220, 1100, 76, true, false, 'audius_018', NOW()),
(19, 'Latin Fire', 'Salsa King', 'Hot Rhythm', 'Latin', 200, 1600, 123, true, false, 'audius_019', NOW()),
(20, 'World Music', 'Global Sounds', 'Cultural Mix', 'World', 350, 900, 45, true, false, 'audius_020', NOW());

-- Тестовые данные для пользователей
INSERT INTO users (id, username, email, password, subscription_type, is_active, created_at) VALUES
(1, 'musiclover', 'music@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'PREMIUM', true, NOW()),
(2, 'djpro', 'dj@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'PREMIUM', true, NOW()),
(3, 'listener', 'listener@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'FREE', true, NOW());

-- Тестовые данные для ролей пользователей
INSERT INTO user_roles (user_id, role) VALUES
(1, 'USER'),
(2, 'USER'),
(3, 'USER');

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

-- Локальные треки
INSERT INTO track (id, title, artist, album, genre, duration, play_count, repost_count, is_public, is_explicit, audio_url, created_at) VALUES
(21, 'Шёлк', 'Ваня Дмитриенко', 'Single', 'Pop', 240, 0, 0, true, false, '/music/Ваня Дмитриенко - Шёлк (zaycev.net).mp3', NOW());



