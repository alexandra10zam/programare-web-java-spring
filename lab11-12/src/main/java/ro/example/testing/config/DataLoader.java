package ro.example.testing.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ro.example.testing.model.*;
import ro.example.testing.repository.BookingRepository;
import ro.example.testing.repository.CustomerRepository;
import ro.example.testing.repository.MovieRepository;
import ro.example.testing.repository.ScreeningRepository;

import java.util.List;

// Complet: datele initiale, la fiecare pornire. Ana are deja o rezervare de 2 locuri la proiectia 1.
@Component
public class DataLoader implements CommandLineRunner {

    private final MovieRepository movieRepository;
    private final ScreeningRepository screeningRepository;
    private final CustomerRepository customerRepository;
    private final BookingRepository bookingRepository;

    public DataLoader(MovieRepository movieRepository, ScreeningRepository screeningRepository,
                      CustomerRepository customerRepository, BookingRepository bookingRepository) {
        this.movieRepository = movieRepository;
        this.screeningRepository = screeningRepository;
        this.customerRepository = customerRepository;
        this.bookingRepository = bookingRepository;
    }

    @Override
    public void run(String... args) {
        Movie dune = new Movie("Dune", Genre.SCI_FI, 35);
        Movie oppenheimer = new Movie("Oppenheimer", Genre.DRAMA, 32);
        Movie barbie = new Movie("Barbie", Genre.COMEDY, 30);
        Movie interstellar = new Movie("Interstellar", Genre.SCI_FI, 28);
        movieRepository.saveAll(List.of(dune, oppenheimer, barbie, interstellar));

        Screening duneEvening = new Screening("18:00", "Sala 1", 38, dune);
        screeningRepository.saveAll(List.of(
                duneEvening,
                new Screening("21:00", "Sala 2", 12, dune),
                new Screening("19:30", "Sala 1", 0, oppenheimer),
                new Screening("17:00", "Sala 3", 25, interstellar)));

        Customer ana = customerRepository.save(new Customer("Ana Popescu", "ana@fmi.ro"));
        bookingRepository.save(new Booking(ana, duneEvening, 2));

        System.out.println(">>> DataLoader: " + movieRepository.count() + " filme, " + screeningRepository.count()
                + " proiectii, " + customerRepository.count() + " client, " + bookingRepository.count() + " rezervare");
    }
}
