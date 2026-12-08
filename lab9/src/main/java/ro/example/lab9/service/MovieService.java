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

    public List<Movie> getByGenre(Genre genre) {
        return movieRepository.findByGenre(genre);
    }

    public List<Movie> getCheaperThan(double maxPrice) {
        return movieRepository.findByPriceLessThanEqualOrderByPriceAsc(maxPrice);
    }

    public List<Movie> searchByTitle(String text) {
        return movieRepository.findByTitleContainingIgnoreCase(text);
    }

    public Double getAveragePrice(Genre genre) {
        return movieRepository.averagePrice(genre);
    }

    public List<Movie> getMostExpensive(int limit) {
        return movieRepository.findMostExpensive(limit);
    }
}
