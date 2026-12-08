package ro.example.lab9.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import ro.example.lab9.model.Screening;

import java.util.List;

public interface ScreeningRepository extends JpaRepository<Screening, Long> {

    // Exemplu (complet): query derivat pe o proprietate imbricata: movie.id -> "MovieId".
    List<Screening> findByMovieIdOrderByStartTime(Long movieId);

    // ===== Exercitiul 3 - @Modifying si @Transactional =====

    // TODO 3.1: Un query de tip UPDATE are nevoie de @Modifying. Fara ea, Spring Data il executa ca pe un SELECT.
    //   Adaugati @Modifying pe ambele metode de mai jos. Reporniti si testati din nou.
    // TODO 3.2: Un UPDATE are nevoie de o tranzactie. Adaugati si @Transactional pe ambele metode.
    @Query("update Screening s set s.seatsLeft = s.seatsLeft - :seats where s.id = :id and s.seatsLeft >= :seats")
    int reserveSeats(@Param("id") Long id, @Param("seats") int seats);

    @Query("update Screening s set s.seatsLeft = s.seatsLeft + :seats where s.id = :id")
    int releaseSeats(@Param("id") Long id, @Param("seats") int seats);
}
