package ro.example.testing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ro.example.testing.model.Booking;
import ro.example.testing.model.BookingStatus;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // ===== Exercitiul 2 - Query-uri pe relatii =====

    // Query derivat cu navigare prin relatie: JOIN cu customers, WHERE customers.email = ?
    List<Booking> findByCustomerEmailOrderByCreatedAtDesc(String email);

    @Query("select coalesce(sum(b.seats), 0) from Booking b "
            + "where b.customer.email = :email and b.screening.id = :screeningId and b.status = :status")
    long countSeats(@Param("email") String email, @Param("screeningId") Long screeningId,
                    @Param("status") BookingStatus status);

    // b.screening.movie.price: Hibernate genereaza JOIN-urile bookings -> screenings -> movies.
    @Query("select coalesce(sum(b.seats * b.screening.movie.price), 0.0) from Booking b "
            + "where b.screening.movie.id = :movieId and b.status = :status")
    Double revenueForMovie(@Param("movieId") Long movieId, @Param("status") BookingStatus status);
}
