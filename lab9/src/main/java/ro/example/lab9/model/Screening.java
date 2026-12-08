package ro.example.lab9.model;

import jakarta.persistence.*;

// Entitatea din Laboratorul 8 (complet).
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

    @ManyToOne
    @JoinColumn(name = "movie_id", nullable = false)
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
