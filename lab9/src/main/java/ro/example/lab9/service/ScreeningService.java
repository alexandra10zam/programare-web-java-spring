package ro.example.lab9.service;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.example.lab9.exception.NotEnoughSeatsException;
import ro.example.lab9.exception.ResourceNotFoundException;
import ro.example.lab9.model.Screening;
import ro.example.lab9.repository.ScreeningRepository;

import java.util.List;

@Service
public class ScreeningService {

    private final ScreeningRepository screeningRepository;
    private final MovieService movieService;
    private final AuditService auditService;

    public ScreeningService(ScreeningRepository screeningRepository, MovieService movieService,
                            AuditService auditService) {
        this.screeningRepository = screeningRepository;
        this.movieService = movieService;
        this.auditService = auditService;
    }

    public List<Screening> getAll() {
        return screeningRepository.findAll(Sort.by("id"));
    }

    public Screening getById(Long id) {
        return screeningRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proiectia " + id + " nu exista"));
    }

    public List<Screening> getByMovie(Long movieId) {
        movieService.getById(movieId);
        return screeningRepository.findByMovieIdOrderByStartTime(movieId);
    }

    // ===== Exercitiul 3 =====
    // reserveSeats intoarce numarul de randuri modificate: 0 = nu sunt destule locuri.
    public Screening reserve(Long id, int seats) {
        if (!screeningRepository.existsById(id)) {
            throw new ResourceNotFoundException("Proiectia " + id + " nu exista");
        }
        if (screeningRepository.reserveSeats(id, seats) == 0) {
            throw new NotEnoughSeatsException("Nu sunt " + seats + " locuri libere la proiectia " + id);
        }
        return getById(id);
    }

    // ===== Exercitiul 4 - Tranzactii si rollback =====
    // Clientul isi muta locurile de la o proiectie la alta: le elibereaza pe cele vechi si le rezerva pe cele noi.
    // Cele doua UPDATE-uri trebuie sa reuseasca impreuna sau deloc (Atomicity).
    // TODO 4.1: Rulati intai cererea de mutare spre proiectia 3 (fara locuri) si verificati proiectia 1.
    //   Apoi adaugati @Transactional pe metoda, reporniti si repetati.
    public void moveSeats(Long fromId, Long toId, int seats) {
        auditService.log("Mutare " + seats + " locuri: proiectia " + fromId + " -> proiectia " + toId);
        if (!screeningRepository.existsById(fromId) || !screeningRepository.existsById(toId)) {
            throw new ResourceNotFoundException("Una dintre proiectii nu exista");
        }
        // Pasul 1: clientul elibereaza locurile de la proiectia veche.
        screeningRepository.releaseSeats(fromId, seats);
        // Pasul 2: rezervam locurile la proiectia noua. Daca nu sunt destule, aruncam exceptia.
        if (screeningRepository.reserveSeats(toId, seats) == 0) {
            throw new NotEnoughSeatsException("Nu sunt " + seats + " locuri libere la proiectia " + toId);
        }
    }
}
