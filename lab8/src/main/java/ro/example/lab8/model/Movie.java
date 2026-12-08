package ro.example.lab8.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false, length = 40)
    @NotBlank(message = "Titlul este obligatoriu")
    @Size(max = 40, message = "Titlul poate avea cel mult 40 de caractere")
    private String title;

    // STRING: in baza se salveaza "SCI_FI", nu pozitia din enum (0, 1, 2...).
    @Enumerated(EnumType.STRING)
    @NotNull(message = "Genul este obligatoriu")
    private Genre genre;

    @Positive(message = "Pretul trebuie sa fie pozitiv")
    private double price;

    // One-to-One unidirectional: tabela movies are coloana details_id (cheie straina spre movie_details).
    // cascade = ALL: cand salvam/stergem filmul, se salveaza/sterg automat si detaliile.
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "details_id")
    private MovieDetails details;

    // Partea inversa a relatiei Many-to-One din Screening. Cheia straina (movie_id) e in screenings.
    @OneToMany(mappedBy = "movie")
    @JsonIgnore
    private List<Screening> screenings = new ArrayList<>();

    // Many-to-Many: tabela de legatura movie_actors (movie_id, actor_id).
    @ManyToMany
    @JoinTable(name = "movie_actors",
            joinColumns = @JoinColumn(name = "movie_id"),
            inverseJoinColumns = @JoinColumn(name = "actor_id"))
    private Set<Actor> actors = new HashSet<>();

    // JPA are nevoie de un constructor fara parametri.
    protected Movie() {
    }

    public Movie(String title, Genre genre, double price) {
        this.title = title;
        this.genre = genre;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public MovieDetails getDetails() {
        return details;
    }

    public void setDetails(MovieDetails details) {
        this.details = details;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public Set<Actor> getActors() {
        return actors;
    }
}
