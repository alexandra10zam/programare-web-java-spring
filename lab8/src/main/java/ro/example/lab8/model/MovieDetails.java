package ro.example.lab8.model;

import jakarta.persistence.*;

// Entitate deja mapata. Detaliile unui film (relatie One-to-One cu Movie).
@Entity
@Table(name = "movie_details")
public class MovieDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 60)
    private String director;

    @Column(name = "duration_minutes")
    private int durationMinutes;

    @Column(length = 500)
    private String description;

    protected MovieDetails() {
    }

    public MovieDetails(String director, int durationMinutes, String description) {
        this.director = director;
        this.durationMinutes = durationMinutes;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public String getDirector() {
        return director;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getDescription() {
        return description;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
