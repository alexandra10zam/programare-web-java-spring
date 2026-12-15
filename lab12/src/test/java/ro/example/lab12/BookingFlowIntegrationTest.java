package ro.example.lab12;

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

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.fail;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Exercitiul 2: un flux complet prin toate straturile (POST, apoi GET) si independenta testelor.
// @Order fixeaza ordinea metodelor, ca sa vedem ce se intampla cand un test modifica datele.
// TODO 2.2: Rulati toata clasa. De ce pica initialSeatsAre38 (care nu a fost modificat)?
//   Adnotati clasa cu @Transactional (org.springframework.transaction.annotation) si rulati din nou.
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BookingFlowIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    // TODO 2.1: Ion (ion@fmi.ro) rezerva 3 locuri la proiectia 1 cu POST /api/bookings:
    //   mockMvc.perform(post("/api/bookings").contentType(MediaType.APPLICATION_JSON).content(json))
    //   Verificati: 201, header-ul Location si $.customerEmail.
    //   Apoi, cu GET /api/screenings/1, verificati ca $.seatsLeft a scazut de la 38 la 35.
    @Test
    @Order(1)
    void bookingReducesSeats() throws Exception {
        String json = """
                { "name": "Ion Ionescu", "email": "ion@fmi.ro", "screeningId": 1, "seats": 3 }
                """;
        fail("TODO 2.1");
    }

    // Complet: proiectia 1 are 38 de locuri libere, exact cum a lasat-o DataLoader.
    @Test
    @Order(2)
    void initialSeatsAre38() throws Exception {
        mockMvc.perform(get("/api/screenings/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.seatsLeft").value(38));
    }

    // TODO 2.3: Un body invalid (nume gol, 0 locuri) -> 400, iar $.message contine "seats".
    //   Folositi jsonPath("$.message").value(containsString("seats")).
    @Test
    @Order(3)
    void invalidBookingReturns400() throws Exception {
        String json = """
                { "name": "", "email": "ion@fmi.ro", "screeningId": 1, "seats": 0 }
                """;
        fail("TODO 2.3");
    }

    // TODO 2.4: O proiectie care nu exista (screeningId 99) -> 404.
    @Test
    @Order(4)
    void unknownScreeningReturns404() throws Exception {
        fail("TODO 2.4");
    }
}
