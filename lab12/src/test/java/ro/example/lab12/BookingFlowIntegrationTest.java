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
// @Transactional pe un test: fiecare metoda ruleaza intr-o tranzactie care se anuleaza (rollback)
// la final. Testele raman independente, oricare ar fi ordinea lor.
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BookingFlowIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @Order(1)
    void bookingReducesSeats() throws Exception {
        String json = """
                { "name": "Ion Ionescu", "email": "ion@fmi.ro", "screeningId": 1, "seats": 3 }
                """;
        mockMvc.perform(post("/api/bookings").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.customerEmail").value("ion@fmi.ro"));

        mockMvc.perform(get("/api/screenings/1"))
                .andExpect(jsonPath("$.seatsLeft").value(35));
    }

    // Complet: proiectia 1 are 38 de locuri libere, exact cum a lasat-o DataLoader.
    @Test
    @Order(2)
    void initialSeatsAre38() throws Exception {
        mockMvc.perform(get("/api/screenings/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.seatsLeft").value(38));
    }

    @Test
    @Order(3)
    void invalidBookingReturns400() throws Exception {
        String json = """
                { "name": "", "email": "ion@fmi.ro", "screeningId": 1, "seats": 0 }
                """;
        mockMvc.perform(post("/api/bookings").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value(containsString("seats")));
    }

    @Test
    @Order(4)
    void unknownScreeningReturns404() throws Exception {
        String json = """
                { "name": "Ion Ionescu", "email": "ion@fmi.ro", "screeningId": 99, "seats": 1 }
                """;
        mockMvc.perform(post("/api/bookings").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isNotFound());
    }
}
