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
// RANDOM_PORT: server Tomcat real, pe un port liber. Cererile sunt HTTP adevarate, pe alt fir de executie,
// deci @Transactional pe test NU le-ar mai anula. Aici putem verifica rollback-ul facut de BookingService.
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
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

    @Test
    void successfulBookingReturns201() throws Exception {
        HttpResponse<String> response = postBooking("""
                { "name": "Elena Pop", "email": "elena@fmi.ro", "screeningId": 2, "seats": 2 }
                """);
        assertEquals(201, response.statusCode());
        assertTrue(response.headers().firstValue("Location").isPresent());
    }

    // Fara @Transactional pe BookingService.book, testul pica: clientul si locurile raman modificate.
    @Test
    void rejectedBookingIsRolledBack() throws Exception {
        long customersBefore = customerRepository.count();
        int seatsBefore = screeningRepository.findById(1L).orElseThrow().getSeatsLeft();

        HttpResponse<String> response = postBooking("""
                { "name": "Maria Georgescu", "email": "maria@fmi.ro", "screeningId": 1, "seats": 7 }
                """);

        assertEquals(409, response.statusCode());
        assertEquals(customersBefore, customerRepository.count());
        assertEquals(seatsBefore, screeningRepository.findById(1L).orElseThrow().getSeatsLeft());
    }
}
