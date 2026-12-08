package ro.example.lab8.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

// Entitate deja mapata. O proiectie apartine unui film.
@Entity
@Table(name = "screenings")
public class Screening {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "start_time", nullable = false, length = 5)
    private String startTime;

    @Column(nullable = false, length = 20)
    private String room;

    @Column(name = "seats_left", nullable = false)
    private int seatsLeft;

    // TODO 2.1: Relatie Many-to-One: mai multe proiectii apartin aceluiasi film.
    //   Inlocuiti @Transient cu:
    //   @ManyToOne
    //   @JoinColumn(name = "movie_id", nullable = false)
    //   Reporniti si uitati-va in consola la CREATE TABLE screenings: ce coloana noua apare?
    @Transient
    @JsonIgnoreProperties({"details", "actors"})
    private Movie movie;

    protected Screening() {
    }

    public Screening(String startTime, String room, int seatsLeft, Movie movie) {
        this.startTime = startTime;
        this.room = room;
        this.seatsLeft = seatsLeft;
        this.movie = movie;
    }

    public Long getId() {
        return id;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getRoom() {
        return room;
    }

    public int getSeatsLeft() {
        return seatsLeft;
    }

    public Movie getMovie() {
        return movie;
    }
}
