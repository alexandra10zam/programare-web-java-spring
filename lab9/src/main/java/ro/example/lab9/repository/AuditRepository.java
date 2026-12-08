package ro.example.lab9.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.lab9.model.AuditEntry;

public interface AuditRepository extends JpaRepository<AuditEntry, Long> {
}
