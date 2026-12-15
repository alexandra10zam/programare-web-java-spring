package ro.example.testing.model;

import java.time.LocalDateTime;

// Ce trimitem clientului despre o rezervare (DTO): doar campurile utile, fara relatii intregi.
public record BookingView(Long id, String customerName, String customerEmail, String movieTitle,
                          String startTime, String room, int seats, double total,
                          BookingStatus status, LocalDateTime createdAt) {

    public static BookingView from(Booking booking) {
        Screening screening = booking.getScreening();
        return new BookingView(booking.getId(), booking.getCustomer().getName(), booking.getCustomer().getEmail(),
                screening.getMovie().getTitle(), screening.getStartTime(), screening.getRoom(),
                booking.getSeats(), booking.getSeats() * screening.getMovie().getPrice(),
                booking.getStatus(), booking.getCreatedAt());
    }
}
