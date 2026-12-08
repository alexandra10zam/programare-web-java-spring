package ro.example.lab8.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "actors")
public class Actor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 60)
    private String name;

    // TODO 4.2 (Bonus): Relatia Many-to-Many devine bidirectionala. Inlocuiti @Transient cu:
    //   @ManyToMany(mappedBy = "actors")
    @Transient
    @JsonIgnore
    private Set<Movie> movies = new HashSet<>();

    protected Actor() {
    }

    public Actor(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Set<Movie> getMovies() {
        return movies;
    }
}
