package ro.example.lab11;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import ro.example.lab11.repository.CustomerRepository;
import ro.example.lab11.repository.ScreeningRepository;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

// Exercitiul 3: test de integrare cu server real si cereri HTTP adevarate (clientul HTTP din Java).
// TODO 3.1: Adnotati clasa cu @SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT).
//   Spring porneste un server Tomcat real, pe un port liber ales la intamplare.
class BookingHttpIntegrationTest {

    // Portul ales de Spring pentru acest test.
    @Value("${local.server.port}")
    private int port;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ScreeningRepository screeningRepository;

    private final HttpClient client = HttpClient.newHttpClient();

    // Trimite POST /api/bookings cu body-ul JSON dat si intoarce raspunsul.
    private HttpResponse<String> postBooking(String json) throws Exception {
        HttpRequest request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/api/bookings"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    // Complet: o rezervare reusita, printr-o cerere HTTP reala.
    @Test
    void successfulBookingReturns201() throws Exception {
        HttpResponse<String> response = postBooking("""
                { "name": "Elena Pop", "email": "elena@fmi.ro", "screeningId": 2, "seats": 2 }
                """);
        assertEquals(201, response.statusCode());
        assertTrue(response.headers().firstValue("Location").isPresent());
    }

    // TODO 3.2: Maria (maria@fmi.ro) cere 7 locuri la proiectia 1: peste limita de 6.
    //   1. Inainte de cerere, retineti customerRepository.count() si locurile proiectiei 1
    //      (screeningRepository.findById(1L).orElseThrow().getSeatsLeft()).
    //   2. Trimiteti cererea cu postBooking(...).
    //   3. Verificati cu assertEquals: status 409, acelasi numar de clienti, acelasi numar de locuri.
    // TODO 3.3: Comentati @Transactional de pe BookingService.book, rulati testul si cititi ce pica.
    //   Apoi puneti adnotarea la loc.
    @Test
    void rejectedBookingIsRolledBack() throws Exception {
        fail("TODO 3.2");
    }
}
