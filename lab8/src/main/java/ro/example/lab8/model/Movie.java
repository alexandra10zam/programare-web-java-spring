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

// TODO 1.1: Transformati clasa in entitate JPA, mapata pe tabela "movies":
//   @Entity si @Table(name = "movies")
public class Movie {

    // TODO 1.2: Marcati cheia primara si lasati PostgreSQL sa genereze valoarea:
    //   @Id si @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO 1.3: Mapati campul pe coloana "title", obligatorie, de cel mult 40 de caractere:
    //   @Column(name = "title", nullable = false, length = 40)
    @NotBlank(message = "Titlul este obligatoriu")
    @Size(max = 40, message = "Titlul poate avea cel mult 40 de caractere")
    private String title;

    // TODO 1.4: Rulati intai fara aceasta adnotare si uitati-va in pgAdmin la coloana genre.
    //   Apoi salvati enum-ul ca text: @Enumerated(EnumType.STRING)
    @NotNull(message = "Genul este obligatoriu")
    private Genre genre;

    @Positive(message = "Pretul trebuie sa fie pozitiv")
    private double price;

    // TODO 3.1: Relatie One-to-One: fiecare film are detaliile lui. Inlocuiti @Transient cu:
    //   @OneToOne
    //   @JoinColumn(name = "details_id")
    //   Reporniti si cititi eroarea din consola. Apoi adaugati cascade = CascadeType.ALL in @OneToOne.
    @Transient
    private MovieDetails details;

    // TODO 2.2: Partea inversa a relatiei din Screening (bidirectionala). Inlocuiti @Transient cu:
    //   @OneToMany(mappedBy = "movie")
    //   mappedBy = numele campului din Screening care detine relatia (si cheia straina).
    // @JsonIgnore: nu punem proiectiile in JSON-ul filmului (altfel: film -> proiectii -> film -> ...).
    @Transient
    @JsonIgnore
    private List<Screening> screenings = new ArrayList<>();

    // TODO 4.1: Relatie Many-to-Many cu actorii, printr-o tabela de legatura. Inlocuiti @Transient cu:
    //   @ManyToMany
    //   @JoinTable(name = "movie_actors",
    //           joinColumns = @JoinColumn(name = "movie_id"),
    //           inverseJoinColumns = @JoinColumn(name = "actor_id"))
    @Transient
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
