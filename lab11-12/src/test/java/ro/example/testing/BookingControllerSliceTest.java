package ro.example.testing;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ro.example.testing.controller.BookingRestController;
import ro.example.testing.exception.NotEnoughSeatsException;
import ro.example.testing.service.BookingService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// BONUS (TODO 5.1): Adnotati clasa cu @WebMvcTest(BookingRestController.class) si bookingService cu @MockitoBean.
//   Spring incarca DOAR stratul web (controller, @RestControllerAdvice, validare). Fara JPA, fara baza de date.
class BookingControllerSliceTest {

    @Autowired
    private MockMvc mockMvc;

    private BookingService bookingService;

    // Body invalid -> 400 din validare, iar service-ul NU este apelat.
    @Test
    void invalidRequestReturns400AndServiceIsNotCalled() throws Exception {
        mockMvc.perform(post("/api/bookings").contentType(MediaType.APPLICATION_JSON).content("""
                        { "name": "", "email": "nu-e-email", "screeningId": 1, "seats": 0 }
                        """))
                .andExpect(status().isBadRequest());
        verify(bookingService, never()).book(any());
    }

    // Service-ul (mock) arunca exceptia -> GlobalExceptionHandler raspunde cu 409.
    @Test
    void notEnoughSeatsReturns409() throws Exception {
        when(bookingService.book(any())).thenThrow(new NotEnoughSeatsException("Nu sunt 3 locuri libere"));

        mockMvc.perform(post("/api/bookings").contentType(MediaType.APPLICATION_JSON).content("""
                        { "name": "Ion Ionescu", "email": "ion@fmi.ro", "screeningId": 1, "seats": 3 }
                        """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("Nu sunt 3 locuri libere"));
    }
}
