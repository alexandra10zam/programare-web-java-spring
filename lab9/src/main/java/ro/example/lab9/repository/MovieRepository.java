package ro.example.lab9.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ro.example.lab9.model.Genre;
import ro.example.lab9.model.Movie;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    // ===== Exercitiul 1 - Query methods derivate din numele metodei =====

    // SELECT ... FROM movies WHERE genre = ?
    List<Movie> findByGenre(Genre genre);

    // SELECT ... FROM movies WHERE price <= ? ORDER BY price ASC
    List<Movie> findByPriceLessThanEqualOrderByPriceAsc(double maxPrice);

    // SELECT ... FROM movies WHERE upper(title) LIKE upper('%' || ? || '%')
    List<Movie> findByTitleContainingIgnoreCase(String text);

    // ===== Exercitiul 2 - @Query =====

    // JPQL: lucreaza cu entitatea Movie si campurile ei. Hibernate il traduce in SQL.
    @Query("select avg(m.price) from Movie m where m.genre = :genre")
    Double averagePrice(@Param("genre") Genre genre);

    // SQL nativ: lucreaza direct cu tabela movies. Trimis la PostgreSQL asa cum e scris.
    @Query(value = "select * from movies order by price desc limit :limit", nativeQuery = true)
    List<Movie> findMostExpensive(@Param("limit") int limit);
}
