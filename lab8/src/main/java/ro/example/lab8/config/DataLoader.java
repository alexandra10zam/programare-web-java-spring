package ro.example.lab8.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ro.example.lab8.model.*;
import ro.example.lab8.repository.ActorRepository;
import ro.example.lab8.repository.MovieRepository;
import ro.example.lab8.repository.ScreeningRepository;

import java.util.List;

// Complet: adauga datele initiale la fiecare pornire (tabelele sunt recreate de Hibernate: ddl-auto=create).
@Component
public class DataLoader implements CommandLineRunner {

    private final MovieRepository movieRepository;
    private final ScreeningRepository screeningRepository;
    private final ActorRepository actorRepository;

    public DataLoader(MovieRepository movieRepository, ScreeningRepository screeningRepository,
                      ActorRepository actorRepository) {
        this.movieRepository = movieRepository;
        this.screeningRepository = screeningRepository;
        this.actorRepository = actorRepository;
    }

    @Override
    public void run(String... args) {
        Actor timothee = actorRepository.save(new Actor("Timothee Chalamet"));
        Actor zendaya = actorRepository.save(new Actor("Zendaya"));
        Actor cillian = actorRepository.save(new Actor("Cillian Murphy"));
        Actor margot = actorRepository.save(new Actor("Margot Robbie"));
        Actor matthew = actorRepository.save(new Actor("Matthew McConaughey"));

        Movie dune = new Movie("Dune", Genre.SCI_FI, 35);
        dune.setDetails(new MovieDetails("Denis Villeneuve", 155, "Paul Atreides ajunge pe Arrakis."));
        dune.getActors().addAll(List.of(timothee, zendaya));

        Movie oppenheimer = new Movie("Oppenheimer", Genre.DRAMA, 32);
        oppenheimer.setDetails(new MovieDetails("Christopher Nolan", 180, "Povestea bombei atomice."));
        oppenheimer.getActors().add(cillian);

        Movie barbie = new Movie("Barbie", Genre.COMEDY, 30);
        barbie.setDetails(new MovieDetails("Greta Gerwig", 114, "Barbie pleaca in lumea reala."));
        barbie.getActors().add(margot);

        Movie interstellar = new Movie("Interstellar", Genre.SCI_FI, 28);
        interstellar.setDetails(new MovieDetails("Christopher Nolan", 169, "O calatorie dincolo de galaxie."));
        interstellar.getActors().add(matthew);

        Movie insideOut = new Movie("Inside Out 2", Genre.ANIMATION, 25);
        Movie batman = new Movie("The Batman", Genre.ACTION, 33);

        // Fiecare save() genereaza un INSERT (vedeti SQL-ul in consola).
        movieRepository.saveAll(List.of(dune, oppenheimer, barbie, interstellar, insideOut, batman));

        screeningRepository.saveAll(List.of(
                new Screening("18:00", "Sala 1", 40, dune),
                new Screening("21:00", "Sala 2", 12, dune),
                new Screening("19:30", "Sala 1", 0, oppenheimer),
                new Screening("17:00", "Sala 3", 25, interstellar),
                new Screening("16:00", "Sala 2", 30, insideOut)));

        System.out.println(">>> DataLoader: " + movieRepository.count() + " filme, "
                + screeningRepository.count() + " proiectii, " + actorRepository.count() + " actori");
    }
}
