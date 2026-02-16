-- Películas de Spider-Man (10 registros)
INSERT INTO movies (id, title, duration, genre, relase_date, rating, status) VALUES
(gen_random_uuid(), 'Spider-Man', 121, 'Acción', '2002-05-03', 7.4, true),
(gen_random_uuid(), 'Spider-Man 2', 127, 'Acción', '2004-06-30', 7.5, true),
(gen_random_uuid(), 'Spider-Man 3', 139, 'Acción', '2007-05-04', 6.3, true),
(gen_random_uuid(), 'The Amazing Spider-Man', 136, 'Acción', '2012-07-03', 7.0, true),
(gen_random_uuid(), 'The Amazing Spider-Man 2', 142, 'Acción', '2014-05-02', 6.6, true),
(gen_random_uuid(), 'Spider-Man: Homecoming', 133, 'Acción', '2017-07-07', 7.4, true),
(gen_random_uuid(), 'Spider-Man: Far From Home', 129, 'Acción', '2019-07-02', 7.4, true),
(gen_random_uuid(), 'Spider-Man: No Way Home', 148, 'Acción', '2021-12-17', 8.2, true),
(gen_random_uuid(), 'Spider-Man: Into the Spider-Verse', 117, 'Animación', '2018-12-14', 8.4, true),
(gen_random_uuid(), 'Spider-Man: Across the Spider-Verse', 140, 'Animación', '2023-06-02', 8.7, true);

-- Películas de Dune (2 registros)
INSERT INTO movies (id, title, duration, genre, relase_date, rating, status) VALUES
(gen_random_uuid(), 'Dune', 155, 'Ciencia Ficción', '2021-10-22', 8.0, true),
(gen_random_uuid(), 'Dune: Part Two', 166, 'Ciencia Ficción', '2024-03-01', 8.8, true);

-- Películas de Piratas del Caribe (3 registros)
INSERT INTO movies (id, title, duration, genre, relase_date, rating, status) VALUES
(gen_random_uuid(), 'Pirates of the Caribbean: Curse', 143, 'Acción', '2003-07-09', 8.1, true),
(gen_random_uuid(), 'Pirates of the Caribbean: Dead Man', 151, 'Acción', '2006-07-07', 7.4, true),
(gen_random_uuid(), 'Pirates of the Caribbean: At World', 169, 'Acción', '2007-05-25', 7.1, true);

-- Películas famosas de géneros variados (5 registros)
INSERT INTO movies (id, title, duration, genre, relase_date, rating, status) VALUES
(gen_random_uuid(), 'The Shawshank Redemption', 142, 'Drama', '1994-09-23', 9.3, true),
(gen_random_uuid(), 'Inception', 148, 'Ciencia Ficción', '2010-07-16', 8.8, true),
(gen_random_uuid(), 'The Dark Knight', 152, 'Acción', '2008-07-18', 9.0, true),
(gen_random_uuid(), 'Forrest Gump', 142, 'Drama', '1994-07-06', 8.8, true),
(gen_random_uuid(), 'Titanic', 194, 'Romance', '1997-12-19', 7.9, true);

-- Películas de géneros variados (10 registros adicionales)
INSERT INTO movies (id, title, duration, genre, relase_date, rating, status) VALUES
(gen_random_uuid(), 'The Silence of the Lambs', 118, 'Suspenso', '1991-02-14', 8.6, true),
(gen_random_uuid(), 'Get Out', 104, 'Terror', '2017-02-24', 7.7, true),
(gen_random_uuid(), 'A Quiet Place', 90, 'Terror', '2018-04-06', 7.5, true),
(gen_random_uuid(), 'Hereditary', 127, 'Terror', '2018-06-08', 7.3, true),
(gen_random_uuid(), 'The Conjuring', 112, 'Terror', '2013-07-19', 7.5, true),
(gen_random_uuid(), 'Toy Story', 81, 'Animación', '1995-11-22', 8.3, true),
(gen_random_uuid(), 'The Grand Budapest Hotel', 99, 'Comedia', '2014-03-28', 8.1, true),
(gen_random_uuid(), 'Parasite', 132, 'Suspenso', '2019-05-30', 8.5, true),
(gen_random_uuid(), 'Interstellar', 169, 'Ciencia Ficción', '2014-11-07', 8.7, true),
(gen_random_uuid(), 'La La Land', 128, 'Romance', '2016-12-09', 8.0, true);

