package ro.example.lab10.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.lab10.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
