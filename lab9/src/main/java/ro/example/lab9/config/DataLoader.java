package ro.example.lab9.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ro.example.lab9.model.Genre;
import ro.example.lab9.model.Movie;
import ro.example.lab9.model.Screening;
import ro.example.lab9.repository.MovieRepository;
import ro.example.lab9.repository.ScreeningRepository;

import java.util.List;

// Complet: adauga datele initiale la fiecare pornire.
@Component
public class DataLoader implements CommandLineRunner {

    private final MovieRepository movieRepository;
    private final ScreeningRepository screeningRepository;

    public DataLoader(MovieRepository movieRepository, ScreeningRepository screeningRepository) {
        this.movieRepository = movieRepository;
        this.screeningRepository = screeningRepository;
    }

    @Override
    public void run(String... args) {
        Movie dune = new Movie("Dune", Genre.SCI_FI, 35);
        Movie oppenheimer = new Movie("Oppenheimer", Genre.DRAMA, 32);
        Movie barbie = new Movie("Barbie", Genre.COMEDY, 30);
        Movie interstellar = new Movie("Interstellar", Genre.SCI_FI, 28);
        Movie insideOut = new Movie("Inside Out 2", Genre.ANIMATION, 25);
        Movie batman = new Movie("The Batman", Genre.ACTION, 33);
        movieRepository.saveAll(List.of(dune, oppenheimer, barbie, interstellar, insideOut, batman));

        screeningRepository.saveAll(List.of(
                new Screening("18:00", "Sala 1", 40, dune),
                new Screening("21:00", "Sala 2", 12, dune),
                new Screening("19:30", "Sala 1", 0, oppenheimer),
                new Screening("17:00", "Sala 3", 25, interstellar),
                new Screening("16:00", "Sala 2", 30, insideOut)));

        System.out.println(">>> DataLoader: " + movieRepository.count() + " filme, "
                + screeningRepository.count() + " proiectii");
    }
}
