package ro.example.testing.controller;

import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.example.testing.exception.ResourceNotFoundException;
import ro.example.testing.model.Customer;
import ro.example.testing.model.Movie;
import ro.example.testing.model.Screening;
import ro.example.testing.repository.CustomerRepository;
import ro.example.testing.repository.MovieRepository;
import ro.example.testing.repository.ScreeningRepository;
import ro.example.testing.service.BookingService;

import java.util.List;
import java.util.Map;

// Complet: cereri de verificare (filme, proiectii, clienti, incasari).
@RestController
@RequestMapping("/api")
public class CinemaRestController {

    private final MovieRepository movieRepository;
    private final ScreeningRepository screeningRepository;
    private final CustomerRepository customerRepository;
    private final BookingService bookingService;

    public CinemaRestController(MovieRepository movieRepository, ScreeningRepository screeningRepository,
                                CustomerRepository customerRepository, BookingService bookingService) {
        this.movieRepository = movieRepository;
        this.screeningRepository = screeningRepository;
        this.customerRepository = customerRepository;
        this.bookingService = bookingService;
    }

    @GetMapping("/movies")
    public List<Movie> getMovies() {
        return movieRepository.findAll(Sort.by("id"));
    }

    @GetMapping("/screenings")
    public List<Screening> getScreenings() {
        return screeningRepository.findAll(Sort.by("id"));
    }

    @GetMapping("/screenings/{id}")
    public Screening getScreening(@PathVariable Long id) {
        return screeningRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proiectia " + id + " nu exista"));
    }

    @GetMapping("/customers")
    public List<Customer> getCustomers() {
        return customerRepository.findAll(Sort.by("id"));
    }

    // GET /api/movies/1/revenue
    @GetMapping("/movies/{id}/revenue")
    public Map<String, Object> getRevenue(@PathVariable Long id) {
        return Map.of("movieId", id, "revenue", bookingService.getRevenue(id));
    }
}
