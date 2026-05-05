-- Udelp Music - Demo Data
-- (Usuarios eliminados)

-- Artists
MERGE INTO artists (id, name, bio, image_url) KEY(id) 
VALUES (1, 'Luna Serena', 'Artista indie folk con sonidos etéreos', '/images/luna-serena.jpg');
MERGE INTO artists (id, name, bio, image_url) KEY(id) 
VALUES (2, 'Los Dorados', 'Banda de rock alternativo con influencias latinas', '/images/los-dorados.jpg');
MERGE INTO artists (id, name, bio, image_url) KEY(id) 
VALUES (3, 'Café Nocturno', 'Jazz contemporáneo con toques electrónicos', '/images/cafe-nocturno.jpg');
MERGE INTO artists (id, name, bio, image_url) KEY(id) 
VALUES (4, 'Alma Digital', 'Synthwave y retrowave moderno', '/images/alma-digital.jpg');

-- Albums
MERGE INTO albums (id, title, cover_url, release_year, genre, artist_id) KEY(id) 
VALUES (1, 'Ecos del Amanecer', '/covers/ecos-amanecer.jpg', 2024, 'Indie Folk', 1);
MERGE INTO albums (id, title, cover_url, release_year, genre, artist_id) KEY(id) 
VALUES (2, 'Oro y Polvo', '/covers/oro-polvo.jpg', 2025, 'Rock Alternativo', 2);
MERGE INTO albums (id, title, cover_url, release_year, genre, artist_id) KEY(id) 
VALUES (3, 'Medianoche', '/covers/medianoche.jpg', 2024, 'Jazz', 3);
MERGE INTO albums (id, title, cover_url, release_year, genre, artist_id) KEY(id) 
VALUES (4, 'Circuitos del Alma', '/covers/circuitos-alma.jpg', 2025, 'Synthwave', 4);
MERGE INTO albums (id, title, cover_url, release_year, genre, artist_id) KEY(id) 
VALUES (5, 'Susurros', '/covers/susurros.jpg', 2025, 'Indie Folk', 1);

-- Songs - Album 1: Ecos del Amanecer
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (1, 'Primer Rayo', 234, 1, 'luna-serena/primer-rayo.mp3', 'Indie Folk', 1, 1);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (2, 'Caminos de Niebla', 198, 2, 'luna-serena/caminos-niebla.mp3', 'Indie Folk', 1, 1);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (3, 'Horizonte Suave', 267, 3, 'luna-serena/horizonte-suave.mp3', 'Indie Folk', 1, 1);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (4, 'Lluvia Interior', 312, 4, 'luna-serena/lluvia-interior.mp3', 'Indie Folk', 1, 1);

-- Songs - Album 2: Oro y Polvo
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (5, 'Fuego Lento', 245, 1, 'los-dorados/fuego-lento.mp3', 'Rock Alternativo', 2, 2);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (6, 'Calles Vacías', 210, 2, 'los-dorados/calles-vacias.mp3', 'Rock Alternativo', 2, 2);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (7, 'Rebelión Dorada', 278, 3, 'los-dorados/rebelion-dorada.mp3', 'Rock Alternativo', 2, 2);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (8, 'Polvo de Estrellas', 295, 4, 'los-dorados/polvo-estrellas.mp3', 'Rock Alternativo', 2, 2);

-- Songs - Album 3: Medianoche
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (9, 'Blues de las Tres', 356, 1, 'cafe-nocturno/blues-tres.mp3', 'Jazz', 3, 3);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (10, 'Sombras y Humo', 289, 2, 'cafe-nocturno/sombras-humo.mp3', 'Jazz', 3, 3);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (11, 'Último Café', 320, 3, 'cafe-nocturno/ultimo-cafe.mp3', 'Jazz', 3, 3);

-- Songs - Album 4: Circuitos del Alma
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (12, 'Neón y Silencio', 245, 1, 'alma-digital/neon-silencio.mp3', 'Synthwave', 4, 4);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (13, 'Corriente Alterna', 267, 2, 'alma-digital/corriente-alterna.mp3', 'Synthwave', 4, 4);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (14, 'Pulso Binario', 298, 3, 'alma-digital/pulso-binario.mp3', 'Synthwave', 4, 4);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (15, 'Ecos Digitales', 312, 4, 'alma-digital/ecos-digitales.mp3', 'Synthwave', 4, 4);

-- Songs - Album 5: Susurros
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (16, 'Brisa de Otoño', 203, 1, 'luna-serena/brisa-otono.mp3', 'Indie Folk', 5, 1);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (17, 'Carta sin Destino', 278, 2, 'luna-serena/carta-sin-destino.mp3', 'Indie Folk', 5, 1);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) 
VALUES (18, 'Viento del Sur', 245, 3, 'luna-serena/viento-sur.mp3', 'Indie Folk', 5, 1);
