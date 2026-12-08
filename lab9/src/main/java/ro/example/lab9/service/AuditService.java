package ro.example.lab9.service;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ro.example.lab9.model.AuditEntry;
import ro.example.lab9.repository.AuditRepository;

import java.util.List;

// Jurnalul operatiilor. Clasa separata: @Transactional functioneaza doar cand metoda e apelata din ALT bean (proxy).
@Service
public class AuditService {

    private final AuditRepository auditRepository;

    public AuditService(AuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    // REQUIRES_NEW: o tranzactie separata, care face commit imediat. Rollback-ul mutarii nu o mai anuleaza.
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void log(String message) {
        auditRepository.save(new AuditEntry(message));
    }

    public List<AuditEntry> getAll() {
        return auditRepository.findAll(Sort.by("id"));
    }
}
