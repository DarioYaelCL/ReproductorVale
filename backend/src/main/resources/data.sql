-- Udelp Music - Demo Data
-- (Usuarios eliminados)

-- Artists
MERGE INTO artists (id, name, bio, image_url) KEY(id) VALUES (1, 'Fractal Fungi', 'Electronic and bass music producer', '/images/fractal-fungi.jpg');
MERGE INTO artists (id, name, bio, image_url) KEY(id) VALUES (2, 'Cosmic Beatz', 'Lofi and synthwave creator', '/images/cosmic-beatz.jpg');
MERGE INTO artists (id, name, bio, image_url) KEY(id) VALUES (3, 'Nebula Sound', 'Ambient and space sounds', '/images/nebula-sound.jpg');

-- Albums
MERGE INTO albums (id, title, cover_url, release_year, genre, artist_id) KEY(id) VALUES (1, 'Mushroom Grooves', '/covers/mushroom-grooves.jpg', 2025, 'Electronic', 1);
MERGE INTO albums (id, title, cover_url, release_year, genre, artist_id) KEY(id) VALUES (2, 'Mycelium Network', '/covers/mycelium.jpg', 2025, 'Electronic', 1);
MERGE INTO albums (id, title, cover_url, release_year, genre, artist_id) KEY(id) VALUES (3, 'Deep Space', '/covers/deep-space.jpg', 2024, 'Lofi', 2);
MERGE INTO albums (id, title, cover_url, release_year, genre, artist_id) KEY(id) VALUES (4, 'Black Hole', '/covers/black-hole.jpg', 2024, 'Synthwave', 2);
MERGE INTO albums (id, title, cover_url, release_year, genre, artist_id) KEY(id) VALUES (5, 'Stardust', '/covers/stardust.jpg', 2023, 'Ambient', 3);
MERGE INTO albums (id, title, cover_url, release_year, genre, artist_id) KEY(id) VALUES (6, 'Supernova', '/covers/supernova.jpg', 2023, 'Ambient', 3);

-- Songs
-- Songs - Album 1
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (1, 'Track 1', 180, 1, '49563__fractalfungi__czbas001.wav', 'Electronic', 1, 1);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (2, 'Track 2', 180, 2, '49564__fractalfungi__czbas002.wav', 'Electronic', 1, 1);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (3, 'Track 3', 180, 3, '49565__fractalfungi__czbas003.wav', 'Electronic', 1, 1);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (4, 'Track 4', 180, 4, '49566__fractalfungi__czbas004.wav', 'Electronic', 1, 1);

-- Songs - Album 2
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (5, 'Track 5', 180, 1, '49567__fractalfungi__czbas005.wav', 'Electronic', 2, 1);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (6, 'Track 6', 180, 2, '49568__fractalfungi__czbas006.wav', 'Electronic', 2, 1);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (7, 'Track 7', 180, 3, '49569__fractalfungi__czbas007.wav', 'Electronic', 2, 1);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (8, 'Track 8', 180, 4, '49570__fractalfungi__czbas008.wav', 'Electronic', 2, 1);

-- Songs - Album 3
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (9, 'Track 9', 180, 1, '49571__fractalfungi__czbas009.wav', 'Lofi', 3, 2);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (10, 'Track 10', 180, 2, '49572__fractalfungi__czbas010.wav', 'Lofi', 3, 2);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (11, 'Track 11', 180, 3, '49573__fractalfungi__czbas011.wav', 'Lofi', 3, 2);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (12, 'Track 12', 180, 4, '49574__fractalfungi__czbas012.wav', 'Lofi', 3, 2);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (13, 'Track 13', 180, 5, '49575__fractalfungi__czbas013.wav', 'Lofi', 3, 2);

-- Songs - Album 4
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (14, 'Track 14', 180, 1, '49576__fractalfungi__czbas014.wav', 'Synthwave', 4, 2);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (15, 'Track 15', 180, 2, '49577__fractalfungi__czbas015.wav', 'Synthwave', 4, 2);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (16, 'Track 16', 180, 3, '49578__fractalfungi__czbas016.wav', 'Synthwave', 4, 2);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (17, 'Track 17', 180, 4, '49579__fractalfungi__czbas017.wav', 'Synthwave', 4, 2);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (18, 'Track 18', 180, 5, '49580__fractalfungi__czbas018.wav', 'Synthwave', 4, 2);

-- Songs - Album 5
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (19, 'Track 19', 180, 1, '49581__fractalfungi__czbas019.wav', 'Ambient', 5, 3);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (20, 'Track 20', 180, 2, '49582__fractalfungi__czbas020.wav', 'Ambient', 5, 3);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (21, 'Track 21', 180, 3, '49583__fractalfungi__czbas021.wav', 'Ambient', 5, 3);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (22, 'Track 22', 180, 4, '49584__fractalfungi__czbas022.wav', 'Ambient', 5, 3);

-- Songs - Album 6
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (23, 'Track 23', 180, 1, '49585__fractalfungi__czbas023.wav', 'Ambient', 6, 3);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (24, 'Track 24', 180, 2, '49586__fractalfungi__czbas024.wav', 'Ambient', 6, 3);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (25, 'Track 25', 180, 3, '49587__fractalfungi__czbas025.wav', 'Ambient', 6, 3);
MERGE INTO songs (id, title, duration_seconds, track_number, file_path, genre, album_id, artist_id) KEY(id) VALUES (26, 'Track 26', 180, 4, '49588__fractalfungi__czbas026.wav', 'Ambient', 6, 3);
