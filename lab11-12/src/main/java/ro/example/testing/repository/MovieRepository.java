package ro.example.testing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.testing.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
