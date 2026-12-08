package ro.example.lab8.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.example.lab8.model.Movie;
import ro.example.lab8.model.Screening;
import ro.example.lab8.service.MovieService;

import java.net.URI;
import java.util.List;

// Complet.
@RestController
@RequestMapping("/api/movies")
public class MovieRestController {

    private final MovieService movieService;

    public MovieRestController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public List<Movie> getMovies() {
        return movieService.getAll();
    }

    @GetMapping("/{id}")
    public Movie getMovie(@PathVariable Long id) {
        return movieService.getById(id);
    }

    @PostMapping
    public ResponseEntity<Movie> createMovie(@Valid @RequestBody Movie movie) {
        Movie saved = movieService.create(movie);
        return ResponseEntity.created(URI.create("/api/movies/" + saved.getId())).body(saved);
    }

    @GetMapping("/{id}/screenings")
    public List<Screening> getScreenings(@PathVariable Long id) {
        return movieService.getScreenings(id);
    }
}
