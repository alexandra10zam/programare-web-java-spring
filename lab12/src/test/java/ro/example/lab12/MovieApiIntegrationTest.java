package ro.example.lab12;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.fail;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// TODO 1.1: Adnotati clasa cu @SpringBootTest (porneste tot contextul Spring)
//   si cu @AutoConfigureMockMvc (creeaza un bean MockMvc, cu care trimitem cereri fara server real).
class MovieApiIntegrationTest {

    // TODO 1.2: Injectati MockMvc cu @Autowired.
    private MockMvc mockMvc;

    // Exemplu complet: GET /api/movies intoarce cele 4 filme adaugate de DataLoader.
    @Test
    void getMoviesReturnsTheFourMoviesFromDataLoader() throws Exception {
        mockMvc.perform(get("/api/movies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(4)))
                .andExpect(jsonPath("$[0].title").value("Dune"));
    }

    // TODO 1.3: Testati GET /api/bookings?email=ana@fmi.ro (folositi .param("email", "ana@fmi.ro")).
    //   Verificati: status 200, o singura rezervare, movieTitle "Dune", seats 2 si total 70.0.
    @Test
    void getBookingsOfAnaReturnsHerBooking() throws Exception {
        fail("TODO 1.3");
    }

    // TODO 1.4: Testati GET /api/bookings/99: status 404 si $.message = "Rezervarea 99 nu exista".
    @Test
    void unknownBookingReturns404() throws Exception {
        fail("TODO 1.4");
    }
}
