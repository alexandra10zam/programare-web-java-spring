package ro.example.testing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import ro.example.testing.model.Screening;

// Din Laboratorul 9 (complet).
public interface ScreeningRepository extends JpaRepository<Screening, Long> {

    // 0 randuri modificate = nu sunt destule locuri.
    @Modifying
    @Transactional
    @Query("update Screening s set s.seatsLeft = s.seatsLeft - :seats where s.id = :id and s.seatsLeft >= :seats")
    int reserveSeats(@Param("id") Long id, @Param("seats") int seats);

    @Modifying
    @Transactional
    @Query("update Screening s set s.seatsLeft = s.seatsLeft + :seats where s.id = :id")
    int releaseSeats(@Param("id") Long id, @Param("seats") int seats);
}
