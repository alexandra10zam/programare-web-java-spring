package ro.example.lab8.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.lab8.model.Actor;

// Repository pentru actori.
// Detalii despre Spring Data JPA in Laboratorul 9.
public interface ActorRepository extends JpaRepository<Actor, Long> {
}
