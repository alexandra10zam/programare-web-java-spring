package ro.example.lab8.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.example.lab8.model.Actor;
import ro.example.lab8.model.Movie;
import ro.example.lab8.service.MovieService;

import java.util.List;
import java.util.Set;

// Complet.
@RestController
@RequestMapping("/api/actors")
public class ActorRestController {

    private final MovieService movieService;

    public ActorRestController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public List<Actor> getActors() {
        return movieService.getActors();
    }

    // Bonus (TODO 4.2): filmele unui actor, prin partea inversa a relatiei Many-to-Many.
    @GetMapping("/{id}/movies")
    public Set<Movie> getMovies(@PathVariable Long id) {
        return movieService.getMoviesOfActor(id);
    }
}
