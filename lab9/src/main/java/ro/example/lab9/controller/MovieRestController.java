package ro.example.lab9.controller;

import org.springframework.web.bind.annotation.*;
import ro.example.lab9.model.Genre;
import ro.example.lab9.model.Movie;
import ro.example.lab9.service.MovieService;

import java.util.List;
import java.util.Map;

// Complet.
@RestController
@RequestMapping("/api/movies")
public class MovieRestController {

    private final MovieService movieService;

    public MovieRestController(MovieService movieService) {
        this.movieService = movieService;
    }

    // GET /api/movies, ?genre=SCI_FI, ?maxPrice=30 sau ?title=in
    @GetMapping
    public List<Movie> getMovies(@RequestParam(required = false) Genre genre,
                                 @RequestParam(required = false) Double maxPrice,
                                 @RequestParam(required = false) String title) {
        if (genre != null) {
            return movieService.getByGenre(genre);
        }
        if (maxPrice != null) {
            return movieService.getCheaperThan(maxPrice);
        }
        if (title != null) {
            return movieService.searchByTitle(title);
        }
        return movieService.getAll();
    }

    @GetMapping("/{id}")
    public Movie getMovie(@PathVariable Long id) {
        return movieService.getById(id);
    }

    // GET /api/movies/average-price?genre=SCI_FI
    @GetMapping("/average-price")
    public Map<String, Object> getAveragePrice(@RequestParam Genre genre) {
        Double average = movieService.getAveragePrice(genre);
        return Map.of("genre", genre, "averagePrice", average == null ? 0 : average);
    }

    // GET /api/movies/top?limit=3
    @GetMapping("/top")
    public List<Movie> getMostExpensive(@RequestParam(defaultValue = "3") int limit) {
        return movieService.getMostExpensive(limit);
    }
}
