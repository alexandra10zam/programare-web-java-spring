package ro.example.lab11.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.lab11.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
