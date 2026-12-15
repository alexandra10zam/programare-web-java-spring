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
// TODO 4.1: Adnotati clasa cu @SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT).
//   Spring porneste un Tomcat real, pe un port liber. Cererile sunt HTTP adevarate, pe alt fir de executie.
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

    // TODO 4.2: Maria (maria@fmi.ro) cere 7 locuri la proiectia 1: peste limita de 6.
    //   1. Retineti customerRepository.count() si locurile proiectiei 1
    //      (screeningRepository.findById(1L).orElseThrow().getSeatsLeft()).
    //   2. Trimiteti cererea cu postBooking(...).
    //   3. assertEquals: status 409, acelasi numar de clienti, acelasi numar de locuri.
    // TODO 4.3: Comentati @Transactional de pe BookingService.book si rulati ACEST test, apoi BookingServiceTest.
    //   Care dintre ele observa? Puneti adnotarea la loc.
    @Test
    void rejectedBookingIsRolledBack() throws Exception {
        fail("TODO 4.2");
    }
}
