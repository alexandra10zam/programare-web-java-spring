package ro.example.lab10.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.example.lab10.exception.BookingRuleException;
import ro.example.lab10.exception.NotEnoughSeatsException;
import ro.example.lab10.exception.ResourceNotFoundException;
import ro.example.lab10.model.*;
import ro.example.lab10.repository.BookingRepository;
import ro.example.lab10.repository.CustomerRepository;
import ro.example.lab10.repository.MovieRepository;
import ro.example.lab10.repository.ScreeningRepository;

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

    // TODO 2.1: return bookingRepository.findByCustomerEmailOrderByCreatedAtDesc(email);
    public List<Booking> getByEmail(String email) {
        throw new UnsupportedOperationException("TODO 2.1");
    }

    // TODO 2.3: verificati ca filmul exista (404), apoi:
    //   return bookingRepository.revenueForMovie(movieId, BookingStatus.CONFIRMED);
    public double getRevenue(Long movieId) {
        throw new UnsupportedOperationException("TODO 2.3");
    }

    // ===== Exercitiul 3 - Rezervarea, intr-o tranzactie =====

    // TODO 3.1: Implementati rezervarea, in ordinea de mai jos:
    //   1. Clientul: customerRepository.findByEmail(...), sau unul nou, salvat, daca nu exista:
    //        .orElseGet(() -> customerRepository.save(new Customer(request.getName(), request.getEmail())))
    //   2. Proiectia nu exista (screeningRepository.existsById) -> ResourceNotFoundException
    //   3. screeningRepository.reserveSeats(...) intoarce 0 -> NotEnoughSeatsException
    //   4. Limita: bookingRepository.countSeats(email, screeningId, BookingStatus.CONFIRMED) + seats
    //      mai mare decat MAX_SEATS_PER_CUSTOMER -> BookingRuleException
    //      (intentionat DUPA rezervarea locurilor: un pas care esueaza la final)
    //   5. Screening screening = screeningRepository.findById(...).orElseThrow();
    //      return bookingRepository.save(new Booking(customer, screening, request.getSeats()));
    // TODO 3.2: Rulati cererea cu 7 locuri, apoi verificati clientii si proiectia 1.
    //   Adaugati @Transactional pe metoda, reporniti si repetati.
    public Booking book(BookingRequest request) {
        throw new UnsupportedOperationException("TODO 3.1");
    }

    // ===== Exercitiul 4 - Anularea si dirty checking =====

    // TODO 4.1: Anularea: dupa releaseSeats, schimbati statusul rezervarii:
    //   booking.setStatus(BookingStatus.CANCELLED);
    //   NU apelati bookingRepository.save(...). Testati, apoi verificati rezervarile clientului.
    // TODO 4.2: Adaugati @Transactional pe metoda, reporniti si repetati.
    public Booking cancel(Long bookingId) {
        Booking booking = getById(bookingId);
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new BookingRuleException("Rezervarea " + bookingId + " este deja anulata");
        }
        screeningRepository.releaseSeats(booking.getScreening().getId(), booking.getSeats());
        return booking;
    }
}
