package ro.example.lab11;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ro.example.lab11.exception.BookingRuleException;
import ro.example.lab11.exception.NotEnoughSeatsException;
import ro.example.lab11.exception.ResourceNotFoundException;
import ro.example.lab11.model.*;
import ro.example.lab11.repository.BookingRepository;
import ro.example.lab11.repository.CustomerRepository;
import ro.example.lab11.repository.MovieRepository;
import ro.example.lab11.repository.ScreeningRepository;
import ro.example.lab11.service.BookingService;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

// Teste unitare pentru BookingService: repository-urile sunt inlocuite cu mock-uri Mockito.
// Nu pornim Spring si nu avem baza de date: testam DOAR logica din service.
class BookingServiceTest {

    // TODO 3.1: Adnotati clasa cu @ExtendWith(MockitoExtension.class), apoi:
    //   - fiecare repository de mai jos cu @Mock (obiect fals, fara baza de date);
    //   - bookingService cu @InjectMocks (obiect real, construit cu mock-urile de mai sus).
    private BookingRepository bookingRepository;

    private CustomerRepository customerRepository;

    private ScreeningRepository screeningRepository;

    private MovieRepository movieRepository;

    private BookingService bookingService;

    // Date de test, refolosite in mai multe teste (fixture).
    private Customer ana;
    private Screening screening;
    private BookingRequest request;

    @BeforeEach
    void setUp() {
        Movie dune = new Movie("Dune", Genre.SCI_FI, 35);
        screening = new Screening("18:00", "Sala 1", 35, dune);
        ana = new Customer("Ana Popescu", "ana@fmi.ro");

        request = new BookingRequest();
        request.setName("Ana Popescu");
        request.setEmail("ana@fmi.ro");
        request.setScreeningId(1L);
        request.setSeats(3);
    }

    // ===== Exercitiul 3 - Stubbing si verificarea interactiunilor =====

    // Exemplu complet: rezervare reusita pentru un client existent.
    @Test
    @DisplayName("Rezervare reusita pentru un client existent")
    void bookSavesBookingForExistingCustomer() {
        // Arrange: ce intorc dependentele
        when(customerRepository.findByEmail("ana@fmi.ro")).thenReturn(Optional.of(ana));
        when(screeningRepository.existsById(1L)).thenReturn(true);
        when(screeningRepository.reserveSeats(1L, 3)).thenReturn(1);
        when(bookingRepository.countSeats("ana@fmi.ro", 1L, BookingStatus.CONFIRMED)).thenReturn(0L);
        when(screeningRepository.findById(1L)).thenReturn(Optional.of(screening));
        when(bookingRepository.save(any(Booking.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Booking booking = bookingService.book(request);

        // Assert: rezultatul...
        assertEquals(3, booking.getSeats());
        assertSame(ana, booking.getCustomer());
        assertEquals(BookingStatus.CONFIRMED, booking.getStatus());
        // ...si interactiunile cu dependentele
        verify(bookingRepository).save(any(Booking.class));
        verify(customerRepository, never()).save(any());
    }

    // TODO 3.2: Clientul NU exista: findByEmail intoarce Optional.empty().
    //   Pe langa stub-urile din exemplul de mai sus, programati si customerRepository.save(...) sa intoarca ana.
    //   Verificati ca service-ul a salvat clientul nou: verify(customerRepository).save(any(Customer.class));
    @Test
    @DisplayName("Un client nou este salvat")
    void bookCreatesNewCustomer() {
        fail("TODO 3.2");
    }

    // ===== Exercitiul 4 - Cazurile de eroare =====

    // TODO 4.1: reserveSeats intoarce 0 (nu sunt locuri).
    //   Verificati ca book arunca NotEnoughSeatsException (assertThrows)
    //   si ca nu s-a salvat nicio rezervare: verify(bookingRepository, never()).save(any());
    @Test
    @DisplayName("Fara locuri libere -> NotEnoughSeatsException, nicio rezervare salvata")
    void bookThrowsWhenNoSeatsLeft() {
        fail("TODO 4.1");
    }

    // TODO 4.2: existsById intoarce false -> ResourceNotFoundException,
    //   iar reserveSeats nu este apelat deloc: verify(screeningRepository, never()).reserveSeats(anyLong(), anyInt());
    @Test
    @DisplayName("Proiectie inexistenta -> ResourceNotFoundException, locurile nu se ating")
    void bookThrowsWhenScreeningDoesNotExist() {
        fail("TODO 4.2");
    }

    // TODO 4.3: Ana are deja 5 locuri (countSeats intoarce 5L) si mai cere 3 -> BookingRuleException.
    //   Verificati si ca mesajul exceptiei contine "cel mult 6".
    @Test
    @DisplayName("Peste limita de 6 locuri -> BookingRuleException")
    void bookThrowsWhenLimitExceeded() {
        fail("TODO 4.3");
    }

    // TODO 4.4: O rezervare deja anulata (new Booking(ana, screening, 2) cu setStatus(CANCELLED)),
    //   intoarsa de bookingRepository.findById(7L). cancel(7L) arunca BookingRuleException,
    //   iar releaseSeats nu este apelat.
    @Test
    @DisplayName("Anularea unei rezervari deja anulate -> BookingRuleException, locurile nu se elibereaza")
    void cancelThrowsWhenAlreadyCancelled() {
        fail("TODO 4.4");
    }

    // TODO 4.5 (Bonus): Cu un ArgumentCaptor<Booking>, prindeti rezervarea trimisa la save()
    //   si verificati clientul, proiectia si numarul de locuri:
    //   ArgumentCaptor<Booking> captor = ArgumentCaptor.forClass(Booking.class);
    //   verify(bookingRepository).save(captor.capture());
    //   Booking saved = captor.getValue();
    @Test
    @DisplayName("Bonus: rezervarea salvata are clientul, proiectia si locurile cerute")
    void bookSavesTheRightBooking() {
        fail("TODO 4.5");
    }
}
