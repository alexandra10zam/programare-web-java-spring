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

    // @Modifying: query-ul modifica date (UPDATE/DELETE); intoarce numarul de randuri modificate.
    // @Transactional: fiecare apel ruleaza intr-o tranzactie (sau intra in tranzactia celui care l-a apelat).
    // Conditia "seatsLeft >= :seats" face ca UPDATE-ul sa modifice 0 randuri daca nu sunt destule locuri.
    @Modifying
    @Transactional
    @Query("update Screening s set s.seatsLeft = s.seatsLeft - :seats where s.id = :id and s.seatsLeft >= :seats")
    int reserveSeats(@Param("id") Long id, @Param("seats") int seats);

    @Modifying
    @Transactional
    @Query("update Screening s set s.seatsLeft = s.seatsLeft + :seats where s.id = :id")
    int releaseSeats(@Param("id") Long id, @Param("seats") int seats);
}
