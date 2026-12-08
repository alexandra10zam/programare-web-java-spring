package ro.example.lab9.service;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import ro.example.lab9.exception.ResourceNotFoundException;
import ro.example.lab9.model.Genre;
import ro.example.lab9.model.Movie;
import ro.example.lab9.repository.MovieRepository;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    // Metode mostenite din JpaRepository: nu le-am declarat noi.
    public List<Movie> getAll() {
        return movieRepository.findAll(Sort.by("id"));
    }

    public Movie getById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Filmul " + id + " nu exista"));
    }

    // ===== Exercitiile 1 si 2 =====

    // TODO 1.1: return movieRepository.findByGenre(genre);
    public List<Movie> getByGenre(Genre genre) {
        throw new UnsupportedOperationException("TODO 1.1");
    }

    // TODO 1.2: return movieRepository.findByPriceLessThanEqualOrderByPriceAsc(maxPrice);
    public List<Movie> getCheaperThan(double maxPrice) {
        throw new UnsupportedOperationException("TODO 1.2");
    }

    // TODO 1.3: apelati metoda declarata de voi in MovieRepository.
    public List<Movie> searchByTitle(String text) {
        throw new UnsupportedOperationException("TODO 1.3");
    }

    // TODO 2.1: return movieRepository.averagePrice(genre);
    public Double getAveragePrice(Genre genre) {
        throw new UnsupportedOperationException("TODO 2.1");
    }

    // TODO 2.2: return movieRepository.findMostExpensive(limit);
    public List<Movie> getMostExpensive(int limit) {
        throw new UnsupportedOperationException("TODO 2.2");
    }
}
