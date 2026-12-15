package ro.example.lab11;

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

// Exercitiul 1: test de integrare pornind din controller (webEnvironment = MOCK, implicit).
// Cererea trece prin controller -> service -> repository -> H2, fara server HTTP real.
@SpringBootTest
@AutoConfigureMockMvc
class MovieApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getMoviesReturnsTheFourMoviesFromDataLoader() throws Exception {
        mockMvc.perform(get("/api/movies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(4)))
                .andExpect(jsonPath("$[0].title").value("Dune"));
    }

    @Test
    void getBookingsOfAnaReturnsHerBooking() throws Exception {
        mockMvc.perform(get("/api/bookings").param("email", "ana@fmi.ro"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].movieTitle").value("Dune"))
                .andExpect(jsonPath("$[0].seats").value(2))
                .andExpect(jsonPath("$[0].total").value(70.0));
    }

    @Test
    void unknownBookingReturns404() throws Exception {
        mockMvc.perform(get("/api/bookings/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Rezervarea 99 nu exista"));
    }
}
