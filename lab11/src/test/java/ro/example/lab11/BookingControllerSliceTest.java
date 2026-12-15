package ro.example.lab11;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ro.example.lab11.controller.BookingRestController;
import ro.example.lab11.exception.NotEnoughSeatsException;
import ro.example.lab11.service.BookingService;

import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Exercitiul 4: testarea unui slice (doar controller-ul), cu service-ul inlocuit de un mock.
// TODO 4.1: Adnotati clasa cu @WebMvcTest(BookingRestController.class).
//   Spring incarca DOAR stratul web: acest controller, @RestControllerAdvice, validarea, MockMvc.
//   Fara service-uri reale, fara JPA, fara baza de date.
class BookingControllerSliceTest {

    @Autowired
    private MockMvc mockMvc;

    // TODO 4.2: BookingService nu exista in acest context. Inlocuiti-l cu un mock Mockito: @MockitoBean
    private BookingService bookingService;

    // Complet: body invalid -> 400 din validare, iar service-ul NU este apelat deloc.
    @Test
    void invalidRequestReturns400AndServiceIsNotCalled() throws Exception {
        mockMvc.perform(post("/api/bookings").contentType(MediaType.APPLICATION_JSON).content("""
                        { "name": "", "email": "nu-e-email", "screeningId": 1, "seats": 0 }
                        """))
                .andExpect(status().isBadRequest());
        verify(bookingService, never()).book(any());
    }

    // TODO 4.3: Programati mock-ul sa arunce exceptia, apoi verificati raspunsul:
    //   when(bookingService.book(any())).thenThrow(new NotEnoughSeatsException("Nu sunt 3 locuri libere"));
    //   Trimiteti un body VALID si verificati: 409 si $.message = "Nu sunt 3 locuri libere".
    @Test
    void notEnoughSeatsReturns409() throws Exception {
        fail("TODO 4.3");
    }
}
