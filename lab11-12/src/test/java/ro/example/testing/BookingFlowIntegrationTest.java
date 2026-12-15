package ro.example.testing;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.fail;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Exercitiul 3 - TEST DE INTEGRARE (webEnvironment = MOCK, implicit): cererea trece prin
// controller -> service -> repository -> baza H2 in memorie. DataLoader ruleaza si aici:
// 4 filme, 4 proiectii, rezervarea Anei de 2 locuri la proiectia 1 (38 de locuri libere).
// TODO 3.1: Adnotati clasa cu @SpringBootTest (porneste TOT contextul Spring: controllere, service-uri,
//   JPA, baza H2) si cu @AutoConfigureMockMvc (un bean MockMvc, ca sa trimitem cereri fara server real).
//   Injectati mockMvc cu @Autowired si rulati testul-exemplu.
// TODO 3.3: Rulati TOATA clasa. De ce pica initialSeatsAre38, pe care nu l-a modificat nimeni?
//   Adnotati clasa cu @Transactional (org.springframework.transaction.annotation) si rulati din nou.
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BookingFlowIntegrationTest {

    private MockMvc mockMvc;

    // Exemplu complet.
    @Test
    @Order(0)
    void getMoviesReturnsTheFourMovies() throws Exception {
        mockMvc.perform(get("/api/movies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(4)))
                .andExpect(jsonPath("$[0].title").value("Dune"));
    }

    // TODO 3.2: Ion (ion@fmi.ro) rezerva 3 locuri la proiectia 1:
    //   mockMvc.perform(post("/api/bookings").contentType(MediaType.APPLICATION_JSON).content(json))
    //   Verificati: status().isCreated() si jsonPath("$.customerEmail").value("ion@fmi.ro").
    //   Apoi, cu GET /api/screenings/1, verificati ca $.seatsLeft a scazut de la 38 la 35.
    @Test
    @Order(1)
    void bookingReducesSeats() throws Exception {
        String json = """
                { "name": "Ion Ionescu", "email": "ion@fmi.ro", "screeningId": 1, "seats": 3 }
                """;
        fail("TODO 3.2");
    }

    // Complet: proiectia 1 are 38 de locuri libere, exact cum a lasat-o DataLoader.
    @Test
    @Order(2)
    void initialSeatsAre38() throws Exception {
        mockMvc.perform(get("/api/screenings/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.seatsLeft").value(38));
    }
}
