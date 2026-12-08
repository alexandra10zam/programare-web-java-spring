package ro.example.lab9.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

// Un rand de jurnal: ce operatie s-a incercat si cand. Folosit la bonusul cu REQUIRES_NEW.
@Entity
@Table(name = "audit_entries")
public class AuditEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String message;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    protected AuditEntry() {
    }

    public AuditEntry(String message) {
        this.message = message;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
