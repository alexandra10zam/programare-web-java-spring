package ro.example.testing;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import ro.example.testing.repository.CustomerRepository;
import ro.example.testing.repository.ScreeningRepository;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

// Exercitiul 4 - TEST DE INTEGRARE cu server real.
// RANDOM_PORT: server real, cereri HTTP adevarate, pe alt fir de executie. Aici vedem rollback-ul REAL
// facut de @Transactional din BookingService (un @Transactional pe test l-ar ascunde).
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
