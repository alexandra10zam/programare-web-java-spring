package ro.example.lab8.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.lab8.model.Screening;

// Repository pentru proiectii.
// Detalii despre Spring Data JPA in Laboratorul 9.
public interface ScreeningRepository extends JpaRepository<Screening, Long> {
}
