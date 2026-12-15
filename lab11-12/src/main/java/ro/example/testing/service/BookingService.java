package ro.example.testing.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.example.testing.exception.BookingRuleException;
import ro.example.testing.exception.NotEnoughSeatsException;
import ro.example.testing.exception.ResourceNotFoundException;
import ro.example.testing.model.*;
import ro.example.testing.repository.BookingRepository;
import ro.example.testing.repository.CustomerRepository;
import ro.example.testing.repository.MovieRepository;
import ro.example.testing.repository.ScreeningRepository;

import java.util.List;

@Service
public class BookingService {

    private static final int MAX_SEATS_PER_CUSTOMER = 6;

    private final BookingRepository bookingRepository;
    private final CustomerRepository customerRepository;
    private final ScreeningRepository screeningRepository;
    private final MovieRepository movieRepository;

    public BookingService(BookingRepository bookingRepository, CustomerRepository customerRepository,
                          ScreeningRepository screeningRepository, MovieRepository movieRepository) {
        this.bookingRepository = bookingRepository;
        this.customerRepository = customerRepository;
        this.screeningRepository = screeningRepository;
        this.movieRepository = movieRepository;
    }

    public Booking getById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rezervarea " + id + " nu exista"));
    }

    // ===== Exercitiul 2 =====

    public List<Booking> getByEmail(String email) {
        return bookingRepository.findByCustomerEmailOrderByCreatedAtDesc(email);
    }

    public double getRevenue(Long movieId) {
        movieRepository.findById(movieId)
                .orElseThrow(() -> new ResourceNotFoundException("Filmul " + movieId + " nu exista"));
        return bookingRepository.revenueForMovie(movieId, BookingStatus.CONFIRMED);
    }

    // ===== Exercitiul 3 - Rezervarea, intr-o tranzactie =====

    // O singura tranzactie: clientul nou, locurile si rezervarea se salveaza impreuna sau deloc.
    @Transactional
    public Booking book(BookingRequest request) {
        Customer customer = customerRepository.findByEmail(request.getEmail())
                .orElseGet(() -> customerRepository.save(new Customer(request.getName(), request.getEmail())));

        if (!screeningRepository.existsById(request.getScreeningId())) {
            throw new ResourceNotFoundException("Proiectia " + request.getScreeningId() + " nu exista");
        }
        if (screeningRepository.reserveSeats(request.getScreeningId(), request.getSeats()) == 0) {
            throw new NotEnoughSeatsException("Nu sunt " + request.getSeats() + " locuri libere la proiectia "
                    + request.getScreeningId());
        }

        // Intentionat DUPA rezervarea locurilor: un pas care esueaza la final trebuie sa anuleze tot.
        long alreadyBooked = bookingRepository.countSeats(request.getEmail(), request.getScreeningId(),
                BookingStatus.CONFIRMED);
        if (alreadyBooked + request.getSeats() > MAX_SEATS_PER_CUSTOMER) {
            throw new BookingRuleException("Un client poate rezerva cel mult " + MAX_SEATS_PER_CUSTOMER
                    + " locuri la o proiectie (are deja " + alreadyBooked + ")");
        }

        Screening screening = screeningRepository.findById(request.getScreeningId()).orElseThrow();
        return bookingRepository.save(new Booking(customer, screening, request.getSeats()));
    }

    // ===== Exercitiul 4 - Anularea si dirty checking =====

    // Dirty checking: booking este gestionat de Hibernate in tranzactie; la commit, modificarea
    // statusului se salveaza automat (UPDATE bookings SET status = ...), fara save().
    @Transactional
    public Booking cancel(Long bookingId) {
        Booking booking = getById(bookingId);
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new BookingRuleException("Rezervarea " + bookingId + " este deja anulata");
        }
        screeningRepository.releaseSeats(booking.getScreening().getId(), booking.getSeats());
        booking.setStatus(BookingStatus.CANCELLED);
        return booking;
    }
}
