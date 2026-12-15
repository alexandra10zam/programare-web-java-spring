package ro.example.testing.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.example.testing.model.BookingRequest;
import ro.example.testing.model.BookingView;
import ro.example.testing.service.BookingService;

import java.net.URI;
import java.util.List;

// Complet. Raspunsurile sunt BookingView (DTO), nu entitatea Booking.
@RestController
@RequestMapping("/api/bookings")
public class BookingRestController {

    private final BookingService bookingService;

    public BookingRestController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // GET /api/bookings?email=ana@fmi.ro
    @GetMapping
    public List<BookingView> getBookings(@RequestParam String email) {
        return bookingService.getByEmail(email).stream().map(BookingView::from).toList();
    }

    @GetMapping("/{id}")
    public BookingView getBooking(@PathVariable Long id) {
        return BookingView.from(bookingService.getById(id));
    }

    @PostMapping
    public ResponseEntity<BookingView> book(@Valid @RequestBody BookingRequest request) {
        BookingView booking = BookingView.from(bookingService.book(request));
        return ResponseEntity.created(URI.create("/api/bookings/" + booking.id())).body(booking);
    }

    @PostMapping("/{id}/cancel")
    public BookingView cancel(@PathVariable Long id) {
        return BookingView.from(bookingService.cancel(id));
    }
}
