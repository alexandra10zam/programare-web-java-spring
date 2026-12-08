package ro.example.lab8.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.lab8.model.Movie;

// Spring Data JPA genereaza implementarea: save, findAll, findById, deleteById, count ...
// Detalii despre Spring Data JPA in Laboratorul 9.
public interface MovieRepository extends JpaRepository<Movie, Long> {
}
