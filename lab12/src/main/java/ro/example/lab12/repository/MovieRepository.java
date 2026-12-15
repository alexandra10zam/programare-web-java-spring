package ro.example.lab12.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.lab12.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
