package ro.example.lab9.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ro.example.lab9.model.Genre;
import ro.example.lab9.model.Movie;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    // ===== Exercitiul 1 - Query methods derivate din numele metodei =====
    // Spring Data citeste numele metodei si genereaza singur query-ul. Nu scriem nicio implementare.

    // TODO 1.1: Filmele unui gen. Declarati:
    //   List<Movie> findByGenre(Genre genre);

    // TODO 1.2: Filmele cu pretul cel mult maxPrice, ordonate crescator dupa pret. Declarati:
    //   List<Movie> findByPriceLessThanEqualOrderByPriceAsc(double maxPrice);

    // TODO 1.3: Filmele al caror titlu contine un text, indiferent de literele mari/mici.
    //   Scrieti voi numele metodei, folosind cuvintele cheie Containing si IgnoreCase.

    // ===== Exercitiul 2 - @Query =====

    // TODO 2.1: Pretul mediu al filmelor unui gen, cu JPQL (query pe ENTITATI si CAMPURI, nu pe tabele):
    //   @Query("select avg(m.price) from Movie m where m.genre = :genre")
    //   Double averagePrice(@Param("genre") Genre genre);

    // TODO 2.2: Cele mai scumpe `limit` filme, cu SQL nativ (query pe TABELE si COLOANE):
    //   @Query(value = "select * from movies order by price desc limit :limit", nativeQuery = true)
    //   List<Movie> findMostExpensive(@Param("limit") int limit);
}
