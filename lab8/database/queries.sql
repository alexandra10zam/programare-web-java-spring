-- Query-uri utile in pgAdmin (Query Tool, pe baza cinema_lab8).
-- Tabelele sunt create de Hibernate la pornirea aplicatiei: nu le creati de mana.

SELECT * FROM movies ORDER BY id;
SELECT * FROM screenings ORDER BY id;
SELECT * FROM movie_details ORDER BY id;
SELECT * FROM actors ORDER BY id;
SELECT * FROM movie_actors ORDER BY movie_id, actor_id;

-- Filmele cu actorii lor, prin tabela de legatura:
SELECT m.title, a.name
FROM movies m
JOIN movie_actors ma ON ma.movie_id = m.id
JOIN actors a ON a.id = ma.actor_id
ORDER BY m.id;
