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
@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    // Mock-uri Mockito: obiecte false, fara baza de date. Ce intorc, hotaram noi in fiecare test.
    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private ScreeningRepository screeningRepository;

    @Mock
    private MovieRepository movieRepository;

    // Obiectul testat: un BookingService real, construit cu mock-urile de mai sus.
    @InjectMocks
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

    @Test
    @DisplayName("Un client nou este salvat")
    void bookCreatesNewCustomer() {
        when(customerRepository.findByEmail("ana@fmi.ro")).thenReturn(Optional.empty());
        when(customerRepository.save(any(Customer.class))).thenReturn(ana);
        when(screeningRepository.existsById(1L)).thenReturn(true);
        when(screeningRepository.reserveSeats(1L, 3)).thenReturn(1);
        when(bookingRepository.countSeats("ana@fmi.ro", 1L, BookingStatus.CONFIRMED)).thenReturn(0L);
        when(screeningRepository.findById(1L)).thenReturn(Optional.of(screening));
        when(bookingRepository.save(any(Booking.class))).thenAnswer(invocation -> invocation.getArgument(0));

        bookingService.book(request);

        verify(customerRepository).save(any(Customer.class));
    }

    // ===== Exercitiul 4 - Cazurile de eroare =====

    @Test
    @DisplayName("Fara locuri libere -> NotEnoughSeatsException, nicio rezervare salvata")
    void bookThrowsWhenNoSeatsLeft() {
        when(customerRepository.findByEmail("ana@fmi.ro")).thenReturn(Optional.of(ana));
        when(screeningRepository.existsById(1L)).thenReturn(true);
        when(screeningRepository.reserveSeats(1L, 3)).thenReturn(0);

        assertThrows(NotEnoughSeatsException.class, () -> bookingService.book(request));

        verify(bookingRepository, never()).save(any());
    }

    @Test
    @DisplayName("Proiectie inexistenta -> ResourceNotFoundException, locurile nu se ating")
    void bookThrowsWhenScreeningDoesNotExist() {
        when(customerRepository.findByEmail("ana@fmi.ro")).thenReturn(Optional.of(ana));
        when(screeningRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> bookingService.book(request));

        verify(screeningRepository, never()).reserveSeats(anyLong(), anyInt());
    }

    @Test
    @DisplayName("Peste limita de 6 locuri -> BookingRuleException")
    void bookThrowsWhenLimitExceeded() {
        when(customerRepository.findByEmail("ana@fmi.ro")).thenReturn(Optional.of(ana));
        when(screeningRepository.existsById(1L)).thenReturn(true);
        when(screeningRepository.reserveSeats(1L, 3)).thenReturn(1);
        when(bookingRepository.countSeats("ana@fmi.ro", 1L, BookingStatus.CONFIRMED)).thenReturn(5L);

        BookingRuleException exception = assertThrows(BookingRuleException.class, () -> bookingService.book(request));

        assertTrue(exception.getMessage().contains("cel mult 6"));
        verify(bookingRepository, never()).save(any());
    }

    @Test
    @DisplayName("Anularea unei rezervari deja anulate -> BookingRuleException, locurile nu se elibereaza")
    void cancelThrowsWhenAlreadyCancelled() {
        Booking booking = new Booking(ana, screening, 2);
        booking.setStatus(BookingStatus.CANCELLED);
        when(bookingRepository.findById(7L)).thenReturn(Optional.of(booking));

        assertThrows(BookingRuleException.class, () -> bookingService.cancel(7L));

        verify(screeningRepository, never()).releaseSeats(anyLong(), anyInt());
    }

    // Bonus: ArgumentCaptor prinde obiectul trimis la save(), ca sa-l putem verifica.
    @Test
    @DisplayName("Bonus: rezervarea salvata are clientul, proiectia si locurile cerute")
    void bookSavesTheRightBooking() {
        when(customerRepository.findByEmail("ana@fmi.ro")).thenReturn(Optional.of(ana));
        when(screeningRepository.existsById(1L)).thenReturn(true);
        when(screeningRepository.reserveSeats(1L, 3)).thenReturn(1);
        when(bookingRepository.countSeats("ana@fmi.ro", 1L, BookingStatus.CONFIRMED)).thenReturn(0L);
        when(screeningRepository.findById(1L)).thenReturn(Optional.of(screening));
        when(bookingRepository.save(any(Booking.class))).thenAnswer(invocation -> invocation.getArgument(0));

        bookingService.book(request);

        ArgumentCaptor<Booking> captor = ArgumentCaptor.forClass(Booking.class);
        verify(bookingRepository).save(captor.capture());
        Booking saved = captor.getValue();
        assertSame(ana, saved.getCustomer());
        assertSame(screening, saved.getScreening());
        assertEquals(3, saved.getSeats());
    }
}
