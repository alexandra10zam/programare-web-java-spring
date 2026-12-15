package ro.example.lab12;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ro.example.lab12.controller.BookingRestController;
import ro.example.lab12.exception.NotEnoughSeatsException;
import ro.example.lab12.service.BookingService;

import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Exercitiul 4: testarea unui slice (doar controller-ul), cu service-ul inlocuit de un mock.
// Test pe un slice: doar stratul web. Pornire rapida, fara JPA si fara baza de date.
@WebMvcTest(BookingRestController.class)
class BookingControllerSliceTest {

    @Autowired
    private MockMvc mockMvc;

    // Mock Mockito, pus de Spring in context in locul service-ului real.
    @MockitoBean
    private BookingService bookingService;

    @Test
    void invalidRequestReturns400AndServiceIsNotCalled() throws Exception {
        mockMvc.perform(post("/api/bookings").contentType(MediaType.APPLICATION_JSON).content("""
                        { "name": "", "email": "nu-e-email", "screeningId": 1, "seats": 0 }
                        """))
                .andExpect(status().isBadRequest());
        verify(bookingService, never()).book(any());
    }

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
