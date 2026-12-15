package ro.example.testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ro.example.testing.exception.BookingRuleException;
import ro.example.testing.exception.NotEnoughSeatsException;
import ro.example.testing.model.*;
import ro.example.testing.repository.BookingRepository;
import ro.example.testing.repository.CustomerRepository;
import ro.example.testing.repository.MovieRepository;
import ro.example.testing.repository.ScreeningRepository;
import ro.example.testing.service.BookingService;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

// Exercitiul 2 - TEST UNITAR cu Mockito: testam DOAR logica din BookingService.
// Repository-urile sunt inlocuite cu mock-uri: fara Spring, fara baza de date.
@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    // Mock-uri: obiecte false. Ce intorc, hotaram noi in fiecare test.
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
        // ...si interactiunile cu dependentele
        verify(bookingRepository).save(any(Booking.class));
        verify(customerRepository, never()).save(any());
    }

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
    @DisplayName("Bonus: peste limita de 6 locuri -> BookingRuleException")
    void bookThrowsWhenLimitExceeded() {
        when(customerRepository.findByEmail("ana@fmi.ro")).thenReturn(Optional.of(ana));
        when(screeningRepository.existsById(1L)).thenReturn(true);
        when(screeningRepository.reserveSeats(1L, 3)).thenReturn(1);
        when(bookingRepository.countSeats("ana@fmi.ro", 1L, BookingStatus.CONFIRMED)).thenReturn(5L);

        BookingRuleException exception = assertThrows(BookingRuleException.class, () -> bookingService.book(request));

        assertTrue(exception.getMessage().contains("cel mult 6"));
        verify(bookingRepository, never()).save(any());
    }
}
