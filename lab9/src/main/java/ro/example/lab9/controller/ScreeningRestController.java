package ro.example.lab9.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.example.lab9.model.AuditEntry;
import ro.example.lab9.model.MoveSeatsRequest;
import ro.example.lab9.model.Screening;
import ro.example.lab9.service.AuditService;
import ro.example.lab9.service.ScreeningService;

import java.util.List;

// Complet.
@RestController
@RequestMapping("/api")
public class ScreeningRestController {

    private final ScreeningService screeningService;
    private final AuditService auditService;

    public ScreeningRestController(ScreeningService screeningService, AuditService auditService) {
        this.screeningService = screeningService;
        this.auditService = auditService;
    }

    @GetMapping("/screenings")
    public List<Screening> getScreenings() {
        return screeningService.getAll();
    }

    @GetMapping("/screenings/{id}")
    public Screening getScreening(@PathVariable Long id) {
        return screeningService.getById(id);
    }

    @GetMapping("/movies/{movieId}/screenings")
    public List<Screening> getScreeningsOfMovie(@PathVariable Long movieId) {
        return screeningService.getByMovie(movieId);
    }

    // POST /api/screenings/1/reserve?seats=2
    @PostMapping("/screenings/{id}/reserve")
    public Screening reserve(@PathVariable Long id, @RequestParam int seats) {
        return screeningService.reserve(id, seats);
    }

    // POST /api/screenings/move, body: { "fromScreeningId": 1, "toScreeningId": 3, "seats": 5 }
    @PostMapping("/screenings/move")
    public ResponseEntity<Void> moveSeats(@Valid @RequestBody MoveSeatsRequest request) {
        screeningService.moveSeats(request.getFromScreeningId(), request.getToScreeningId(), request.getSeats());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/audit")
    public List<AuditEntry> getAudit() {
        return auditService.getAll();
    }
}
