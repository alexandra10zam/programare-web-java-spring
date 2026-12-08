package ro.example.lab10.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ro.example.lab10.model.Booking;
import ro.example.lab10.model.BookingStatus;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // ===== Exercitiul 2 - Query-uri pe relatii =====

    // TODO 2.1: Rezervarile unui client, dupa email, cele mai noi primele (query derivat).
    //   Spring Data poate naviga relatiile: "CustomerEmail" inseamna booking.customer.email.
    //   List<Booking> findByCustomerEmailOrderByCreatedAtDesc(String email);

    // TODO 2.2: Cate locuri are deja rezervate (CONFIRMED) un client la o proiectie (JPQL, cu suma):
    //   @Query("select coalesce(sum(b.seats), 0) from Booking b " +
    //          "where b.customer.email = :email and b.screening.id = :screeningId and b.status = :status")
    //   long countSeats(@Param("email") String email, @Param("screeningId") Long screeningId,
    //                   @Param("status") BookingStatus status);

    // TODO 2.3: Incasarile unui film: suma (locuri x pret) pentru rezervarile CONFIRMED (JPQL, cu JOIN implicit).
    //   Scrieti voi query-ul, pornind de la 2.2. Pretul filmului: b.screening.movie.price
    //   Double revenueForMovie(@Param("movieId") Long movieId, @Param("status") BookingStatus status);
}
