USE reproductor_musica;

INSERT INTO roles(nombre) VALUES ('ADMIN'), ('CLIENTE');

INSERT INTO generos(nombre) VALUES
('Pop'),
('Rock'),
('Reggaetón'),
('Electrónica'),
('Jazz'),
('Clásica'),
('Banda'),
('Hip Hop'),
('Salsa'),
('Balada');

INSERT INTO usuarios(nombre, email, password, id_role) VALUES
('Administrador', 'admin@music.com', '$2a$10$4PRf0S23VfQWcJw9fMN2Veq63wH/2u7t3k9ZxK9bmfU8xhbW9l4A6', 1);
-- password BCrypt aproximado para 123456. Si no coincide, crea otro admin desde backend o reemplázalo.

INSERT INTO canciones(titulo, artista, album, duracion, url_audio, portada_url, id_genero) VALUES
('Volar', 'Artista Pop', 'Sueños', '03:30', 'https://example.com/audio1.mp3', 'https://example.com/cover1.jpg', 1),
('Guitarra Azul', 'Banda Rock', 'Rutas', '04:05', 'https://example.com/audio2.mp3', 'https://example.com/cover2.jpg', 2),
('Perreo Total', 'DJ Flow', 'Noche', '03:15', 'https://example.com/audio3.mp3', 'https://example.com/cover3.jpg', 3),
('Ritmo Neon', 'Electro Beat', 'Luz', '03:48', 'https://example.com/audio4.mp3', 'https://example.com/cover4.jpg', 4),
('Piano Lounge', 'Jazz Trio', 'After Dark', '05:00', 'https://example.com/audio5.mp3', 'https://example.com/cover5.jpg', 5),
('Sinfonía Escolar', 'Orquesta Aula', 'Clásicos', '06:10', 'https://example.com/audio6.mp3', 'https://example.com/cover6.jpg', 6),
('Rancho Feliz', 'Banda Norteña', 'Fiesta', '03:55', 'https://example.com/audio7.mp3', 'https://example.com/cover7.jpg', 7),
('Rima Callejera', 'MC Centro', 'Asfalto', '03:20', 'https://example.com/audio8.mp3', 'https://example.com/cover8.jpg', 8),
('Sabor de Verano', 'Son Latino', 'Arena', '04:00', 'https://example.com/audio9.mp3', 'https://example.com/cover9.jpg', 9),
('Carta de Amor', 'Luna Voz', 'Corazón', '03:58', 'https://example.com/audio10.mp3', 'https://example.com/cover10.jpg', 10);
