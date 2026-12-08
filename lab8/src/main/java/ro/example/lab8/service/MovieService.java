package ro.example.lab8.service;

import org.springframework.stereotype.Service;
import ro.example.lab8.exception.ResourceNotFoundException;
import ro.example.lab8.model.Actor;
import ro.example.lab8.model.Movie;
import ro.example.lab8.model.Screening;
import ro.example.lab8.repository.ActorRepository;
import ro.example.lab8.repository.MovieRepository;

import java.util.List;
import java.util.Set;

// Complet. Foloseste repository-urile Spring Data JPA in locul ArrayList-ului / JdbcTemplate.
@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final ActorRepository actorRepository;

    public MovieService(MovieRepository movieRepository, ActorRepository actorRepository) {
        this.movieRepository = movieRepository;
        this.actorRepository = actorRepository;
    }

    public List<Movie> getAll() {
        return movieRepository.findAll();
    }

    public Movie getById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Filmul " + id + " nu exista"));
    }

    public Movie create(Movie movie) {
        return movieRepository.save(movie);
    }

    // Navigam relatia: Hibernate face SELECT-ul pe screenings abia acum (relatia este LAZY).
    public List<Screening> getScreenings(Long movieId) {
        return getById(movieId).getScreenings();
    }

    public List<Actor> getActors() {
        return actorRepository.findAll();
    }

    public Set<Movie> getMoviesOfActor(Long actorId) {
        return actorRepository.findById(actorId)
                .orElseThrow(() -> new ResourceNotFoundException("Actorul " + actorId + " nu exista"))
                .getMovies();
    }
}
